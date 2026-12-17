package com.baba.djdominator

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.view.ViewGroup
import android.widget.*

class MainActivity : Activity() {

    private val bg = Color.rgb(12, 12, 16)
    private val panel = Color.rgb(28, 28, 36)
    private val accent = Color.rgb(0, 210, 255)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        showDJPage()
    }

    private fun showDJPage() {
        val root = LinearLayout(this)
        root.orientation = LinearLayout.VERTICAL
        root.setPadding(18, 24, 18, 18)
        root.setBackgroundColor(bg)

        val title = TextView(this)
        title.text = "DJ DOMINATOR"
        title.textSize = 28f
        title.setTextColor(Color.WHITE)
        title.gravity = Gravity.CENTER
        title.setTypeface(null, 1)
        root.addView(title)

        val brand = TextView(this)
        brand.text = "A PRODUCT BY BABA"
        brand.textSize = 11f
        brand.setTextColor(accent)
        brand.gravity = Gravity.CENTER
        root.addView(brand)

        addDeck(root, "DECK A")
        addDeck(root, "DECK B")

        val mixerTitle = TextView(this)
        mixerTitle.text = "MASTER MIXER"
        mixerTitle.textSize = 20f
        mixerTitle.setTextColor(accent)
        mixerTitle.gravity = Gravity.CENTER
        mixerTitle.setPadding(0, 20, 0, 10)
        root.addView(mixerTitle)

        val volume = SeekBar(this)
        volume.max = 100
        volume.progress = 80
        root.addView(volume)

        val crossfader = SeekBar(this)
        crossfader.max = 100
        crossfader.progress = 50
        root.addView(crossfader)

        val footer = TextView(this)
        footer.text = "PROFESSIONAL DJ MIXING STUDIO"
        footer.textSize = 12f
        footer.setTextColor(Color.GRAY)
        footer.gravity = Gravity.CENTER
        footer.setPadding(0, 25, 0, 0)
        root.addView(footer)

        setContentView(root)
    }

    private fun addDeck(root: LinearLayout, name: String) {
        val card = LinearLayout(this)
        card.orientation = LinearLayout.VERTICAL
        card.setPadding(16, 16, 16, 16)
        card.setBackgroundColor(panel)

        val heading = TextView(this)
        heading.text = name
        heading.textSize = 22f
        heading.setTextColor(accent)
        card.addView(heading)

        val track = TextView(this)
        track.text = "NO TRACK LOADED"
        track.textSize = 16f
        track.setTextColor(Color.WHITE)
        track.setPadding(0, 18, 0, 18)
        card.addView(track)

        val buttons = LinearLayout(this)
        buttons.orientation = LinearLayout.HORIZONTAL

        val load = Button(this)
        load.text = "LOAD TRACK"
        load.setOnClickListener {
            Toast.makeText(this, "Music library coming soon", Toast.LENGTH_SHORT).show()
        }

        val play = Button(this)
        play.text = "PLAY"
        play.setOnClickListener {
            Toast.makeText(this, "Audio engine coming in next phase", Toast.LENGTH_SHORT).show()
        }

        buttons.addView(load, LinearLayout.LayoutParams(0, 60, 1f))
        buttons.addView(play, LinearLayout.LayoutParams(0, 60, 1f))
        card.addView(buttons)

        val params = LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT,
            ViewGroup.LayoutParams.WRAP_CONTENT
        )
        params.setMargins(0, 20, 0, 0)
        root.addView(card, params)
    }
}
