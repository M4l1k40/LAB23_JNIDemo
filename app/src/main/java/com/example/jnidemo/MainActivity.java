package com.example.jnidemo;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.util.Log;

public class MainActivity extends AppCompatActivity {

    static {
        System.loadLibrary("jnidemo");
    }

    public native int factorial(int n);
    public native String reverseString(String s);
    public native int sumArray(int[] arr);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Test 1 : valeur normale
        int r1 = factorial(10);
        Log.d("JNI_TEST", "factorial(10) = " + r1);         // attendu : 3628800

        // Test 2 : valeur négative
        int r2 = factorial(-5);
        Log.d("JNI_TEST", "factorial(-5) = " + r2);         // attendu : -1

        // Test 3 : dépassement
        int r3 = factorial(20);
        Log.d("JNI_TEST", "factorial(20) = " + r3);         // attendu : -2

        // Test 4 : chaîne vide
        String r4 = reverseString("");
        Log.d("JNI_TEST", "reverseString(\"\") = '" + r4 + "'"); // attendu : ""

        // Test 5 : tableau vide
        int r5 = sumArray(new int[]{});
        Log.d("JNI_TEST", "sumArray([]) = " + r5);          // attendu : 0
    }
}