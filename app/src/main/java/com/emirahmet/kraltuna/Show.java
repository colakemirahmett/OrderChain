package com.emirahmet.kraltuna;

import androidx.appcompat.app.AppCompatActivity;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import com.emirahmet.kraltuna.databinding.ActivityShowBinding;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

public class Show extends AppCompatActivity {

    private SharedPreferences sharedPreferences;

    private ActivityShowBinding binding;
    ArrayList<String> smetin;
    String seskimetin;
    String syenimetin;
    ArrayList<String> nmetin;
    String neskimetin;
    String nyenimetin;
    ArrayList<String> kmetin;
    String keskimetin;
    String kyenimetin;
    ArrayList<String> cmetin;
    String ceskimetin;
    String cyenimetin;
    ArrayList<String> ametin;
    String aeskimetin;
    String ayenimetin;
    ArrayList<String> veresiyeler;
    String veresiyemetin;
    String chip;
    Float yenikasa;
    Float tam;
    String ekle;
    LocalDate today;
    SharedPreferences sharedPreferencess;

    int i=0;
    private static final String LAST_RESET_KEY = "last_reset_time";
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding=ActivityShowBinding.inflate(getLayoutInflater());
        View view=binding.getRoot();
        setContentView(view);

        smetin=new ArrayList<>();
        nmetin=new ArrayList<>();
        cmetin=new ArrayList<>();
        kmetin=new ArrayList<>();
        ametin=new ArrayList<>();
        veresiyeler=new ArrayList<>();
        yenikasa=0.f;

        ayenimetin="";
        nyenimetin="";
        syenimetin="";
        cyenimetin="";
        kyenimetin="";
        veresiyemetin="";

       // Float kar=sharedPreferences.getFloat("kar",0);
       // Float mevcutkasa=sharedPreferences.getFloat("yenikasa",0);
        //Float yenikasa=kar+mevcutkasa;
       // sharedPreferences.edit().putFloat("yenikasa",yenikasa).apply();;


        sharedPreferences=getSharedPreferences("com.emirahmet.kraltuna",MODE_PRIVATE);
        sharedPreferencess=getSharedPreferences("com.emirahmet.kraltunaa",MODE_PRIVATE);
        Float yenikasa=sharedPreferences.getFloat("yenikasa",0);
        Float masraf=sharedPreferences.getFloat("yenikasaa",0);
        tam=yenikasa-masraf;
        binding.textf.setText("Getirmen gereken para= "+tam+".tl(Masraflar Cıkılmış Hali)+\n"+sharedPreferences.getString("ekle","")+sharedPreferences.getString("eklen",""));


        int sayder05=sharedPreferences.getInt("sayder05",0);
        int sbulak05=sharedPreferences.getInt("sbulak05",0);
        int sayder15=sharedPreferences.getInt("sayder15",0);
        int sbulak15=sharedPreferences.getInt("sbulak15",0);
        int sayder5=sharedPreferences.getInt("sayder5",0);
        int sbulak5=sharedPreferences.getInt("sbulak5",0);
        int sayder19=sharedPreferences.getInt("sayder19",0);
        int ssodasade=sharedPreferences.getInt("ssodasade",0);
        int ssoda200=sharedPreferences.getInt("ssoda200",0);
        int ssoda250=sharedPreferences.getInt("ssoda250",0);
        int ssodamandalina=sharedPreferences.getInt("ssodamandalina",0);
        int sayderbardak=sharedPreferences.getInt("sayderbardak",0);
        int sbulakbardak=sharedPreferences.getInt("sbulakbardak",0);
        int sdidi330=sharedPreferences.getInt("sdidi330",0);
        int sdidi500=sharedPreferences.getInt("sdidi500",0);
        int sdidi25=sharedPreferences.getInt("sdidi25",0);
        prints(sayder05,"Ayder 05= ");
        prints(sbulak05,"Bulak 05= ");
        prints(sayder15,"Ayder 1.5= ");
        prints(sbulak15,"Bulak 1.5= ");
        prints(sayder5,"Ayder 5= ");
        prints(sbulak5,"Bulak 5= ");
        prints(sayder19,"19= ");
        prints(ssodasade,"Soda sade= ");
        prints(ssoda200,"Soda 200= ");
        prints(ssoda250,"Soda 250= ");
        prints(ssodamandalina,"Mandalina= ");
        prints(sayderbardak,"Ayder Bardak= ");
        prints(sbulakbardak,"Bulak Bardak= ");
        prints(sdidi330,"Didi 330= ");
        prints(sdidi500,"Didi 500= ");
        prints(sdidi25,"Didi 2.5= ");
        for (int i=0;i<smetin.size();i++){
            if(smetin.get(i)!=null){
                seskimetin=smetin.get(i)+"\n";
            }

            syenimetin=seskimetin+syenimetin;
        }


        int nayder05=sharedPreferences.getInt("nayder05",0);
        int nkardag05=sharedPreferences.getInt("nkardag05",0);
        int nayder15=sharedPreferences.getInt("nayder15",0);
        int nayder5=sharedPreferences.getInt("nayder5",0);
        int nayder19=sharedPreferences.getInt("nayder19",0);
        int nsodasade=sharedPreferences.getInt("nsodasade",0);
        int nsoda200=sharedPreferences.getInt("nsoda200",0);
        int nsoda250=sharedPreferences.getInt("nsoda250",0);
        int nsodamandalina=sharedPreferences.getInt("nsodamandalina",0);
        int nayderbardak=sharedPreferences.getInt("nayderbardak",0);
        int nkardagbardak=sharedPreferences.getInt("nkardagbardak",0);
        int ndidi330=sharedPreferences.getInt("ndidi330",0);
        int ndidi500=sharedPreferences.getInt("ndidi500",0);
        int ndidi25=sharedPreferences.getInt("ndidi25",0);
        int ndinamik=sharedPreferences.getInt("ndinamik",0);
        int ndinamik330=sharedPreferences.getInt("ndinamik330",0);
        int ncola330=sharedPreferences.getInt("ncola330",0);
        int nfanta330=sharedPreferences.getInt("nfanta330",0);
        int ncola1=sharedPreferences.getInt("ncola1",0);
        int nportakal15=sharedPreferences.getInt("nportakal15",0);
        int ncola25=sharedPreferences.getInt("ncola25",0);
        int nfanta25=sharedPreferences.getInt("nfanta25",0);

        printn(nayder05,"Ayder 05= ");
        printn(nkardag05,"Kardag 0.5= ");
        printn(nayder15,"Ayder 1.5= ");
        printn(nayder5,"Ayder 5= ");
        printn(nayder19,"19= ");
        printn(nsodasade,"Soda sade= ");
        printn(nsoda200,"Soda 200= ");
        printn(nsoda250,"Soda 250= ");
        printn(nsodamandalina,"Mandalina= ");
        printn(nayderbardak,"Ayder Bardak= ");
        printn(nkardagbardak,"Kardag Bardak= ");
        printn(ndidi330,"Didi 330= ");
        printn(ndidi500,"Didi 500= ");
        printn(ndidi25,"Didi 2.5= ");
        printn(ndinamik,"Dinamik= ");
        printn(ndinamik330,"Dinamik 330= ");
        printn(ncola330,"Coca-Cola 330= ");
        printn(nfanta330,"Fanta 330= ");
        printn(ncola1,"Coca-Cola 1L= ");
        printn(nportakal15,"Portakal 1.5= ");
        printn(ncola25,"Coca-Cola 2.5= ");
        printn(nfanta25,"Fanta 2.5= ");
        for (int i=0;i<nmetin.size();i++){
            if(nmetin.get(i)!=null){
                neskimetin=nmetin.get(i)+"\n";
            }

            nyenimetin=neskimetin+nyenimetin;
        }
        int kkardag05=sharedPreferences.getInt("kkardag05",0);
        int kkardagbardak=sharedPreferences.getInt("kkardagbardak",0);
        printk(kkardag05,"Kardag 0.5= ");
        printk(kkardagbardak,"Kardag Bardak= ");
        for (int i=0;i<kmetin.size();i++){
            if(kmetin.get(i)!=null){
                keskimetin=kmetin.get(i)+"\n";
            }

            kyenimetin=keskimetin+kyenimetin;
        }
        int cbulak05=sharedPreferences.getInt("cbulak05",0);
        int cbulak15=sharedPreferences.getInt("cbulak15",0);
        int cbulakbardak=sharedPreferences.getInt("cbulakbardak",0);
        int cbulak5=sharedPreferences.getInt("cbulak5",0);
        printc(cbulak05,"Bulak 0.5= ");
        printc(cbulak15,"Bulak 1.5= ");
        printc(cbulakbardak,"Bulak Bardak= ");
        printc(cbulak5,"Bulak 5= ");
        for (int i=0;i<cmetin.size();i++){
            if(cmetin.get(i)!=null){
                ceskimetin=cmetin.get(i)+"\n";
            }

            cyenimetin=ceskimetin+cyenimetin;
        } int abulak05=sharedPreferences.getInt("abulak05",0);
        int abulak15=sharedPreferences.getInt("abulak15",0);
        int abulakbardak=sharedPreferences.getInt("abulakbardak",0);
        int abulak5=sharedPreferences.getInt("abulak5",0);
        printa(abulak05,"Bulak 0.5= ");
        printa(abulak15,"Bulak 1.5= ");
        printa(abulakbardak,"Bulak Bardak= ");
        printa(abulak5,"Bulak 5= ");
        for (int i=0;i<ametin.size();i++){
            if(ametin.get(i)!=null){
                aeskimetin=ametin.get(i)+"\n";
            }

            ayenimetin=aeskimetin+ayenimetin;
        }





        binding.sancaktutan.setText(syenimetin);
        binding.nasip.setText(nyenimetin);
        binding.karali.setText(kyenimetin);
        binding.canel.setText(cyenimetin);
        binding.arif.setText(ayenimetin);

    }

    public void prints(int a,String b){
        if(a!=0){
            smetin.add(b+ a);
        }
    }
    public void printn(int a,String b){
        if(a!=0){
            nmetin.add(b+ a);
        }
    }
    public void printk(int a,String b){
        if(a!=0){
            kmetin.add(b+ a);
        }
    }
    public void printc(int a,String b){
        if(a!=0){
            cmetin.add(b+ a);
        }
    }
    public void printa(int a,String b){
        if(a!=0){
            ametin.add(b+ a);
        }
    }
    public void turn(View view){
        Intent intent=new Intent(this, MainActivity.class);
        startActivity(intent);
    }
    public void sil(String a){
        sharedPreferences.edit().remove(a).apply();
    }
    public void onBackPressed() {
        Toast.makeText(Show.this, "AMAN DAYICIM BUTONLARI KULLANALIM ", Toast.LENGTH_SHORT).show();
    }
   public void clear(View view){

       AlertDialog.Builder builder = new AlertDialog.Builder(this);
       builder.setTitle("Verileri Sil");
       builder.setMessage("Emin misiniz?");
       builder.setPositiveButton("Evet", new DialogInterface.OnClickListener() {
           @Override
           public void onClick(DialogInterface dialog, int which) {
               sil("ekle");
               sil("eklen");
               sil("yenikasa");
               sil("yenikasaa");
               sil("sayder05");
               sil("sbulak05");
               sil("sayder15");
               sil("sbulak15");
               sil("sayder5");
               sil("sbulak5");
               sil("sayder19");
               sil("ssodasade");
               sil("ssoda200");
               sil("ssoda250");
               sil("ssodamandalina");
               sil("sayderbardak");
               sil("sbulakbardak");
               sil("sdidi330");
               sil("sdidi500");
               sil("sdidi25");
               sil("nayder05");
               sil("nkardag05");
               sil("nayder15");
               sil("ndinamik330");
               sil("nayder5");
               sil("ndinamik");
               sil("nayder19");
               sil("nsodasade");
               sil("nsoda200");
               sil("nsoda250");
               sil("nsodamandalina");
               sil("nayderbardak");
               sil("nkardagbardak");
               sil("ndidi330");
               sil("ndidi500");
               sil("ndidi25");
               sil("ncola33");
               sil("nfanta33");
               sil("ncola1");
               sil("nportakal15");
               sil("ncola25");
               sil("nfanta25");
               sil("kkardag05");
               sil("kkardagbardak");
               sil("cbulak05");
               sil("cbulak5");
               sil("cbulakbardak");
               sil("cbulak15");
               sil("abulak05");
               sil("abulak5");
               sil("abulakbardak");
               sil("abulak15");

               Toast.makeText(Show.this, "VERİLER SIFIRLANDI", Toast.LENGTH_SHORT).show();
               Intent intent=new Intent(Show.this,Show.class);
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
    public void aga(View view){

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Program Sıfırlalanacak");
        builder.setMessage("Program ilk haline dönecek emin misin?");
        builder.setPositiveButton("Evet", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                SharedPreferences.Editor editor = sharedPreferences.edit();
                editor.clear(); // Bütün verileri temizler
                editor.apply();
                SharedPreferences.Editor edit = sharedPreferencess.edit();
                edit.clear(); // Bütün verileri temizler
                edit.apply();



                Toast.makeText(Show.this, "PROGRAM BEBEK OLDU", Toast.LENGTH_SHORT).show();
                Intent intent=new Intent(Show.this,MainActivity.class);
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