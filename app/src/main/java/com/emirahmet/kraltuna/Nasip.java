package com.emirahmet.kraltuna;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import com.emirahmet.kraltuna.databinding.ActivityNasipBinding;

public class Nasip extends AppCompatActivity {



    private ActivityNasipBinding binding;
    private SharedPreferences sharedPreferences;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding=ActivityNasipBinding.inflate(getLayoutInflater());
        View view=binding.getRoot();
        setContentView(view);
        sharedPreferences=getSharedPreferences("com.emirahmet.kraltuna",MODE_PRIVATE);
    }
    public void save(View view){
        if(!binding.ayder05.getText().toString().equals("")) {
            saveit("nayder05",Integer.parseInt(binding.ayder05.getText().toString()));
        }
        if(!binding.kardag05.getText().toString().equals("")){
            saveit("nkardag05",Integer.parseInt(binding.kardag05.getText().toString()));
        }
        if(!binding.kardagBardak.getText().toString().equals("")){
            saveit("nkardagbardak",Integer.parseInt(binding.kardagBardak.getText().toString()));
        }

        if(!binding.ayder15.getText().toString().equals("")){
            saveit("nayder15",Integer.parseInt(binding.ayder15.getText().toString()));
        }

        if(!binding.ayder5.getText().toString().equals("")){
            saveit("nayder5",Integer.parseInt(binding.ayder5.getText().toString()));
        }

        if(!binding.ayder19.getText().toString().equals("")){
            saveit("nayder19",Integer.parseInt(binding.ayder19.getText().toString()));
        }
        if(!binding.sodaSade.getText().toString().equals("")){
            saveit("nsodasade",Integer.parseInt(binding.sodaSade.getText().toString()));
        }
        if(!binding.soda200.getText().toString().equals("")){
            saveit("nsoda200",Integer.parseInt(binding.soda200.getText().toString()));
        }
        if(!binding.soda250.getText().toString().equals("")){
            saveit("nsoda250",Integer.parseInt(binding.soda250.getText().toString()));
        }
        if(!binding.sodaMandalina.getText().toString().equals("")){
            saveit("nsodamandalina",Integer.parseInt(binding.sodaMandalina.getText().toString()));
        }
        if(!binding.ayderBardak.getText().toString().equals("")){
            saveit("nayderbardak",Integer.parseInt(binding.ayderBardak.getText().toString()));
        }


        if(!binding.didi330.getText().toString().equals("")){
            saveit("ndidi330",Integer.parseInt(binding.didi330.getText().toString()));
        }
        if(!binding.didi500.getText().toString().equals("")){
            saveit("ndidi500",Integer.parseInt(binding.didi500.getText().toString()));
        }
        if(!binding.didi25.getText().toString().equals("")){
            saveit("ndidi25",Integer.parseInt(binding.didi25.getText().toString()));
        }
        if(!binding.dinamikMeyve.getText().toString().equals("")){
            saveit("ndinamik",Integer.parseInt(binding.dinamikMeyve.getText().toString()));
        }
        if(!binding.dinamik330.getText().toString().equals("")){
            saveit("ndinamik330",Integer.parseInt(binding.dinamik330.getText().toString()));
        }
        if(!binding.cola330.getText().toString().equals("")){
            saveit("ncola330",Integer.parseInt(binding.cola330.getText().toString()));
        }
        if(!binding.fanta330.getText().toString().equals("")){
            saveit("nfanta330",Integer.parseInt(binding.fanta330.getText().toString()));
        }
        if(!binding.cola1.getText().toString().equals("")){
            saveit("ncola1",Integer.parseInt(binding.cola1.getText().toString()));
        }
        if(!binding.portakal15.getText().toString().equals("")){
            saveit("nportakal15",Integer.parseInt(binding.portakal15.getText().toString()));
        }
        if(!binding.cola25.getText().toString().equals("")){
            saveit("ncola25",Integer.parseInt(binding.cola25.getText().toString()));
        }
        if(!binding.fanta25.getText().toString().equals("")){
            saveit("nfanta25",Integer.parseInt(binding.fanta25.getText().toString()));
        }




        Toast.makeText(this, "BU AMINA KODUGUMDAN ALMASAYDIN DA TUNA NEYSE EKLEDİM", Toast.LENGTH_SHORT).show();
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