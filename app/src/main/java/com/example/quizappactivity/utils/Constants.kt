package com.example.quizappactivity.utils

import androidx.collection.mutableLongListOf
import com.example.quizappactivity.R
import com.example.quizappactivity.model.Question

object Constants {
    const val USER_NAME = "";
    const val TOTAL_QUESTION = "total_question"
    const val SCORE = "correct_answer"
    fun getQuestions(): MutableList<Question> {
        val question = mutableListOf<Question>()

        val quest1 = Question(1, "What country does this flag belongs", R.drawable.flag_of_italy, "Italy", "India", "Iran", "Iraq", 1);

        question.add(quest1)
        val quest2 = Question(2, "What country does this flag belongs", R.drawable.flag_of_india, "Italy", "India", "Nigeria", "Iraq", 2)
        question.add(quest2)
        val quest3 = Question(3, "What country does this flag belongs", R.drawable.nigeria, "Germany", "India", "Nigeria", "Iraq", 3)
        question.add(quest3)
        val quest4 = Question(4, "What country does this flag belongs",
            R.drawable.flag_of_spain, "Spain", "India", "Nigeria", "Iraq", 1)
        question.add(quest4)

        val quest5= Question(5, "What country does this flag belongs",
            R.drawable.flag_of_brazil, "Spain", "India", "Egypt", "Brazil", 4)
        question.add(quest5)

        val quest6= Question(6, "What country does this flag belongs",
            R.drawable.flag_of_finland, "Spain", "Finland", "Egypt", "Brazil", 2);
        question.add(quest6);
        val quest7= Question(7, "What country does this flag belongs",
            R.drawable.flag_of_argentina, "Argentina", "India", "Egypt", "Brazil", 1)
        question.add(quest7)
        val quest8= Question(8, "What country does this flag belongs",
            R.drawable.flag_of_argentina, "Argentina", "India", "Egypt", "Brazil", 1)
        question.add(quest8)
        val quest9= Question(9, "What country does this flag belongs",
            R.drawable.flag_of_argentina, "Argentina", "India", "Egypt", "Brazil", 1)
        question.add(quest9)
        val quest10= Question(10, "What country does this flag belongs",
            R.drawable.flag_of_argentina, "Argentina", "India", "Egypt", "Brazil", 1)
        question.add(quest10)

        return question
    }


}