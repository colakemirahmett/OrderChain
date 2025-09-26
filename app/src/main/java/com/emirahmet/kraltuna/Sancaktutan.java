package com.emirahmet.kraltuna;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import com.emirahmet.kraltuna.databinding.ActivitySancaktutanBinding;

import java.util.ArrayList;

public class Sancaktutan extends AppCompatActivity {


    ArrayList<String> smetin;
    String seskimetin;
    String syenimetin;
    private ActivitySancaktutanBinding binding;
    private SharedPreferences sharedPreferences;
    int sayder05;
    int sbulak05;
    int sayder15;
    int sbulak15;
    int sayder5;
    int sbulak5;
    int sayder19;
    int ssodasade ;
    int ssoda200 ;
    int ssoda250 ;
    int ssodamandalina;
    int sayderbardak;
    int sbulakbardak;
    int sdidi330;
    int sdidi500;
    int sdidi25;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        smetin = null;
        binding = ActivitySancaktutanBinding.inflate(getLayoutInflater());
        View view = binding.getRoot();
        setContentView(view);
        sharedPreferences = getSharedPreferences("com.emirahmet.kraltuna", MODE_PRIVATE);


    }

    public void save(View view){
            if (!binding.ayder05.getText().toString().equals("")) {
                saveit("sayder05", Integer.parseInt(binding.ayder05.getText().toString()));
            }
            if (!binding.bulak05.getText().toString().equals("")) {
                saveit("sbulak05", Integer.parseInt(binding.bulak05.getText().toString()));
            }
            if (!binding.ayder15.getText().toString().equals("")) {
                saveit("sayder15", Integer.parseInt(binding.ayder15.getText().toString()));
            }
            if (!binding.bulak15.getText().toString().equals("")) {
                saveit("sbulak15", Integer.parseInt(binding.bulak15.getText().toString()));
            }
            if (!binding.ayder5.getText().toString().equals("")) {
                saveit("sayder5", Integer.parseInt(binding.ayder5.getText().toString()));
            }
            if (!binding.bulak5.getText().toString().equals("")) {
                saveit("sbulak5", Integer.parseInt(binding.bulak5.getText().toString()));
            }
            if (!binding.ayder19.getText().toString().equals("")) {
                saveit("sayder19", Integer.parseInt(binding.ayder19.getText().toString()));
            }
            if (!binding.sodaSade.getText().toString().equals("")) {
                saveit("ssodasade", Integer.parseInt(binding.sodaSade.getText().toString()));
            }
            if (!binding.soda200.getText().toString().equals("")) {
                saveit("ssoda200", Integer.parseInt(binding.soda200.getText().toString()));
            }
            if (!binding.soda250.getText().toString().equals("")) {
                saveit("ssoda250", Integer.parseInt(binding.soda250.getText().toString()));
            }
            if (!binding.sodaMandalina.getText().toString().equals("")) {
                saveit("ssodamandalina", Integer.parseInt(binding.sodaMandalina.getText().toString()));
            }
            if (!binding.ayderBardak.getText().toString().equals("")) {
                saveit("sayderbardak", Integer.parseInt(binding.ayderBardak.getText().toString()));
            }
            if (!binding.bulakBardak.getText().toString().equals("")) {
                saveit("sbulakbardak", Integer.parseInt(binding.bulakBardak.getText().toString()));
            }

            if (!binding.didi330.getText().toString().equals("")) {
                saveit("sdidi330", Integer.parseInt(binding.didi330.getText().toString()));
            }
            if (!binding.didi500.getText().toString().equals("")) {
                saveit("sdidi500", Integer.parseInt(binding.didi500.getText().toString()));
            }
            if (!binding.didi25.getText().toString().equals("")) {
                saveit("sdidi25", Integer.parseInt(binding.didi25.getText().toString()));
            }

            Toast.makeText(this, "KAYDEDİLDİ", Toast.LENGTH_SHORT).show();
        Intent intent=new Intent(this, Show.class);
        startActivity(intent);
        }




    public void saveit(String name,int a){
        int smevcutsoda250=sharedPreferences.getInt(name,0);
        int syenisoda250=a+smevcutsoda250;
        sharedPreferences.edit().putInt(name,syenisoda250).apply();
    }

    public void show(View view){

    }
    public void turn(View view){
        Intent intent=new Intent(this, MainActivity.class);
        startActivity(intent);
    }

}