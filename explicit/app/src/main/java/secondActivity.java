package com.example.explicit;   // ⚠️ SAME package as MainActivity

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class SecondActivity extends com.explicit.MainActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        TextView tv = new TextView(this);
        tv.setText("This is Second Activity");
        tv.setTextSize(22);

        setContentView(tv);
    }
}