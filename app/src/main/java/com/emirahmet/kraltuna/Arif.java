package com.emirahmet.kraltuna;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import com.emirahmet.kraltuna.databinding.ActivityArifBinding;
import com.emirahmet.kraltuna.databinding.ActivityCanelBinding;

public class Arif extends AppCompatActivity {

    private ActivityArifBinding binding;
    private SharedPreferences sharedPreferences;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding= ActivityArifBinding.inflate(getLayoutInflater());
        View view=binding.getRoot();
        setContentView(view);
        sharedPreferences=getSharedPreferences("com.emirahmet.kraltuna",MODE_PRIVATE);
    }
    public void save(View view){

        if(!binding.bulak05.getText().toString().equals("")){
            saveit("abulak05",Integer.parseInt(binding.bulak05.getText().toString()));
        }
        if(!binding.bulak15.getText().toString().equals("")){
            saveit("abulak15",Integer.parseInt(binding.bulak15.getText().toString()));
        }
        if(!binding.bulakBardak.getText().toString().equals("")){
            saveit("abulakbardak",Integer.parseInt(binding.bulakBardak.getText().toString()));
        }
        if(!binding.bulak5.getText().toString().equals("")){
            saveit("abulak5",Integer.parseInt(binding.bulak5.getText().toString()));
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
