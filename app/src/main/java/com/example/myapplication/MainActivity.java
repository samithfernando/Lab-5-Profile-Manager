package com.example.myapplication;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }


    ActivityResultLauncher<Intent> profileActivityResultLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            new ActivityResultCallback<ActivityResult>() {
                @Override
                public void onActivityResult(ActivityResult result) {
                    if (result.getResultCode()  == Activity.RESULT_OK){
                        Intent data = result.getData();
                        ImageView avatarImage = (ImageView) findViewById(R.id.avatarImage);
                        String imageName = data.getStringExtra("imageID");
                        int resId = getResources().getIdentifier(imageName, "drawable", getPackageName());
                        avatarImage.setImageResource(resId);

                    }
                }
            }
    );
    public void onSetAvatarButton(View view){
        Intent intent = new Intent(getApplicationContext(),ProfileActivity.class);
        profileActivityResultLauncher.launch(intent);
    }

    public void openInGoogleMaps(View view){
        EditText teamAddress = findViewById(R.id.teamAddress);
        Uri mapsIntentUrl = Uri.parse("https://www.google.co.in/maps?q="+teamAddress.getText());
        Intent  mapIntent = new Intent(Intent.ACTION_VIEW,mapsIntentUrl);

        mapIntent.setPackage("com.google.android.apps.maps");

        startActivity(mapIntent);
    }
}
