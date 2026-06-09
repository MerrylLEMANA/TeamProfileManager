package com.example.teamprofilemanager;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    private ImageView logoImage;
    private String drawableName = "ic_logo_00";
    private ActivityResultLauncher<Intent> logoLauncher;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        logoImage = findViewById(R.id.logoImage);

        logoLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                        int imageID = result.getData().getIntExtra("imageID", R.id.teamid00);
                        if (imageID == R.id.teamid00) drawableName = "ic_logo_00";
                        else if (imageID == R.id.teamid01) drawableName = "ic_logo_01";
                        else if (imageID == R.id.teamid02) drawableName = "ic_logo_02";
                        else if (imageID == R.id.teamid03) drawableName = "ic_logo_03";
                        else if (imageID == R.id.teamid04) drawableName = "ic_logo_04";
                        else if (imageID == R.id.teamid05) drawableName = "ic_logo_05";
                        else drawableName = "ic_logo_00";

                        int resID = getResources().getIdentifier(drawableName, "drawable", getPackageName());
                        logoImage.setImageResource(resID);
                    }
                });
    }

    public void setLogo(View view) {
        Intent intent = new Intent(this, LogoSelectActivity.class);
        logoLauncher.launch(intent);
    }

    public void openInGoogleMaps(View view) {
        EditText postalCodeEdit = findViewById(R.id.postalCode);
        String postalCode = postalCodeEdit.getText().toString();

        if (postalCode.isEmpty()) {
            Toast.makeText(this, "Please enter a postal code", Toast.LENGTH_SHORT).show();
            return;
        }

        Uri gmmIntentUri = Uri.parse("geo:0,0?q=" + Uri.encode(postalCode));
        Intent mapIntent = new Intent(Intent.ACTION_VIEW, gmmIntentUri);

        if (mapIntent.resolveActivity(getPackageManager()) != null) {
            startActivity(mapIntent);
        } else {
            Uri browserUri = Uri.parse("https://maps.google.com/maps?q=" + Uri.encode(postalCode));
            Intent browserIntent = new Intent(Intent.ACTION_VIEW, browserUri);
            startActivity(browserIntent);
        }
    }

    public void submit(View view) {
        EditText teamNameEdit = findViewById(R.id.teamName);
        EditText postalCodeEdit = findViewById(R.id.postalCode);
        String teamName = teamNameEdit.getText().toString();
        String postalCode = postalCodeEdit.getText().toString();

        Team team = new Team(teamName, postalCode, drawableName);

        Intent intent = new Intent(MainActivity.this, ConfirmationActivity.class);
        intent.putExtra("teamInfo", team);
        startActivity(intent);
    }
}