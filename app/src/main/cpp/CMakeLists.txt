cmake_minimum_required(VERSION 3.22.1)

project("jnidemo")

add_library(
        jnidemo        # ← doit correspondre à System.loadLibrary("jnidemo")
        SHARED
        native-lib.cpp)

find_library(
        log-lib
        log)

target_link_libraries(
        jnidemo        # ← idem ici
        ${log-lib})