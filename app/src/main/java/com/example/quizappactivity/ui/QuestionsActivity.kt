package com.example.quizappactivity.ui

import android.content.Intent
import android.graphics.Color
import android.graphics.Typeface
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Button
import android.widget.ImageView
import android.widget.ProgressBar
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.quizappactivity.R
import com.example.quizappactivity.model.Question
import com.example.quizappactivity.utils.Constants

class QuestionsActivity : AppCompatActivity(), View.OnClickListener {
    private lateinit var progressBar: ProgressBar
    private lateinit var textViewPropgress: TextView
    private lateinit var textViewQuestions: TextView
    private lateinit var flagImage: ImageView

    private lateinit var textViewOptionOne: TextView
    private lateinit var textViewOptionTwo: TextView
    private lateinit var textViewOptionThree: TextView
    private lateinit var textViewOptionFour: TextView
    private var currentPosition = 0;
    private lateinit var questionsLists: MutableList<Question>
    private lateinit var checkButton: Button

    private var selectedAnswer = 0;
    private lateinit var currentQuestion: Question
    private var answered = false;
    private lateinit var name: String;
    private var score: Int = 0;
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_questions)



        progressBar = findViewById(R.id.progressBar)
        textViewPropgress = findViewById(R.id.text_view_progress)
        textViewQuestions = findViewById(R.id.question_text_view)
        flagImage = findViewById(R.id.image_flag)
        checkButton = findViewById(R.id.button_checked)

        textViewOptionOne = findViewById(R.id.text_view_option_one)
        textViewOptionTwo = findViewById(R.id.text_view_option_two)
        textViewOptionThree = findViewById(R.id.text_view_option_three)
        textViewOptionFour = findViewById(R.id.text_view_option_four)


        textViewOptionOne.setOnClickListener(this)
        textViewOptionTwo.setOnClickListener(this)
        textViewOptionThree.setOnClickListener(this)
        textViewOptionFour.setOnClickListener(this)
        checkButton.setOnClickListener(this)

         questionsLists = Constants.getQuestions()
        Log.d("questionsList", "${questionsLists.size}")

        showNextQuestion()
        if (intent.hasExtra(Constants.USER_NAME)){
            name = intent?.getStringExtra(Constants.USER_NAME)!!
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }





    }

    private fun showNextQuestion(){


        if (currentPosition == questionsLists.size){
            checkButton.text = "FINISH"
            Intent(this, ResultActivity::class.java).also {
                it.putExtra(Constants.USER_NAME, name)
                it.putExtra(Constants.SCORE, score)
                it.putExtra(Constants.TOTAL_QUESTION, questionsLists.size
                )
                startActivity(it)
            }
        } else {
            checkButton.text = "CHECK"
            currentQuestion = questionsLists[currentPosition]

            reserOptions()
            val question = questionsLists[currentPosition]
            flagImage.setImageResource(question.image);
            progressBar.progress = currentPosition;
            textViewPropgress.text = "$currentPosition/${progressBar.max}"
            textViewQuestions.text = question.question;
            textViewOptionOne.text = question.optionOne
            textViewOptionTwo.text = question.optionTwo
            textViewOptionThree.text = question.optionThree
            textViewOptionFour.text = question.optionFour

        }

        currentPosition++
        answered = false

    }

    private fun reserOptions(){
        val options = mutableListOf<TextView>()
        options.add(textViewOptionOne)
        options.add(textViewOptionTwo)
        options.add(textViewOptionThree)
        options.add(textViewOptionFour)

        for (option in options) {
            option.setTextColor(Color.parseColor("#7A8089"))
            option.typeface = Typeface.DEFAULT
            option.background = ContextCompat.getDrawable(this,
                R.drawable.default_border_bg
            )
        }
    }

    private fun selectedOption (textView: TextView, selectedOptionNumber:Int) {
        reserOptions()
        selectedAnswer = selectedOptionNumber


textView.setTextColor(Color.parseColor("#363A43"))
        textView.setTypeface(textView.typeface, Typeface.BOLD)
        textView.background = ContextCompat.getDrawable(this,
            R.drawable.selected_default_border_bg
        )
    }

    override fun onClick(v: View?) {

        when(v?.id){
            R.id.text_view_option_one -> {
                selectedOption(textViewOptionOne, 1)
            }
            R.id.text_view_option_two -> {
                selectedOption(textViewOptionTwo, 2)
            }
            R.id.text_view_option_three -> {
                selectedOption(textViewOptionThree, 3)
            }
            R.id.text_view_option_four -> {
                selectedOption(textViewOptionFour, 4)
            }

            R.id.button_checked -> {
                if (!answered){
                    checkAnswer()
                }else {
                    showNextQuestion()
                }
                selectedAnswer = 0;
            }

        }
    }

    private fun checkAnswer() {
        answered = true

        if (selectedAnswer  == currentQuestion.correctAnswer){
            highlightAnser(selectedAnswer)
            score++

        } else {
            when (selectedAnswer){
                1 -> {
                    textViewOptionOne.background = ContextCompat.getDrawable(
                        this,
                        R.drawable.wrong_border
                    )
                }
                2 -> {
                    textViewOptionTwo.background = ContextCompat.getDrawable(
                        this,
                        R.drawable.wrong_border

                    )
                }
                3 -> {
                    textViewOptionThree.background = ContextCompat.getDrawable(
                        this,
                        R.drawable.wrong_border

                    )
                }
                4 -> {
                    textViewOptionFour.background = ContextCompat.getDrawable(
                        this,
                        R.drawable.wrong_border

                    )
                }
            }
        }

        checkButton.text = "NEXT"
        showSolution()

    }

    private fun showSolution() {
selectedAnswer = currentQuestion.correctAnswer
        highlightAnser(selectedAnswer)
    }

    private fun highlightAnser (answer: Int) {
        when (answer) {
            1 -> {
                textViewOptionOne.background = ContextCompat.getDrawable(
                    this,
                    R.drawable.correct_border_bg
                )
            }
            2 -> {
                textViewOptionTwo.background = ContextCompat.getDrawable(
                    this,
                    R.drawable.correct_border_bg

                )
            }
            3 -> {
                textViewOptionThree.background = ContextCompat.getDrawable(
                    this,
                    R.drawable.correct_border_bg

                )
            }
            4 -> {
                textViewOptionFour.background = ContextCompat.getDrawable(
                    this,
                    R.drawable.correct_border_bg

                )
            }
        }

    }
}