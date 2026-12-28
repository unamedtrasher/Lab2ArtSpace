package ru.labs.artspace

import android.app.Activity
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : Activity() {
    private val collection = listOf(
        Artwork(R.drawable.field, R.string.field, R.string.field_description, 1889),
        Artwork(R.drawable.irises, R.string.irises, R.string.irises_description, 1890),
        Artwork(R.drawable.portrait, R.string.portrait, R.string.portrait_description, 1887),
        Artwork(R.drawable.flowers, R.string.flowers, R.string.flowers_description, 1887),
        Artwork(R.drawable.cradle, R.string.cradle, R.string.cradle_description, 1889)
    )
    private var index = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        WindowCompat.setDecorFitsSystemWindows(window, false)
        setContentView(R.layout.main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.gallery)) { view, insets ->
            val safe = insets.getInsets(
                WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout()
            )
            view.setPadding(safe.left, safe.top, safe.right, safe.bottom)
            insets
        }
        findViewById<Button>(R.id.previous).setOnClickListener { show(index - 1) }
        findViewById<Button>(R.id.next).setOnClickListener { show(index + 1) }
        show(savedInstanceState?.getInt(KEY_INDEX) ?: 0)
    }

    private fun show(position: Int) {
        index = position.coerceIn(collection.indices)
        val work = collection[index]
        findViewById<ImageView>(R.id.painting).apply {
            setImageResource(work.image)
            contentDescription = getString(work.description)
        }
        findViewById<TextView>(R.id.title).setText(work.title)
        findViewById<TextView>(R.id.credit).text =
            getString(R.string.credit, getString(work.artist), work.year)
        findViewById<TextView>(R.id.counter).text =
            getString(R.string.counter, index + 1, collection.size)
        findViewById<Button>(R.id.previous).isEnabled = index > 0
        findViewById<Button>(R.id.next).isEnabled = index < collection.lastIndex
    }

    override fun onSaveInstanceState(outState: Bundle) {
        outState.putInt(KEY_INDEX, index)
        super.onSaveInstanceState(outState)
    }

    private companion object {
        const val KEY_INDEX = "artwork_index"
    }
}
