package com.example.api;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private static final long SPLASH_DURATION = 3000; // 3 segundos

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Iniciar animaciones
        startAnimations();

        // Navegar a MainActivity después del delay
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() {
            @Override
            public void run() {
                navigateToMain();
            }
        }, SPLASH_DURATION);
    }

    private void startAnimations() {
        CardView logoCard = findViewById(R.id.logoCard);
        TextView companyName = findViewById(R.id.companyName);
        TextView tagline = findViewById(R.id.tagline);
        ProgressBar progressBar = findViewById(R.id.progressBar);
        TextView loadingText = findViewById(R.id.loadingText);
        TextView versionText = findViewById(R.id.versionText);

        // Configurar valores iniciales para el logo
        logoCard.setScaleX(0.3f);
        logoCard.setScaleY(0.3f);

        // Animar logo con escala y fade
        logoCard.animate()
                .alpha(1f)
                .scaleX(1f)
                .scaleY(1f)
                .setDuration(800)
                .setInterpolator(new AccelerateDecelerateInterpolator())
                .start();

        // Configurar valores iniciales para el nombre
        companyName.setTranslationY(30f);

        // Animar nombre de la empresa
        companyName.animate()
                .alpha(1f)
                .translationY(0f)
                .setStartDelay(400)
                .setDuration(600)
                .setInterpolator(new AccelerateDecelerateInterpolator())
                .start();

        // Configurar valores iniciales para el tagline
        tagline.setTranslationY(30f);

        // Animar tagline
        tagline.animate()
                .alpha(1f)
                .translationY(0f)
                .setStartDelay(600)
                .setDuration(600)
                .setInterpolator(new AccelerateDecelerateInterpolator())
                .start();

        // Animar progress bar
        progressBar.animate()
                .alpha(1f)
                .setStartDelay(1000)
                .setDuration(500)
                .start();

        // Animar texto de carga
        loadingText.animate()
                .alpha(1f)
                .setStartDelay(1200)
                .setDuration(500)
                .start();

        // Animar versión
        versionText.animate()
                .alpha(1f)
                .setStartDelay(1400)
                .setDuration(500)
                .start();
    }

    private void navigateToMain() {
        Intent intent = new Intent(this, MainActivity.class);
        startActivity(intent);

        // Transición suave entre activities
        overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);

        finish();
    }

    @Override
    public void onBackPressed() {
        // Desactivar botón back durante el splash
        // No llamar a super.onBackPressed()
    }
}