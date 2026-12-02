package com.juliandevelops.aoc2026

import java.io.File
import java.io.InputStream

fun day_1(): Unit {
    val inputStream: InputStream =
        Thread.currentThread().contextClassLoader.getResourceAsStream("day_1_input.txt")
            ?: File("src/day_1_input.txt").inputStream()
    val lineList = mutableListOf<String>()
    val lineMapping: MutableMap<Int, Int> = mutableMapOf()

    inputStream.bufferedReader().forEachLine { lineList.add(it) }
    lineList.forEach {
        if (lineMapping.get(it.toInt()) == null) {
            lineMapping[it.toInt()] = 1
        } else {
            lineMapping[it.toInt()] = lineMapping.get(it.toInt())!! + 1
        }
    }
    val topThreeNumbers = lineMapping.entries
        .sortedByDescending { it.value }
        .take(3)
        .map { it.key }
    var product = 1
    topThreeNumbers.forEach { product *= it }
    println(product)
    day_1_part_2()
}

fun day_1_part_2(): Unit {
    val inputStream: InputStream =
        Thread.currentThread().contextClassLoader.getResourceAsStream("day_1_input.txt")
            ?: File("src/day_1_input.txt").inputStream()
    val lineList = mutableListOf<String>()
    val lineMapping: MutableMap<Int, Int> = mutableMapOf()

    inputStream.bufferedReader().forEachLine { lineList.add(it) }
    lineList.forEach {
        if (lineMapping.get(it.toInt()) == null) {
            lineMapping[it.toInt()] = 1
        } else {
            lineMapping[it.toInt()] = lineMapping.get(it.toInt())!! + 1
        }
    }
    val topThreeNumbers = lineMapping.entries
        .sortedBy { it.value }
        .take(3)
        .map { it.key }
    var product = 1
    topThreeNumbers.forEach { product *= it }
    println(product)
}

