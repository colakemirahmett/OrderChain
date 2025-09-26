package com.emirahmet.kraltuna;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import com.emirahmet.kraltuna.databinding.ActivityKaraliBinding;

public class Karali extends AppCompatActivity {

    private ActivityKaraliBinding binding;
    private SharedPreferences sharedPreferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
       binding=ActivityKaraliBinding.inflate(getLayoutInflater());
        View view=binding.getRoot();
        setContentView(view);
        sharedPreferences=getSharedPreferences("com.emirahmet.kraltuna",MODE_PRIVATE);

    }
    public void save(View view){
        if(!binding.kardag05.getText().toString().equals("")){
            saveit("kkardag05",Integer.parseInt(binding.kardag05.getText().toString()));
        }
        if(!binding.kardagBardak.getText().toString().equals("")){
            saveit("kkardagbardak",Integer.parseInt(binding.kardagBardak.getText().toString()));
        }
        Toast.makeText(this, "KAYDEDİLDİ", Toast.LENGTH_SHORT).show();
        Intent intent=new Intent(this, Show.class);
        startActivity(intent);
    }
    public void saveit(String name,int a){
        int smevcutsoda250=sharedPreferences.getInt(name,0);
        int syenisoda250=a+smevcutsoda250;
        sharedPreferences.edit().putInt(name,syenisoda250).apply();;
    }

    public void show(View view){
        Intent intent=new Intent(this, Show.class);
        startActivity(intent);
    }
    public void turn(View view){
        Intent intent=new Intent(this, MainActivity.class);
        startActivity(intent);
    }
}