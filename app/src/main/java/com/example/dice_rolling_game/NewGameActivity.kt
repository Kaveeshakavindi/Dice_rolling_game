package com.example.dice_rolling_game

import android.annotation.SuppressLint
import android.app.AlertDialog
import android.content.res.Configuration
import android.graphics.Bitmap
import android.graphics.drawable.BitmapDrawable
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView



class NewGameActivity : AppCompatActivity() {

    var RollsperRound =3
    var computerRerolls = 2
    var rerollsLeft = 3
    var currentRoll= 1
    val computerWins: MutableList<Int> = mutableListOf()
    val playerWins: MutableList<Int> = mutableListOf()

    var hasScored = false
    var MAX_SCORE = 101
    var playerScore = 0
    var computerScore = 0



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_new_game)

        val setMax = findViewById<Button>(R.id.setMax)
        setMax.setOnClickListener {
            setScore()
        }

        // Set up the roll button
        val rollButton: Button = findViewById(R.id.button)
        rollButton.setOnClickListener {
            if (currentRoll == 1) {
                val scoreButton: Button = findViewById(R.id.scoreButton)
                scoreButton.isEnabled = true
                rollDice()
                currentRoll++
                findViewById<TextView>(R.id.rerollsLeft).text = "Current Roll: $currentRoll"



            } else if (currentRoll == 2 ) {
                val scoreButton: Button = findViewById(R.id.scoreButton)
                scoreButton.isEnabled = true
                rerollDice()
                currentRoll++
                findViewById<TextView>(R.id.rerollsLeft).text = "Current Roll: $currentRoll"


            }else if(currentRoll == 3){
                val scoreButton: Button = findViewById(R.id.scoreButton)
                scoreButton.isEnabled = false
                reroll3()

            }

        }
    }



    private fun rollDice() {
        var playerfaceVal = 0
        // Roll the computer dice
        computerRoll()

        //roll the player dice 1st attempt

        val playerDiceIds = arrayOf(
            R.id.player_die1,
            R.id.player_die2,
            R.id.player_die3,
            R.id.player_die4,
            R.id.player_die5
        )

        for (dieId in playerDiceIds) {
            val die = findViewById<ImageView>(dieId)
            val randomFace = (1..6).random()
            val drawableId = when (randomFace) {
                1 -> {
                    playerfaceVal += 1
                    R.drawable.dice_1
                }
                2 -> {
                    playerfaceVal += 2
                    R.drawable.dice_2
                }
                3 -> {
                    playerfaceVal += 3
                    R.drawable.dice_3
                }
                4 -> {
                    playerfaceVal += 4
                    R.drawable.dice_4
                }
                5 -> {
                    playerfaceVal += 5
                    R.drawable.dice_5
                }
                else -> {
                    playerfaceVal += 6
                    R.drawable.dice_6
                }
            }
            die.setImageResource(drawableId)
        }

        findViewById<TextView>(R.id.yourfaceVal).text = "Your dice value: $playerfaceVal"

        val scoreButton: Button = findViewById(R.id.scoreButton)
        scoreButton.setOnClickListener{
            playerScore += playerfaceVal
            findViewById<TextView>(R.id.youScore).text = "Your score: $playerScore"
            currentRoll=1
            findViewById<TextView>(R.id.rerollsLeft).text = "Current Roll: $currentRoll"
            Checkwin()
        }

    }


    private fun rerollDice(){
        var playerfaceVal = 0

        //roll player dice in the 2nd/3rd attempt

        val playerDiceIds = arrayOf(
            R.id.player_die1,
            R.id.player_die2,
            R.id.player_die3,
            R.id.player_die4,
            R.id.player_die5
        )

        for (dieId in playerDiceIds) {
            val die = findViewById<ImageView>(dieId)

                val randomFace = (1..6).random()
                val drawableId = when (randomFace) {
                    1 -> {
                        playerfaceVal += 1
                        R.drawable.dice_1
                    }
                    2 -> {
                        playerfaceVal += 2
                        R.drawable.dice_2
                    }
                    3 -> {
                        playerfaceVal += 3
                        R.drawable.dice_3
                    }
                    4 -> {
                        playerfaceVal += 4
                        R.drawable.dice_4
                    }
                    5 -> {
                        playerfaceVal += 5
                        R.drawable.dice_5
                    }
                    else -> {
                        playerfaceVal += 6
                        R.drawable.dice_6
                    }
                }
                die.setImageResource(drawableId)

        }
        findViewById<TextView>(R.id.yourfaceVal).text = "Your dice value: $playerfaceVal"

        val scoreButton: Button = findViewById(R.id.scoreButton)
        scoreButton.setOnClickListener{
            playerScore += playerfaceVal
            findViewById<TextView>(R.id.youScore).text = "Your score: $playerScore"
            currentRoll=1
            findViewById<TextView>(R.id.rerollsLeft).text = "Current Roll: $currentRoll"
            Checkwin()
        }

    }

    private fun reroll3(){
        var playerfaceVal = 0
        //roll player dice in the 2nd/3rd attempt

        val playerDiceIds = arrayOf(
            R.id.player_die1,
            R.id.player_die2,
            R.id.player_die3,
            R.id.player_die4,
            R.id.player_die5
        )

        for (dieId in playerDiceIds) {
            val die = findViewById<ImageView>(dieId)
            val randomFace = (1..6).random()
            val drawableId = when (randomFace) {
                1 -> {
                    playerfaceVal += 1
                    R.drawable.dice_1
                }
                2 -> {
                    playerfaceVal += 2
                    R.drawable.dice_2
                }
                3 -> {
                    playerfaceVal += 3
                    R.drawable.dice_3
                }
                4 -> {
                    playerfaceVal += 4
                    R.drawable.dice_4
                }
                5 -> {
                    playerfaceVal += 5
                    R.drawable.dice_5
                }
                else -> {
                    playerfaceVal += 6
                    R.drawable.dice_6
                }
            }
            die.setImageResource(drawableId)
        }
        findViewById<TextView>(R.id.yourfaceVal).text = "Your dice value: $playerfaceVal"

        playerScore += playerfaceVal
        findViewById<TextView>(R.id.youScore).text = "Your score: $playerScore"
        currentRoll=1
        findViewById<TextView>(R.id.rerollsLeft).text = "Current Roll: $currentRoll"

        Checkwin()
    }



    private fun computerRoll(){
        var comfaceVal = 0

        val computerDiceIds = arrayOf(
            R.id.computer_die1,
            R.id.computer_die2,
            R.id.computer_die3,
            R.id.computer_die4,
            R.id.computer_die5
        )

        for (dieId in computerDiceIds) {

            val die = findViewById<ImageView>(dieId)
            val randomFace = (1..6).random()
            val drawableId = when (randomFace) {
                1 -> {
                    comfaceVal += 1
                    R.drawable.dice_1
                }
                2 -> {
                    comfaceVal += 2
                    R.drawable.dice_2
                }
                3 -> {
                    comfaceVal += 3
                    R.drawable.dice_3
                }
                4 -> {
                    comfaceVal += 4
                    R.drawable.dice_4
                }
                5 -> {
                    comfaceVal += 5
                    R.drawable.dice_5
                }
                else -> {
                    comfaceVal += 6
                    R.drawable.dice_6
                }
            }
            die.setImageResource(drawableId)
        }


// decide randomly whether to roll
            val reroll = (0..1).random() == 1

// if computer decides to reroll, it decides which dice to keep
            if (reroll && computerRerolls > 0) {

                for (dieId in computerDiceIds) {
                    val die = findViewById<ImageView>(dieId)

                    //set computer die tag 'keep' randomly
                    for (dieId in computerDiceIds) {
                        val die = findViewById<ImageView>(dieId)
                        if (die.tag != "keep") {
                            val keep = (0..1).random() == 1
                            if (!keep) {
                                die.tag = "keep"
                            }
                        }
                    }

                        // check if the tag is "keep"
                    if (die.tag != "keep") {

                        val currentDrawable = die.drawable
                        // generate a new random value and update the tag and drawableId
                        val randomFace = (1..6).random()
                        die.tag = randomFace.toString()
                        val drawableId = when (randomFace) {
                                1 -> {
                                    comfaceVal += 1
                                    R.drawable.dice_1
                                }
                                2 -> {
                                    comfaceVal += 2
                                    R.drawable.dice_2
                                }
                                3 -> {
                                    comfaceVal += 3
                                    R.drawable.dice_3
                                }
                                4 -> {
                                    comfaceVal += 4
                                    R.drawable.dice_4
                                }
                                5 -> {
                                    comfaceVal += 5
                                    R.drawable.dice_5
                                }
                                else -> {
                                    comfaceVal += 6
                                    R.drawable.dice_6
                                }
                            }
                        die.setImageResource(drawableId)
                    }
                }

                computerRerolls--
            }

        computerScore += comfaceVal
        findViewById<TextView>(R.id.computerScore).text = "Computer score: $computerScore"
        findViewById<TextView>(R.id.comfaceValue).text = "Computer dice value: $comfaceVal"
        Checkwin()

    }

    private fun Checkwin(){

        if (playerScore >= MAX_SCORE) {
            playerWins.add(1)
            // show pop-up window saying player won
            val builder = AlertDialog.Builder(this)
            builder.setTitle("Congratulations!")
            builder.setMessage("You have won the game!")
            builder.setPositiveButton("OK") { dialog, which ->

            }
            builder.show()
        }else if (computerScore >= MAX_SCORE){
            computerWins.add(1)
            // show pop-up window saying COMPUTER won
            val builder = AlertDialog.Builder(this)
            builder.setTitle("Game Over!")
            builder.setMessage("Try again!")
            builder.setPositiveButton("OK") { dialog, which ->

            }
            builder.show()
        }

        if ( computerScore >= MAX_SCORE || playerScore >= MAX_SCORE){
            val rollButton: Button = findViewById(R.id.button)
            rollButton.isEnabled = false

            val scoreButton: Button = findViewById(R.id.scoreButton)
            scoreButton.isEnabled = false

        }

        checkTie()

        val playerWinsCount = playerWins.size
        val computerWinsCount = computerWins.size
        findViewById<TextView>(R.id.wins).text = "H:$playerWinsCount / C:$computerWinsCount"

    }

    private fun checkTie(){

        if (computerScore == playerScore){

            var comfaceVal = 0
            var playerfaceVal = 0

            //roll the player dice 1st attempt

            val playerDiceIds = arrayOf(
                R.id.player_die1,
                R.id.player_die2,
                R.id.player_die3,
                R.id.player_die4,
                R.id.player_die5
            )

            for (dieId in playerDiceIds) {
                val die = findViewById<ImageView>(dieId)
                val randomFace = (1..6).random()
                val drawableId = when (randomFace) {
                    1 -> {
                        playerfaceVal += 1
                        R.drawable.dice_1
                    }
                    2 -> {
                        playerfaceVal += 2
                        R.drawable.dice_2
                    }
                    3 -> {
                        playerfaceVal += 3
                        R.drawable.dice_3
                    }
                    4 -> {
                        playerfaceVal += 4
                        R.drawable.dice_4
                    }
                    5 -> {
                        playerfaceVal += 5
                        R.drawable.dice_5
                    }
                    else -> {
                        playerfaceVal += 6
                        R.drawable.dice_6
                    }
                }
                die.setImageResource(drawableId)
            }



            //computer roll
            val computerDiceIds = arrayOf(
                R.id.computer_die1,
                R.id.computer_die2,
                R.id.computer_die3,
                R.id.computer_die4,
                R.id.computer_die5
            )

            for (dieId in computerDiceIds) {

                val die = findViewById<ImageView>(dieId)
                val randomFace = (1..6).random()
                val drawableId = when (randomFace) {
                    1 -> {
                        comfaceVal += 1
                        R.drawable.dice_1
                    }
                    2 -> {
                        comfaceVal += 2
                        R.drawable.dice_2
                    }
                    3 -> {
                        comfaceVal += 3
                        R.drawable.dice_3
                    }
                    4 -> {
                        comfaceVal += 4
                        R.drawable.dice_4
                    }
                    5 -> {
                        comfaceVal += 5
                        R.drawable.dice_5
                    }
                    else -> {
                        comfaceVal += 6
                        R.drawable.dice_6
                    }
                }
                die.setImageResource(drawableId)
            }
            playerScore += playerfaceVal
            computerScore += comfaceVal

            findViewById<TextView>(R.id.comfaceValue).text = "Computer dice value: $comfaceVal"
            findViewById<TextView>(R.id.yourfaceVal).text = "Your dice value: $playerfaceVal"

            findViewById<TextView>(R.id.computerScore).text = "Computer score: $computerScore"
            findViewById<TextView>(R.id.youScore).text = "Your score: $playerScore"
            Checkwin()


        }
    }


    private fun setScore(){
        val dialogView = layoutInflater.inflate(R.layout.max_score_popup, null)
        val dialogBuilder = androidx.appcompat.app.AlertDialog.Builder(this)
        dialogBuilder.setView(dialogView)
        dialogBuilder.setCancelable(true)

        val btn101 = dialogView.findViewById<Button>(R.id.btn101)
        btn101.setOnClickListener {
            MAX_SCORE = 101
        }

        val btn201 = dialogView.findViewById<Button>(R.id.btn201)
        btn201.setOnClickListener {
            MAX_SCORE = 201
        }

        val btn301 = dialogView.findViewById<Button>(R.id.btn301)
        btn301.setOnClickListener {
            MAX_SCORE = 301
        }

        val btn401 = dialogView.findViewById<Button>(R.id.btn401)
        btn401.setOnClickListener {
            MAX_SCORE = 401
        }

        val btn501 = dialogView.findViewById<Button>(R.id.btn501)
        btn501.setOnClickListener {
            MAX_SCORE = 501
        }

        val btnDone = dialogView.findViewById<Button>(R.id.done)
        val alertDialog = dialogBuilder.create()
        btnDone.setOnClickListener {
            // Close the pop-up window
            alertDialog.dismiss()
        }


        alertDialog.show()
    }



}
