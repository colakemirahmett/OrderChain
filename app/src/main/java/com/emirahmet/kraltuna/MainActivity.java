package com.emirahmet.kraltuna;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;

import com.emirahmet.kraltuna.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;
    private SharedPreferences sharedPreferences;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding=ActivityMainBinding.inflate(getLayoutInflater());
        View view=binding.getRoot();
        sharedPreferences = getSharedPreferences("com.emirahmet.kraltuna", MODE_PRIVATE);
        setContentView(view);

    }

    public void nasip(View view){
        Intent intent=new Intent(this, Nasip.class);
        startActivity(intent);
    }
    public void arif(View view){
        Intent intent=new Intent(this, Arif.class);
        startActivity(intent);
    }
    public void sancaktutan(View view){
        Intent intent=new Intent(this, Sancaktutan.class);
        startActivity(intent);
    }
    public void karali(View view){
        Intent intent=new Intent(this, Karali.class);
        startActivity(intent);
    }
    public void siparisgecmisim(View view){
        Intent intent=new Intent(this, SiparisGecmisim.class);
        startActivity(intent);
    }
    public void canel(View view){
        Intent intent=new Intent(this, Canel.class);
        startActivity(intent);
    }

    public void show(View view){
        Intent intent=new Intent(this, Show.class);
        startActivity(intent);
    }

    public void showorder(View view){
        Intent intent=new Intent(this, SiparisGoster.class);
        sharedPreferences.edit().putString("siparis","a").apply();
        startActivity(intent);
    }
}