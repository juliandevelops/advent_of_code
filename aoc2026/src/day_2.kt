package com.juliandevelops.aoc2026

import java.io.File
import java.io.InputStream

// The waypoints form a cycle of six colors: r -> o -> y -> g -> b -> v -> r ...
// The robot starts at a red waypoint (index 0) and only moves forward.

fun readfile() : String {
    val inputStream: InputStream = File("src/day_2_input.txt").inputStream()
    val inputString = inputStream.bufferedReader().use { it.readText() }
    return inputString
}


fun day_2() : Unit {
    val input: String = readfile().trim()
    val path: String = "roygbv"
    var travel_sum: Int = 0
    var current_position: Int = 0
    for (char in input) {
        val target_position: Int = path.indexOf(char)
        // forward only, with wrap-around; same color means a full lap (6 steps),
        // hence the -1: the nearest occurrence strictly ahead of the current position
        val distance: Int = (target_position - current_position - 1).mod(path.length) + 1
        travel_sum += distance
        current_position = target_position
    }
    println(travel_sum)
}
