package com.example.teamprofilemanager;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ConfirmationActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_confirmation);

        // Récupérer l'objet Team passé par l'intent
        Team team = (Team) getIntent().getSerializableExtra("teamInfo");

        TextView teamNameView = findViewById(R.id.teamNameTextViewId);
        TextView postalCodeView = findViewById(R.id.postalCodeTextViewId);
        ImageView logoView = findViewById(R.id.teamLogoId);

        teamNameView.setText(team.getName());
        postalCodeView.setText(team.getPostalCode());

        int resID = getResources().getIdentifier(team.getDrawableName(), "drawable", getPackageName());
        logoView.setImageResource(resID);
    }
}