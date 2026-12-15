package com.lunyx.esp

import android.app.Activity
import android.os.Bundle
import android.view.View
import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.Color

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(DemoView())
    }

    class DemoView : View(this@MainActivity) {

        private val paint = Paint().apply {
            isAntiAlias = true
            textSize = 38f
        }

        override fun onDraw(canvas: Canvas) {
            super.onDraw(canvas)

            canvas.drawColor(Color.rgb(20, 24, 32))

            paint.color = Color.WHITE
            paint.textSize = 48f
            canvas.drawText("LUNYX DEMO", 40f, 80f, paint)

            paint.color = Color.GREEN
            paint.style = Paint.Style.STROKE
            paint.strokeWidth = 5f

            canvas.drawCircle(180f, 250f, 45f, paint)
            canvas.drawCircle(420f, 400f, 45f, paint)

            paint.style = Paint.Style.FILL
            paint.textSize = 28f
            canvas.drawText("Alvo simulado 1", 100f, 330f, paint)
            canvas.drawText("Alvo simulado 2", 340f, 480f, paint)
        }
    }
}
