package com.example.smd_6a_s26_3;

import static android.view.View.GONE;
import static android.view.View.INVISIBLE;
import static android.view.View.VISIBLE;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.textfield.TextInputEditText;

public class MainActivity extends AppCompatActivity {

    Button btnOpenSecondActiivty, btnGetInfo;
    TextInputEditText tietName;
    TextView tvSecondName;
    ImageView ivCall, ivMap, ivBrowser;

    ActivityResultLauncher<Intent> getInfoLauncher;
    String name, url, phone, address;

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
        init();

        getInfoLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result->{
                    if(result.getResultCode() == RESULT_CANCELED)
                    {
                        Toast.makeText(this, "You have to give the information", Toast.LENGTH_SHORT).show();
                    }
                    else if(result.getResultCode()==RESULT_OK && result.getData()!=null)
                    {
                        Intent i = result.getData();
                        name = i.getStringExtra("name_key");
                        url = i.getStringExtra("url_key");
                        address = i.getStringExtra("address_key");
                        phone = i.getStringExtra("phone_key");

                        ivBrowser.setVisibility(VISIBLE);
                        tvSecondName.setVisibility(VISIBLE);
                        ivCall.setVisibility(VISIBLE);
                        ivMap.setVisibility(VISIBLE);
                        tvSecondName.setText(name);
                    }
                }
        );

        btnOpenSecondActiivty.setOnClickListener((view)->{
            String name = tietName.getText().toString().trim();
            if(name.length()==0)
            {
                tietName.setError("Name can't be empty.");
                return;
            }

            Intent intent = new Intent(MainActivity.this, SecondActivity.class);
            intent.putExtra("name_key", name);
            startActivity(intent);
            finish();
        });

        btnGetInfo.setOnClickListener((v)->{
            getInfoLauncher.launch(new Intent(MainActivity.this, GetInfoActivity.class));
        });

        ivBrowser.setOnClickListener((v)->{
            Intent i = new Intent(Intent.ACTION_VIEW);
            i.setData(Uri.parse(url));
            startActivity(i);
        });

        ivCall.setOnClickListener((v)->{
            Intent i = new Intent(Intent.ACTION_DIAL);
            i.setData(Uri.parse("tel:"+phone));
            startActivity(i);
        });

        ivMap.setOnClickListener((v)->{
            Intent i = new Intent(Intent.ACTION_VIEW);
            i.setData(Uri.parse("google.navigation:q="+address));
            i.setPackage("com.google.android.apps.maps");
            startActivity(i);
        });
    }

    private void init()
    {
        btnOpenSecondActiivty = findViewById(R.id.btnOpenSecondActiivty);
        tietName = findViewById(R.id.tietName);
        tvSecondName = findViewById(R.id.tvSecondName);
        ivBrowser = findViewById(R.id.ivBrowser);
        ivCall = findViewById(R.id.ivCall);
        ivMap = findViewById(R.id.ivMap);
        btnGetInfo = findViewById(R.id.btnGetInfo);

        tvSecondName.setVisibility(GONE);
        ivMap.setVisibility(GONE);
        ivCall.setVisibility(GONE);
        ivBrowser.setVisibility(GONE);
    }

}