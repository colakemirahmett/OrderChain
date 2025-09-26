package com.emirahmet.kraltuna;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import com.emirahmet.kraltuna.databinding.ActivityMasrafBinding;
import com.emirahmet.kraltuna.databinding.ActivityNotBinding;

public class Not extends AppCompatActivity {
    private ActivityNotBinding binding;
    private SharedPreferences sharedPreferences;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding=ActivityNotBinding.inflate(getLayoutInflater());
        View view=binding.getRoot();
        setContentView(view);

        sharedPreferences=getSharedPreferences("com.emirahmet.kraltuna",MODE_PRIVATE);
        sharedPreferences.edit().putString("ahmet","emir").apply();
        sharedPreferences.edit().putString("siparis","b").apply();
    }
    public void save(View view){
        String name=binding.siparisName.getText().toString();
        sharedPreferences.edit().putString("notisim","a"+name).apply();
        sharedPreferences.edit().putString("not"+"a"+binding.siparisName.getText().toString(),"NOT !!\n"+binding.siparisName.getText().toString()).apply();
        Intent intent=new Intent(this,SiparisGoster.class);
        sharedPreferences.edit().putString("notmu","not").apply();
        Toast.makeText(this,"Not Eklendi",Toast.LENGTH_LONG).show();
        startActivity(intent);
    }
}