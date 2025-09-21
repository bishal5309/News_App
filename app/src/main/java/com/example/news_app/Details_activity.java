package com.example.news_app;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.speech.tts.TextToSpeech;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.bumptech.glide.Glide;

import java.util.Locale;

public class Details_activity extends AppCompatActivity {

    TextView deccription;
    ImageView icon, mainImage;
    TextToSpeech tts;
    boolean isSpeaking = false;
    Drawable playIcon, pauseIcon;


    public static Bitmap IMAGE = null;
    public static String TITLE = "";
    public static String DEC = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_details);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Initialize views
        deccription = findViewById(R.id.deccription);
        icon = findViewById(R.id.icon);
        mainImage = findViewById(R.id.main_image); // Make sure this ID exists in your XML

        // Load icons
        playIcon = getDrawable(R.drawable.play);
        pauseIcon = getDrawable(R.drawable.ic_pause);

        // Get data from intent  String imageUrl = getIntent().getStringExtra("image_url");       String description = getIntent().getStringExtra("description");


        // Set description text
        deccription.setText(DEC);
        if (IMAGE !=null) mainImage.setImageBitmap(IMAGE);

        // Load image using Glide Glide.with(this).load(IMAGE).into(mainImage);


        // Initialize TextToSpeech
        tts = new TextToSpeech(this, status -> {
            if (status == TextToSpeech.SUCCESS) {
                tts.setLanguage(Locale.US);
            }
        });

        // Handle icon click
        icon.setOnClickListener(v -> {
            if (!isSpeaking) {
                String text = deccription.getText().toString();
                tts.speak(text, TextToSpeech.QUEUE_FLUSH, null, null);
                icon.setImageDrawable(pauseIcon);
                isSpeaking = true;
            } else {
                tts.stop();
                icon.setImageDrawable(playIcon);
                isSpeaking = false;
            }
        });
    }

    @Override
    protected void onDestroy() {
        if (tts != null) {
            tts.stop();
            tts.shutdown();
        }
        super.onDestroy();
    }
    @Override
    protected void onPause() {
        super.onPause();
        if (tts != null && isSpeaking) {
            tts.stop();
            icon.setImageDrawable(playIcon);
            isSpeaking = false;
        }
    }
}