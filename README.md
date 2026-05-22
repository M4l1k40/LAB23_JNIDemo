# TP — Détection de débogage par JNI sur Android

## Objectif

Ce TP illustre comment une application Android peut détecter,
depuis du code natif C/C++ via JNI, si elle est exécutée sous
un débogueur. Il met en pratique les notions de sécurité défensive
appliquées au développement mobile.

---

## Prérequis

- Android Studio (dernière version stable)
- NDK et CMake installés via le SDK Manager
- Un émulateur Android x86/x86_64 ou un appareil physique
- Niveau API minimum : 24 (Android 7.0)

---

## Structure du projet

```
JNIDemo/
├── app/
│   └── src/
│       └── main/
│           ├── cpp/
│           │   ├── CMakeLists.txt
│           │   └── native-lib.cpp
│           ├── java/
│           │   └── com/example/jnidemo/
│           │       └── MainActivity.java
│           └── res/
│               └── layout/
│                   └── activity_main.xml
├── build.gradle
└── README.md
```

---

## Fonctionnalités

| Fonction native       | Description                                          |
|-----------------------|------------------------------------------------------|
| `isDebugDetected()`   | Lit `/proc/self/status` et vérifie `TracerPid`       |
| `helloFromJNI()`      | Retourne une chaîne depuis le code C++               |
| `factorial(int n)`    | Calcule le factoriel de n côté natif                 |

---

## Principe de détection

La détection repose sur la lecture du fichier `/proc/self/status`
propre à Linux/Android. Lorsqu'un débogueur est attaché au processus,
le champ `TracerPid` prend une valeur non nulle.

```cpp
FILE *f = fopen("/proc/self/status", "r");
if (sscanf(line, "TracerPid: %d", &tracerPid) == 1) break;
// tracerPid != 0  →  débogueur détecté
```

---

## Installation et lancement

1. Cloner ou ouvrir le projet dans Android Studio
2. Vérifier que le NDK est installé :
   `File → Project Structure → SDK Location → NDK`
3. Lancer un émulateur x86_64
4. Cliquer sur **Run ▶** pour le mode normal
5. Cliquer sur **Debug 🐛** pour le mode débogage

---

## Scénarios de validation

### Scénario 1 — Exécution normale (Run ▶)

- Aucun débogueur attaché
- `TracerPid = 0`

**Résultat attendu :**
```
Etat securite : OK                  ← texte en vert
Hello from JNI!
Factoriel de 10 = 3628800
```

**Logcat (tag JNIDemo) :**
```
I  isDebugDetected: TracerPid=0 → OK
I  helloFromJNI called
I  factorial(10) = 3628800
```

---

### Scénario 2 — Débogage (Debug 🐛)

- Débogueur Android Studio attaché
- `TracerPid != 0`

**Résultat attendu :**
```
Etat securite : environnement suspect detecte   ← texte en rouge
Fonction native sensible desactivee
Calcul natif bloque
```

**Logcat (tag JNIDemo) :**
```
W  isDebugDetected: TracerPid=123 → SUSPECT
W  Native functions disabled
```

---

### Scénario 3 — Comparaison des logs

1. Ouvrir **Logcat** dans Android Studio
2. Filtrer par le tag : `JNIDemo`
3. Lancer en mode normal, observer les logs
4. Relancer en mode debug, comparer

**Objectif pédagogique :**
Un contrôle défensif n'est pas seulement une valeur booléenne.
Il produit aussi des signaux observables utiles pour l'analyse
et la supervision de sécurité.

---

## Fichiers clés

### `native-lib.cpp`
Contient les trois fonctions natives exportées via JNI.
La fonction `isDebugDetected` lit `/proc/self/status` et
retourne `true` si un débogueur est détecté.

### `CMakeLists.txt`
Configure la compilation de la bibliothèque partagée `libjnidemo.so`
et la lie à la bibliothèque système `log` pour permettre
l'utilisation de `__android_log_print`.

### `MainActivity.java`
Charge la bibliothèque native via `System.loadLibrary("jnidemo")`,
appelle les fonctions JNI et adapte l'interface selon le résultat
de la détection.

---

## Points pédagogiques

- Interaction Java ↔ C/C++ via JNI
- Lecture de fichiers système Linux depuis du code natif Android
- Détection d'environnement d'exécution (debug vs production)
- Observation et comparaison de logs Logcat
- Sécurité défensive : principe du contrôle à l'exécution

---

## Limites et perspectives

- La détection via `TracerPid` est contournable sur un appareil rooté
- Une application de production combinerait plusieurs techniques :
  vérification de signature, détection d'émulateur, certificate pinning
- Ce TP est à but pédagogique uniquement

---
## demonstration video 
https://github.com/user-attachments/assets/51992e80-dc1f-4960-b667-ff591f845980
