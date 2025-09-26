package com.emirahmet.kraltuna;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import com.emirahmet.kraltuna.databinding.ActivityMasrafBinding;

public class Masraf extends AppCompatActivity {

    private ActivityMasrafBinding binding;
    private SharedPreferences sharedPreferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding=ActivityMasrafBinding.inflate(getLayoutInflater());
        View view=binding.getRoot();
        setContentView(view);
        sharedPreferences=getSharedPreferences("com.emirahmet.kraltuna",MODE_PRIVATE);
        sharedPreferences.edit().putString("notmu","degil").apply();

    }
    public void save(View view){
        String siparisName=binding.siparisName.getText().toString();
        Float kar=Float.parseFloat(binding.siparisNametl.getText().toString());
        Float mevcutkasa=sharedPreferences.getFloat("yenikasaa",0);
        Float yenikasa=kar+mevcutkasa;
        sharedPreferences.edit().putFloat("yenikasaa",yenikasa).apply();;
        sharedPreferences.edit().putString("ahmet","ahmet").apply();
        String ınput="MASRAF "+siparisName+"= "+kar+".TL\n";
        sharedPreferences.edit().putString("inputa"+siparisName,ınput).apply();
        String veresiye=sharedPreferences.getString("inputa"+siparisName,"");
        sharedPreferences.edit().putString("masraf"+siparisName,veresiye).apply();
        String chip=sharedPreferences.getString("masraf"+siparisName,"");
        String ekle= sharedPreferences.getString("eklen","");
        String ne=ekle+chip;
        sharedPreferences.edit().putString("eklen",ne).apply();
        Intent intent=new Intent(this,SiparisGoster.class);
        Toast.makeText(this,"Masraf Eklendi",Toast.LENGTH_LONG).show();
        startActivity(intent);

    }
}