package com.example.randomstory

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    // TextViews for showing the story and moral
    private lateinit var storyView: TextView
    private lateinit var moralView: TextView

    // Buttons for generating and sharing story
    private lateinit var btnGenerate: Button
    private lateinit var btnShare: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // linking UI with ids
        storyView = findViewById(R.id.storyText)
        moralView = findViewById(R.id.moralText)
        btnGenerate = findViewById(R.id.generateBtn)
        btnShare = findViewById(R.id.shareBtn)

        // generate story button
        btnGenerate.setOnClickListener {
            makeRandomStory()
        }

        // share story button
        btnShare.setOnClickListener {
            val finalStory = storyView.text.toString() + "\n" + moralView.text.toString()
            val intent = Intent(Intent.ACTION_SEND)
            intent.type = "text/plain"
            intent.putExtra(Intent.EXTRA_TEXT, finalStory)
            startActivity(Intent.createChooser(intent, "Share via"))
        }
    }

    // function to create a new random story
    private fun makeRandomStory() {
        val characters = arrayOf(
            "A wizard", "A robot", "A pirate", "A scientist",
            "A talking cat", "An astronaut", "A time traveler", "A tiny dragon"
        )

        val places = arrayOf(
            "in Paris", "on the Moon", "under the ocean", "in a jungle",
            "inside a video game", "at a haunted library", "in Tokyo", "on a floating island"
        )

        val actions = arrayOf(
            "stole a rainbow", "fought their own shadow", "taught donuts to sing",
            "discovered invisible paint", "befriended a thundercloud",
            "accidentally paused time", "built a kindness machine", "tripped over destiny"
        )

        val morals = arrayOf(
            "Kindness is the best magic.",
            "Curiosity opens secret doors.",
            "Bravery is just fear with good shoes.",
            "Share your light—rainbows multiply.",
            "Small steps make giant adventures.",
            "Listen first; even echoes teach.",
            "Weird is a superpower.",
            "Dreams grow when watered daily."
        )

        // pick one random element from each
        val storyLine = "${characters.random()} ${places.random()} ${actions.random()}."
        val lesson = "Moral: ${morals.random()}"

        // update UI
        storyView.text = storyLine
        moralView.text = lesson
    }
}
