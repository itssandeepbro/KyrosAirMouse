package com.kyros.airmouse.overlay

import android.content.Context
import android.graphics.PixelFormat
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.view.View
import android.view.WindowManager

class FloatingCursorManager(private val context: Context) {
    private val windowManager = context.getSystemService(Context.WINDOW_SERVICE) as WindowManager
    private var cursorView: View? = null
    private var params: WindowManager.LayoutParams? = null

    fun show() {
        if (cursorView != null) return
        val sizePx = (24 * context.resources.displayMetrics.density).toInt()
        val view = View(context).apply {
            background = GradientDrawable().apply {
                shape = GradientDrawable.OVAL
                setColor(0xCC00E5FF.toInt())
                setStroke(4, 0xFFFFFFFF.toInt())
            }
        }
        val layoutParams = WindowManager.LayoutParams(
            sizePx,
            sizePx,
            WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,
            WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE or
                WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE or
                WindowManager.LayoutParams.FLAG_LAYOUT_IN_SCREEN,
            PixelFormat.TRANSLUCENT
        ).apply {
            gravity = Gravity.TOP or Gravity.START
            x = 200
            y = 200
        }
        windowManager.addView(view, layoutParams)
        cursorView = view
        params = layoutParams
    }

    fun updatePosition(x: Float, y: Float) {
        val view = cursorView ?: return
        val lp = params ?: return
        lp.x = x.toInt()
        lp.y = y.toInt()
        windowManager.updateViewLayout(view, lp)
    }

    fun hide() {
        cursorView?.let { windowManager.removeView(it) }
        cursorView = null
        params = null
    }
}
