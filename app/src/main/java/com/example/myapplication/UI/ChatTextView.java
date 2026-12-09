package com.example.myapplication.UI;

import android.content.Context;
import android.text.Layout;
import android.util.AttributeSet;

import androidx.appcompat.widget.AppCompatTextView;

public class ChatTextView extends AppCompatTextView {

    public ChatTextView(Context context) {
        super(context);
        init();
    }

    public ChatTextView(Context context, AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    public ChatTextView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init();
    }

    private void init() {
        int screenWidth = getResources().getDisplayMetrics().widthPixels;
        float density = getResources().getDisplayMetrics().density;
        setMaxWidth((int) (screenWidth * 0.70f) - (int) (40 * density));
    }

    @Override
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);

        Layout layout = getLayout();
        if (layout != null && layout.getLineCount() > 1) {
            float maxLineWidth = 0;
            for (int i = 0; i < layout.getLineCount(); i++) {
                maxLineWidth = Math.max(maxLineWidth, layout.getLineWidth(i));
            }
            int exactWidth = (int) Math.ceil(maxLineWidth) + getCompoundPaddingLeft() + getCompoundPaddingRight();
            if (exactWidth < getMeasuredWidth()) {
                setMeasuredDimension(exactWidth, getMeasuredHeight());
            }
        }
    }
}