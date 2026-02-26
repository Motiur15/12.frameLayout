package com.example.framelayout;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {
    ImageView rose,sunflower,lily,jasmine,tulip,merigold,lotus,daisy;
    TextView textView;

    @Override
    protected void onCreate(Bundle savedInstanceState)  {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        rose=(ImageView) findViewById(R.id.roseId);
        sunflower=(ImageView) findViewById(R.id.sunflowerId);
        lily=(ImageView) findViewById(R.id.lilyId);
        jasmine=(ImageView) findViewById(R.id.jasmineId);
        tulip=(ImageView) findViewById(R.id.tulipId);
        merigold=(ImageView) findViewById(R.id.merigoldId);
        lotus=(ImageView) findViewById(R.id.lotusId);
        daisy=(ImageView) findViewById(R.id.daisyId);

        textView=(TextView)findViewById(R.id.TextViewId) ;
        rose.setOnClickListener(this);
        sunflower.setOnClickListener(this);
        rose.setOnClickListener(this);
        sunflower.setOnClickListener(this);
        lily.setOnClickListener(this);
        jasmine.setOnClickListener(this);
        tulip.setOnClickListener(this);
        merigold.setOnClickListener(this);
        lotus.setOnClickListener(this);
        daisy.setOnClickListener(this);

    }

    @Override
    public void onClick(View view) {
        if(view.getId()==R.id.roseId)
        {
            rose.setVisibility(View.GONE);
            sunflower.setVisibility(View.VISIBLE);
            // from res string set text
            textView.setText(R.string.sunflower_description);
            textView.setBackgroundColor(getResources().getColor(R.color.sunflowerColor));
            textView.setTextColor(getResources().getColor(R.color.sunflowerTextColor));
        }

        if(view.getId()==R.id.sunflowerId)
        {
            sunflower.setVisibility(View.GONE);
            lily.setVisibility(View.VISIBLE);
            // from res string set text
            textView.setText(R.string.lily_description);
            textView.setBackgroundColor(getResources().getColor(R.color.lilyColor));
            textView.setTextColor(getResources().getColor(R.color.lilyTextColor));
        }


        if(view.getId()==R.id.lilyId)
        {
            lily.setVisibility(View.GONE);
            jasmine.setVisibility(View.VISIBLE);
            // from res string set text
            textView.setText(R.string.jasmine_description);
            textView.setBackgroundColor(getResources().getColor(R.color.jasmineColor));
            textView.setTextColor(getResources().getColor(R.color.jasmineTextColor));
        }

        if(view.getId()==R.id.jasmineId)
        {
            jasmine.setVisibility(View.GONE);
            tulip.setVisibility(View.VISIBLE);
            // from res string set text
            textView.setText(R.string.tulip_description);
            textView.setBackgroundColor(getResources().getColor(R.color.tulipColor));
            textView.setTextColor(getResources().getColor(R.color.tulipTextColor));
        }


        if(view.getId()==R.id.tulipId)
        {
            tulip.setVisibility(View.GONE);
            merigold.setVisibility(View.VISIBLE);
            // from res string set text
            textView.setText(R.string.merigold_description);
            textView.setBackgroundColor(getResources().getColor(R.color.marigoldColor));
            textView.setTextColor(getResources().getColor(R.color.marigoldTextColor));
        }


        if(view.getId()==R.id.merigoldId)
        {
            merigold.setVisibility(View.GONE);
            lotus.setVisibility(View.VISIBLE);
            // from res string set text
            textView.setText(R.string.lotus_description);
            textView.setBackgroundColor(getResources().getColor(R.color.lotusColor));
            textView.setTextColor(getResources().getColor(R.color.lotusTextColor));
        }


        if(view.getId()==R.id.lotusId)
        {
            lotus.setVisibility(View.GONE);
            daisy.setVisibility(View.VISIBLE);
            // from res string set text
            textView.setText(R.string.daisy_description);
            textView.setBackgroundColor(getResources().getColor(R.color.daisyColor));
            textView.setTextColor(getResources().getColor(R.color.daisyTextColor));
        }



        if(view.getId()==R.id.daisyId)
        {
            daisy.setVisibility(View.GONE);
            rose.setVisibility(View.VISIBLE);
            // from res string set text
            textView.setText(R.string.rose_description);
            textView.setBackgroundColor(getResources().getColor(R.color.roseColor));
            textView.setTextColor(getResources().getColor(R.color.roseTextColor));
        }

    }
}