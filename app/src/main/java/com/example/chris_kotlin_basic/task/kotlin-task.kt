package com.example.chris_kotlin_basic.task

import android.renderscript.ScriptGroup
import androidx.compose.runtime.Immutable

/*
* Quiz
Build a mini Student Grades Manager:
1.Create a list of student scores (List<Int>).
2.Use filter to get scores >= 50.
3.Use map to add 10 bonus points to each score.
4.Write an extension function List<Int>.averageScore() that returns the average.
Extra Challenge: Print “Pass” or “Fail” for each student based on the final score.
*
* */

//nums.filter { it % 2 == 0 }
//.map { it * 10 }
//.forEach { println(it) }


fun main() {
    val studentScores = listOf(80, 90, 100, 40, 25, 40)
    val scoresGreaterThan50 = studentScores.filter { it >= 50 }.map { it + 10 }
    println(scoresGreaterThan50)
    val studentAverage = studentScores.averageScore()
    println("Student Average: $studentAverage")
    val status = passOrFail(studentAverage)
    println("Student Status: $status")
}

fun List<Int>.averageScore(): Int {
    val average = this.sum() / this.size
    return average
}

fun passOrFail(averageScore: Int): String {
    if (averageScore >= 50) {
        return "Pass";
    } else {
        return "Failed"
    }
}

fun enterStudentScore(studentScores: MutableList<Int>, studentName: String, score: Int): MutableList<Int>{
    studentScores.add(score)
    println("You enter $studentScores for $studentName")
    return studentScores
}



