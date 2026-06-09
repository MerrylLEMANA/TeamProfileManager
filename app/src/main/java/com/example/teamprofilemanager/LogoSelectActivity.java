package com.example.teamprofilemanager;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;

public class LogoSelectActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_logo_select);
    }

    // Cette méthode est appelée quand on clique sur un logo (android:onClick="setTeamLogo")
    public void setTeamLogo(View view) {
        ImageView selectedImage = (ImageView) view;
        Intent returnIntent = new Intent();
        returnIntent.putExtra("imageID", selectedImage.getId());
        setResult(RESULT_OK, returnIntent);
        finish(); // retourne à MainActivity
    }
}