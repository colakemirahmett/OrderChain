package com.emirahmet.kraltuna;

import androidx.appcompat.app.AppCompatActivity;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import com.emirahmet.kraltuna.databinding.ActivitySiparisGecmisimBinding;

public class SiparisGecmisim extends AppCompatActivity {


    private ActivitySiparisGecmisimBinding binding;
    SharedPreferences sharedPreferences;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding=ActivitySiparisGecmisimBinding.inflate(getLayoutInflater());
        View view=binding.getRoot();
        setContentView(view);
        sharedPreferences=getSharedPreferences("com.emirahmet.kraltunaa", MODE_PRIVATE);
        binding.text.setText(sharedPreferences.getString("nekle",""));
    }
    public void temizle(View view){
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Verileri Sil");
        builder.setMessage("Emin misiniz?");
        builder.setPositiveButton("Evet", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                binding.text.setText("");
                SharedPreferences.Editor editor = sharedPreferences.edit();
                editor.clear(); // Bütün verileri temizler
                editor.apply();

                Toast.makeText(SiparisGecmisim.this, "VERİLER SIFIRLANDI", Toast.LENGTH_SHORT).show();
                Intent intent=new Intent(SiparisGecmisim.this,MainActivity.class);
                startActivity(intent);
            }
        });

        builder.setNegativeButton("Hayır", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {

                dialog.cancel();
            }
        });


        AlertDialog dialog = builder.create();
        dialog.show();

    }
}