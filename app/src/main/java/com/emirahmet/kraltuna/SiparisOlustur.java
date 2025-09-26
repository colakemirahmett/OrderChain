package com.emirahmet.kraltuna;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import com.emirahmet.kraltuna.databinding.ActivityNasipBinding;
import com.emirahmet.kraltuna.databinding.ActivitySiparisOlusturBinding;

import java.util.ArrayList;

public class SiparisOlustur extends AppCompatActivity {

    private ActivitySiparisOlusturBinding binding;
    private SharedPreferences sharedPreferences;

    private int deger;
    ArrayList<String> nmetin;
    String neskimetin;
    String nyenimetin;
    Float toplam;
    Float ayder05;
    Float kardag05;
    Float bulak05;
    Float ayder15;
    Float bulak15;
    Float ayder5;
    Float bulak5;
    Float ayder19;
    Float sodasade;
    Float soda200;
    Float sodaelma;
    Float sodavisne;
    Float sodakarpuz;
    Float sodalimon;
    Float sodaguava;
    Float sodakara;
    Float sodayesil;
    Float sodanar;

    Float soda250;
    Float sodanarr;
    Float sodalimonc;
    Float sodalimonata;
    Float sodamandalina;
    Float ayderbardak;
    Float bulakbardak;
    Float kardagbardak;
    Float didi330;
    Float didibergamot;
    Float didilimon;
    Float didi500;
    Float didibergamott;
    Float didilimonn;
    Float didi25;
    Float didibergamottt;
    Float didilimonnn;
    Float dinamik;
    Float dinamikvisne;
    Float dinamikkarısık;
    Float dinamik330;
    Float dinamik330visne;
    Float dinamik330karısık;
    Float cola330;
    Float fanta330;
    Float cola1;
    Float portakal15;
    Float cola25;
    Float fanta25;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        toplam = 0.0f;
        super.onCreate(savedInstanceState);
        binding=ActivitySiparisOlusturBinding.inflate(getLayoutInflater());
        View view=binding.getRoot();
        setContentView(view);
         deger=1;
        nmetin=new ArrayList<>();
        sharedPreferences=getSharedPreferences("com.emirahmet.kraltuna",MODE_PRIVATE);
        sharedPreferences.edit().putString("ahmet","emir").apply();
        sharedPreferences.edit().putString("deger","first").apply();
        sharedPreferences.edit().putString("notmu","degil").apply();
        if (sharedPreferences.getString("sifre","").equals("düzenle")){
            düzenle();
        }
        nyenimetin="";
    }

    public void düzenle(){
        sharedPreferences.edit().putString("deger","second").apply();
        String siparisName= sharedPreferences.getString("düzenlename","");
        binding.siparisName.setText(sharedPreferences.getString("düzenle_"+siparisName,""));
        check("ay05",siparisName,"ayder05",binding.ayder05,binding.ayder05Satis,"ayder05satis");
        check("kar05",siparisName,"kardag05",binding.kardag05,binding.kardag05Satis,"kardag05satis");
        check("bul05",siparisName,"bulak05",binding.bulak05,binding.bulak05Satis,"bulak05satis");
        check("bul15",siparisName,"bulak15",binding.bulak15,binding.bulak15Satis,"bulak15satis");
        check("bul5",siparisName,"bulak5",binding.bulak5,binding.bulak5Satis,"bulak5satis");
        check("bulbardak",siparisName,"bulakbardak",binding.bulakBardak,binding.bulakBardakSatis,"bulakbardaksatis");
        check("ay15",siparisName,"ayder15",binding.ayder15,binding.ayder15Satis,"ayder15satis");
        check("ay5",siparisName,"ayder5",binding.ayder5,binding.ayder5Satis,"ayder5satis");
        check("ay19",siparisName,"ayder19",binding.ayder19,binding.ayder19Satis,"ayder19satis");
        check("sade",siparisName,"sodasade",binding.sodaSade,binding.sodaSadeSatis,"sodasadesatis");
        check("soda2",siparisName,"soda200",binding.soda200,binding.soda200Satis,"soda200satis");
        check("elma",siparisName,"sodaelma",binding.sodaElma,binding.soda200Elma,"soda200elma");
        check("karpuz",siparisName,"sodakarpuz",binding.sodaKarpuz,binding.soda200Karpuz,"soda200karpuz");
        check("visne",siparisName,"sodavisne",binding.sodaVisne,binding.soda200Visne,"soda200visne");
        check("guava",siparisName,"sodaguava",binding.sodaGuava,binding.soda200Guava,"soda200guava");
        check("nar",siparisName,"sodanar",binding.sodaNar,binding.soda200Nar,"soda200nar");
        check("limon",siparisName,"sodalimon",binding.sodaLimon,binding.soda200Limon,"soda200limon");
        check("yesil",siparisName,"sodayesil",binding.sodaYesil,binding.soda200Yesil,"soda200yesil");
        check("kara",siparisName,"sodakara",binding.sodaKara,binding.soda200Kara,"soda200kara");
        check("soda25",siparisName,"soda250",binding.soda250,binding.soda250Satis,"soda250satis");
        check("narr",siparisName,"sodanarr",binding.sodaNarr,binding.soda250Nar,"soda250nar");
        check("limonc",siparisName,"sodalimonc",binding.sodaLimonc,binding.soda250Limonc,"soda250limonc");
        check("limonata",siparisName,"sodalimonata",binding.sodaLimonata,binding.soda250Limonata,"soda250limonata");
        check("sodam",siparisName,"sodamandalina",binding.sodaMandalina,binding.sodaMandalinaSatis,"sodamandalinasatis");
        check("aybardak",siparisName,"ayderbardak",binding.ayderBardak,binding.ayderBardakSatis,"ayderbardaksatis");
        check("karbardak",siparisName,"kardagbardak",binding.kardagBardak,binding.kardagBardakSatis,"kardagbardaksatis");
        check("didi3",siparisName,"didi330",binding.didi330,binding.didi330Satis,"didi330satis");
        check("dbergamot",siparisName,"didibergamot",binding.didiBergamot,binding.didi330Bergamot,"didi330bergamot");
        check("dlimon",siparisName,"didilimon",binding.didiLimon,binding.didi330Limon,"didi330limon");
        check("didi5",siparisName,"didi500",binding.didi500,binding.didi500Satis,"didi500satis");
        check("bergamot5",siparisName,"didibergamot500",binding.didiBergamot5,binding.didi500Bergamot,"didi500bergamot");
        check("limon5",siparisName,"didilimon500",binding.didiLimon5,binding.didi500Limon,"didi500limon");
        check("didi2",siparisName,"didi25",binding.didi25,binding.didi25Satis,"didi25satis");
        check("bergamot2",siparisName,"didibergamot25",binding.didiBergamot2,binding.didi25Bergamot,"didi25bergamot");
        check("limon2",siparisName,"didilimon25",binding.didiLimon2,binding.didi25Limon,"didi25limon");
        check("din",siparisName,"dinamik",binding.dinamikMeyve,binding.dinamikMeyveSatis,"dinamikmeyvesatis");
        check("dinvisne",siparisName,"dinamikvisne",binding.dinamikVisne,binding.dinamikMeyveVisne,"dinamikmeyvevisne");
        check("dinkarısık",siparisName,"dinamikkarısık",binding.dinamikKarSK,binding.dinamikMeyveKarSK,"dinamikmeyvekarsk");
        check("din3",siparisName,"dinamik330",binding.dinamik330,binding.dinamik330Satis,"dinamik330satis");
        check("dinvisne3",siparisName,"dinamikvisne330",binding.dinamikVisne3,binding.dinamik330Visne,"dinamik330visne");
        check("dinkarısık3",siparisName,"dinamikkarısık330",binding.dinamikKarSK3,binding.dinamik330KarSK,"dinamik330karsk");
        check("co33",siparisName,"cola330",binding.cola330,binding.cola330Satis,"cola330satis");
        check("fa33",siparisName,"fanta330",binding.fanta330,binding.fanta330Satis,"fanta330satis");
        check("co1",siparisName,"cola1",binding.cola1,binding.cola1Satis,"cola1satis");
        check("po15",siparisName,"portakal15",binding.portakal15,binding.portakal15Satis,"portakal15satis");
        check("co25",siparisName,"cola25",binding.cola25,binding.cola25Satis,"cola25satis");
        check("fa25",siparisName,"fanta25",binding.fanta25,binding.fanta25Satis,"fanta25satis");
    }
    public void check(String a, String b, String c, EditText text,EditText text2,String si){
        if(sharedPreferences.getInt(a+b,0)!=0){
            int x=sharedPreferences.getInt(c,0)-sharedPreferences.getInt(a+b,0);
            text.setText(""+sharedPreferences.getInt(a+b,0));
            text2.setText(""+sharedPreferences.getFloat(si+b,0));
            sharedPreferences.edit().putInt(c,x).apply();
            sharedPreferences.edit().putInt(a+b,0).apply();

        }
    }
    public void printn(int a,String b){
        if(a!=0){
            nmetin.add(b+ a);
        }
    }
    public void delete(View view){
        String siparisName= binding.siparisName.getText().toString();
        binding.siparisName.setText("");
        checkk("ay05",siparisName,"ayder05",binding.ayder05,binding.ayder05Satis,"ayder05satis");
        checkk("kar05",siparisName,"kardag05",binding.kardag05,binding.kardag05Satis,"kardag05satis");
        checkk("bul05",siparisName,"bulak05",binding.bulak05,binding.bulak05Satis,"bulak05satis");
        checkk("bul15",siparisName,"bulak15",binding.bulak15,binding.bulak15Satis,"bulak15satis");
        checkk("bul5",siparisName,"bulak5",binding.bulak5,binding.bulak5Satis,"bulak5satis");
        checkk("bulbardak",siparisName,"bulakbardak",binding.bulakBardak,binding.bulakBardakSatis,"bulakbardaksatis");
        checkk("ay15",siparisName,"ayder15",binding.ayder15,binding.ayder15Satis,"ayder15satis");
        checkk("ay5",siparisName,"ayder5",binding.ayder5,binding.ayder5Satis,"ayder5satis");
        checkk("ay19",siparisName,"ayder19",binding.ayder19,binding.ayder19Satis,"ayder19satis");
        checkk("sade",siparisName,"sodasade",binding.sodaSade,binding.sodaSadeSatis,"sodasadesatis");
        checkk("soda2",siparisName,"soda200",binding.soda200,binding.soda200Satis,"soda200satis");
        checkk("elma",siparisName,"sodaelma",binding.sodaElma,binding.soda200Elma,"soda200elma");
        checkk("karpuz",siparisName,"sodakarpuz",binding.sodaKarpuz,binding.soda200Karpuz,"soda200karpuz");
        checkk("visne",siparisName,"sodavisne",binding.sodaVisne,binding.soda200Visne,"soda200visne");
        checkk("guava",siparisName,"sodaguava",binding.sodaGuava,binding.soda200Guava,"soda200guava");
        checkk("nar",siparisName,"sodanar",binding.sodaNar,binding.soda200Nar,"soda200nar");
        checkk("limon",siparisName,"sodalimon",binding.sodaLimon,binding.soda200Limon,"soda200limon");
        checkk("yesil",siparisName,"sodayesil",binding.sodaYesil,binding.soda200Yesil,"soda200yesil");
        checkk("kara",siparisName,"sodakara",binding.sodaKara,binding.soda200Kara,"soda200kara");
        checkk("soda25",siparisName,"soda250",binding.soda250,binding.soda250Satis,"soda250satis");
        checkk("narr",siparisName,"sodanarr",binding.sodaNarr,binding.soda250Nar,"soda250nar");
        checkk("limonc",siparisName,"sodalimonc",binding.sodaLimonc,binding.soda250Limonc,"soda250limonc");
        checkk("limonata",siparisName,"sodalimonata",binding.sodaLimonata,binding.soda250Limonata,"soda250limonata");
        checkk("sodam",siparisName,"sodamandalina",binding.sodaMandalina,binding.sodaMandalinaSatis,"sodamandalinasatis");
        checkk("aybardak",siparisName,"ayderbardak",binding.ayderBardak,binding.ayderBardakSatis,"ayderbardaksatis");
        checkk("karbardak",siparisName,"kardagbardak",binding.kardagBardak,binding.kardagBardakSatis,"kardagbardaksatis");
        checkk("didi3",siparisName,"didi330",binding.didi330,binding.didi330Satis,"didi330satis");
        checkk("dbergamot",siparisName,"didibergamot",binding.didiBergamot,binding.didi330Bergamot,"didi330bergamot");
        checkk("dlimon",siparisName,"didilimon",binding.didiLimon,binding.didi330Limon,"didi330limon");
        checkk("didi5",siparisName,"didi500",binding.didi500,binding.didi500Satis,"didi500satis");
        checkk("bergamot5",siparisName,"didibergamot500",binding.didiBergamot5,binding.didi500Bergamot,"didi500bergamot");
        checkk("limon5",siparisName,"didilimon500",binding.didiLimon5,binding.didi500Limon,"didi500limon");
        checkk("didi2",siparisName,"didi25",binding.didi25,binding.didi25Satis,"didi25satis");
        checkk("bergamot2",siparisName,"didibergamot25",binding.didiBergamot2,binding.didi25Bergamot,"didi25bergamot");
        checkk("limon2",siparisName,"didilimon25",binding.didiLimon2,binding.didi25Limon,"didi25limon");
        checkk("din",siparisName,"dinamik",binding.dinamikMeyve,binding.dinamikMeyveSatis,"dinamikmeyvesatis");
        checkk("dinvisne",siparisName,"dinamikvisne",binding.dinamikVisne,binding.dinamikMeyveVisne,"dinamikmeyvevisne");
        checkk("dinkarısık",siparisName,"dinamikkarısık",binding.dinamikKarSK,binding.dinamikMeyveKarSK,"dinamikmeyvekarsk");
        checkk("din3",siparisName,"dinamik330",binding.dinamik330,binding.dinamik330Satis,"dinamik330satis");
        checkk("dinvisne3",siparisName,"dinamikvisne330",binding.dinamikVisne3,binding.dinamik330Visne,"dinamik330visne");
        checkk("dinkarısık3",siparisName,"dinamikkarısık330",binding.dinamikKarSK3,binding.dinamik330KarSK,"dinamik330karsk");
        checkk("co33",siparisName,"cola330",binding.cola330,binding.cola330Satis,"cola330satis");
        checkk("fa33",siparisName,"fanta330",binding.fanta330,binding.fanta330Satis,"fanta330satis");
        checkk("co1",siparisName,"cola1",binding.cola1,binding.cola1Satis,"cola1satis");
        checkk("po15",siparisName,"portakal15",binding.portakal15,binding.portakal15Satis,"portakal15satis");
        checkk("co25",siparisName,"cola25",binding.cola25,binding.cola25Satis,"cola25satis");
        checkk("fa25",siparisName,"fanta25",binding.fanta25,binding.fanta25Satis,"fanta25satis");
        sharedPreferences.edit().remove(siparisName).apply();
        sharedPreferences.edit().putString("ahmet","ahmet").apply();
        Intent intent=new Intent(this, SiparisGoster.class);
        startActivity(intent);
    }
    public void checkk(String a, String b, String c, EditText text,EditText text2,String si){
        sharedPreferences.edit().remove(a+b).apply();
        sharedPreferences.edit().remove(si+b).apply();
        text.setText("");
        text2.setText("");
    }


    public void save(View view){
        String yeniNyenimetin = "";
        if(!binding.siparisName.getText().toString().equals("")){
        if(!binding.siparisName.getText().toString().equals("")){
            sharedPreferences.edit().putString("name",binding.siparisName.getText().toString()).apply();
        }
        String name=binding.siparisName.getText().toString();
        String siparisKey = "siparis_" + name;
        if(!binding.ayder05.getText().toString().equals("")) {
            saveit("ayder05",Integer.parseInt(binding.ayder05.getText().toString()));

            int nayder05=Integer.parseInt(binding.ayder05.getText().toString());
            printn(nayder05,"Ayder 05= ");
                ayder05=Float.parseFloat(binding.ayder05Satis.getText().toString());
                sharedPreferences.edit().putFloat("ayder05satis"+name,ayder05).apply();
                toplam+=ayder05*nayder05;
                sharedPreferences.edit().putInt("ay05"+name,nayder05).apply();

            yeniNyenimetin += nmetin.get(nmetin.size() - 1) + "\n";

        }

        if(!binding.kardag05.getText().toString().equals("")){
            saveit("kardag05",Integer.parseInt(binding.kardag05.getText().toString()));
            int nkardag05=Integer.parseInt(binding.kardag05.getText().toString());
            printn(nkardag05,"Kardag 0.5= ");
                kardag05=Float.parseFloat(binding.kardag05Satis.getText().toString());
            sharedPreferences.edit().putFloat("kardag05satis"+name,kardag05).apply();
            sharedPreferences.edit().putInt("kar05"+name,nkardag05).apply();
            toplam+=kardag05*nkardag05;
            yeniNyenimetin += nmetin.get(nmetin.size() - 1) + "\n";
        }

        if (!binding.bulak05.getText().toString().equals("")) {
            saveit("bulak05", Integer.parseInt(binding.bulak05.getText().toString()));
            int nbulak05=Integer.parseInt(binding.bulak05.getText().toString());
            printn(nbulak05,"Bulak 05= ");

            bulak05=Float.parseFloat(binding.bulak05Satis.getText().toString());
            sharedPreferences.edit().putFloat("bulak05satis"+name,bulak05).apply();
            toplam+=bulak05*nbulak05;
            sharedPreferences.edit().putInt("bul05"+name,nbulak05).apply();
            yeniNyenimetin += nmetin.get(nmetin.size() - 1) + "\n";

        }

        if (!binding.bulak15.getText().toString().equals("")) {
            saveit("bulak15", Integer.parseInt(binding.bulak15.getText().toString()));
            int nbulak15=Integer.parseInt(binding.bulak15.getText().toString());
            printn(nbulak15,"Bulak 1.5= ");

                bulak15=Float.parseFloat(binding.bulak15Satis.getText().toString());
            sharedPreferences.edit().putFloat("bulak15satis"+name,bulak15).apply();
            toplam+=bulak15*nbulak15;
            sharedPreferences.edit().putInt("bul15"+name,nbulak15).apply();
            yeniNyenimetin += nmetin.get(nmetin.size() - 1) + "\n";

        }


        if(!binding.kardagBardak.getText().toString().equals("")){
            saveit("kardagbardak",Integer.parseInt(binding.kardagBardak.getText().toString()));
            int nkardagbardak=Integer.parseInt(binding.kardagBardak.getText().toString());
            printn(nkardagbardak,"Kardag Bardak= ");

                kardagbardak=Float.parseFloat(binding.kardagBardakSatis.getText().toString());
            sharedPreferences.edit().putFloat("kardagbardaksatis"+name,kardagbardak).apply();
            toplam+=kardagbardak*nkardagbardak;
            sharedPreferences.edit().putInt("karbardak"+name,nkardagbardak).apply();
            yeniNyenimetin += nmetin.get(nmetin.size() - 1) + "\n";

        }
            if(!binding.cola330.getText().toString().equals("")){
                saveit("cola330",Integer.parseInt(binding.cola330.getText().toString()));
                int ncola330=Integer.parseInt(binding.cola330.getText().toString());
                printn(ncola330,"Coca-Cola 330= ");

                cola330=Float.parseFloat(binding.cola330Satis.getText().toString());
                sharedPreferences.edit().putFloat("cola330satis"+name,cola330).apply();
                toplam+=cola330*ncola330;
                sharedPreferences.edit().putInt("co33"+name,ncola330).apply();
                yeniNyenimetin += nmetin.get(nmetin.size() - 1) + "\n";

            }
            if(!binding.fanta330.getText().toString().equals("")){
                saveit("fanta330",Integer.parseInt(binding.fanta330.getText().toString()));
                int nfanta330=Integer.parseInt(binding.fanta330.getText().toString());
                printn(nfanta330,"Fanta 330= ");

                fanta330=Float.parseFloat(binding.fanta330Satis.getText().toString());
                sharedPreferences.edit().putFloat("fanta330satis"+name,fanta330).apply();
                toplam+=fanta330*nfanta330;
                sharedPreferences.edit().putInt("fa33"+name,nfanta330).apply();
                yeniNyenimetin += nmetin.get(nmetin.size() - 1) + "\n";

            }
            if(!binding.cola1.getText().toString().equals("")){
                saveit("cola1",Integer.parseInt(binding.cola1.getText().toString()));
                int ncola1=Integer.parseInt(binding.cola1.getText().toString());
                printn(ncola1,"Coca-Cola 1L= ");

                cola1=Float.parseFloat(binding.cola1Satis.getText().toString());
                sharedPreferences.edit().putFloat("cola1satis"+name,cola1).apply();
                toplam+=cola1*ncola1;
                sharedPreferences.edit().putInt("co1"+name,ncola1).apply();
                yeniNyenimetin += nmetin.get(nmetin.size() - 1) + "\n";
            }
            if(!binding.portakal15.getText().toString().equals("")){
                saveit("portakal15",Integer.parseInt(binding.portakal15.getText().toString()));
                int nportakal15=Integer.parseInt(binding.portakal15.getText().toString());
                printn(nportakal15,"Portakal 1.5L= ");

                portakal15=Float.parseFloat(binding.portakal15Satis.getText().toString());
                sharedPreferences.edit().putFloat("portakal15satis"+name,portakal15).apply();
                toplam+=portakal15*nportakal15;
                sharedPreferences.edit().putInt("po15"+name,nportakal15).apply();
                yeniNyenimetin += nmetin.get(nmetin.size() - 1) + "\n";

            }
            if(!binding.cola25.getText().toString().equals("")){
                saveit("cola25",Integer.parseInt(binding.cola25.getText().toString()));
                int ncola25=Integer.parseInt(binding.cola25.getText().toString());
                printn(ncola25,"Coca-Cola 2.5L= ");

                cola25=Float.parseFloat(binding.cola25Satis.getText().toString());
                sharedPreferences.edit().putFloat("cola25satis"+name,cola25).apply();
                toplam+=cola25*ncola25;
                sharedPreferences.edit().putInt("co25"+name,ncola25).apply();
                yeniNyenimetin += nmetin.get(nmetin.size() - 1) + "\n";

            }
            if(!binding.fanta25.getText().toString().equals("")){
                saveit("fanta25",Integer.parseInt(binding.fanta25.getText().toString()));
                int nfanta25=Integer.parseInt(binding.fanta25.getText().toString());
                printn(nfanta25,"Fanta 2.5L= ");

                fanta25=Float.parseFloat(binding.fanta25Satis.getText().toString());
                sharedPreferences.edit().putFloat("fanta25satis"+name,fanta25).apply();
                toplam+=fanta25*nfanta25;
                sharedPreferences.edit().putInt("fa25"+name,nfanta25).apply();
                yeniNyenimetin += nmetin.get(nmetin.size() - 1) + "\n";

            }

        if (!binding.bulak5.getText().toString().equals("")) {
            saveit("bulak5", Integer.parseInt(binding.bulak5.getText().toString()));
            int nbulak5=Integer.parseInt(binding.bulak5.getText().toString());
            printn(nbulak5,"Bulak 5= ");

                bulak5=Float.parseFloat(binding.bulak5Satis.getText().toString());
            sharedPreferences.edit().putFloat("bulak5satis"+name,bulak5).apply();
            toplam+=bulak5*nbulak5;
            sharedPreferences.edit().putInt("bul5"+name,nbulak5).apply();
            yeniNyenimetin += nmetin.get(nmetin.size() - 1) + "\n";

        }



        if(!binding.ayder15.getText().toString().equals("")){
            saveit("ayder15",Integer.parseInt(binding.ayder15.getText().toString()));
            int nayder15=Integer.parseInt(binding.ayder15.getText().toString());
            printn(nayder15,"Ayder 1.5= ");

                ayder15=Float.parseFloat(binding.ayder15Satis.getText().toString());
            sharedPreferences.edit().putFloat("ayder15satis"+name,ayder15).apply();
            toplam+=ayder15*nayder15;
            sharedPreferences.edit().putInt("ay15"+name,nayder15).apply();
            yeniNyenimetin += nmetin.get(nmetin.size() - 1) + "\n";

        }

        if(!binding.ayder5.getText().toString().equals("")){
            saveit("ayder5",Integer.parseInt(binding.ayder5.getText().toString()));
            int nayder5=Integer.parseInt(binding.ayder5.getText().toString());
            printn(nayder5,"Ayder 5= ");

                ayder5=Float.parseFloat(binding.ayder5Satis.getText().toString());
            sharedPreferences.edit().putFloat("ayder5satis"+name,ayder5).apply();
            toplam+=ayder5*nayder5;
            sharedPreferences.edit().putInt("ay5"+name,nayder5).apply();
            yeniNyenimetin += nmetin.get(nmetin.size() - 1) + "\n";

        }
        if(!binding.ayder19.getText().toString().equals("")){
            saveit("ayder19",Integer.parseInt(binding.ayder19.getText().toString()));
            int nayder19=Integer.parseInt(binding.ayder19.getText().toString());
            printn(nayder19,"19= ");

                ayder19=Float.parseFloat(binding.ayder19Satis.getText().toString());
            sharedPreferences.edit().putFloat("ayder19satis"+name,ayder19).apply();
            toplam+=ayder19*nayder19;
            sharedPreferences.edit().putInt("ay19"+name,nayder19).apply();
            yeniNyenimetin += nmetin.get(nmetin.size() - 1) + "\n";

        }
        if(!binding.sodaSade.getText().toString().equals("")){
            saveit("sodasade",Integer.parseInt(binding.sodaSade.getText().toString()));
            int nsodasade=Integer.parseInt(binding.sodaSade.getText().toString());
            printn(nsodasade,"Sade Soda= ");

                sodasade=Float.parseFloat(binding.sodaSadeSatis.getText().toString());
            sharedPreferences.edit().putFloat("sodasadesatis"+name,sodasade).apply();
            toplam+=sodasade*nsodasade;
            sharedPreferences.edit().putInt("sade"+name,nsodasade).apply();
            yeniNyenimetin += nmetin.get(nmetin.size() - 1) + "\n";
        }
        if(!binding.soda200.getText().toString().equals("")){
            saveit("soda200",Integer.parseInt(binding.soda200.getText().toString()));
            int nsoda200=Integer.parseInt(binding.soda200.getText().toString());
            printn(nsoda200,"Limonlu Soda= ");

                soda200=Float.parseFloat(binding.soda200Satis.getText().toString());
            sharedPreferences.edit().putFloat("soda200satis"+name,soda200).apply();
            toplam+=soda200*nsoda200;
            sharedPreferences.edit().putInt("soda2"+name,nsoda200).apply();
            yeniNyenimetin += nmetin.get(nmetin.size() - 1) + "\n";

        }
        if(!binding.sodaElma.getText().toString().equals("")){
            saveit("sodaelma",Integer.parseInt(binding.sodaElma.getText().toString()));
            int nsodaelma=Integer.parseInt(binding.sodaElma.getText().toString());
            printn(nsodaelma,"Elmalı Soda= ");

            sodaelma=Float.parseFloat(binding.soda200Elma.getText().toString());
            sharedPreferences.edit().putFloat("soda200elma"+name,sodaelma).apply();
            toplam+=sodaelma*nsodaelma;
            sharedPreferences.edit().putInt("elma"+name,nsodaelma).apply();
            yeniNyenimetin += nmetin.get(nmetin.size() - 1) + "\n";

        }
        if(!binding.sodaKarpuz.getText().toString().equals("")){
            saveit("sodakarpuz",Integer.parseInt(binding.sodaKarpuz.getText().toString()));
            int nsodakarpuz=Integer.parseInt(binding.sodaKarpuz.getText().toString());
            printn(nsodakarpuz,"Karpuz-Cilek Soda= ");

            sodakarpuz=Float.parseFloat(binding.soda200Karpuz.getText().toString());
            sharedPreferences.edit().putFloat("soda200karpuz"+name,sodakarpuz).apply();
            toplam+=sodakarpuz*nsodakarpuz;
            sharedPreferences.edit().putInt("karpuz"+name,nsodakarpuz).apply();
            yeniNyenimetin += nmetin.get(nmetin.size() - 1) + "\n";

        }
        if(!binding.sodaVisne.getText().toString().equals("")){
            saveit("sodavisne",Integer.parseInt(binding.sodaVisne.getText().toString()));
            int nsodavisne=Integer.parseInt(binding.sodaVisne.getText().toString());
            printn(nsodavisne,"Visneli Soda= ");

            sodavisne=Float.parseFloat(binding.soda200Visne.getText().toString());
            sharedPreferences.edit().putFloat("soda200visne"+name,sodavisne).apply();
            toplam+=sodavisne*nsodavisne;
            sharedPreferences.edit().putInt("visne"+name,nsodavisne).apply();
            yeniNyenimetin += nmetin.get(nmetin.size() - 1) + "\n";

        }
        if(!binding.sodaLimon.getText().toString().equals("")){
            saveit("sodalimon",Integer.parseInt(binding.sodaLimon.getText().toString()));
            int nsodalimon=Integer.parseInt(binding.sodaLimon.getText().toString());
            printn(nsodalimon,"Limon C(200) Soda= ");

            sodalimon=Float.parseFloat(binding.soda200Limon.getText().toString());
            sharedPreferences.edit().putFloat("soda200limon"+name,sodalimon).apply();
            toplam+=sodalimon*nsodalimon;
            sharedPreferences.edit().putInt("limon"+name,nsodalimon).apply();
            yeniNyenimetin += nmetin.get(nmetin.size() - 1) + "\n";

        }
        if(!binding.sodaNar.getText().toString().equals("")){
            saveit("sodanar",Integer.parseInt(binding.sodaNar.getText().toString()));
            int nsodanar=Integer.parseInt(binding.sodaNar.getText().toString());
            printn(nsodanar,"Nar(200) Soda= ");

            sodanar=Float.parseFloat(binding.soda200Nar.getText().toString());
            sharedPreferences.edit().putFloat("soda200nar"+name,sodanar).apply();
            toplam+=sodanar*nsodanar;
            sharedPreferences.edit().putInt("nar"+name,nsodanar).apply();
            yeniNyenimetin += nmetin.get(nmetin.size() - 1) + "\n";

        }
        if(!binding.sodaGuava.getText().toString().equals("")){
            saveit("sodaguava",Integer.parseInt(binding.sodaGuava.getText().toString()));
            int nsodaguava=Integer.parseInt(binding.sodaGuava.getText().toString());
            printn(nsodaguava,"Guava Soda= ");

            sodaguava=Float.parseFloat(binding.soda200Guava.getText().toString());
            sharedPreferences.edit().putFloat("soda200guava"+name,sodaguava).apply();
            toplam+=sodaguava*nsodaguava;
            sharedPreferences.edit().putInt("guava"+name,nsodaguava).apply();
            yeniNyenimetin += nmetin.get(nmetin.size() - 1) + "\n";

        }
        if(!binding.sodaKara.getText().toString().equals("")){
            saveit("sodakara",Integer.parseInt(binding.sodaKara.getText().toString()));
            int nsodakara=Integer.parseInt(binding.sodaKara.getText().toString());
            printn(nsodakara,"Karamürver Soda= ");

            sodakara=Float.parseFloat(binding.soda200Kara.getText().toString());
            sharedPreferences.edit().putFloat("soda200kara"+name,sodakara).apply();
            toplam+=sodakara*nsodakara;
            sharedPreferences.edit().putInt("kara"+name,nsodakara).apply();
            yeniNyenimetin += nmetin.get(nmetin.size() - 1) + "\n";

        }
        if(!binding.sodaYesil.getText().toString().equals("")){
            saveit("sodayesil",Integer.parseInt(binding.sodaYesil.getText().toString()));
            int nsodayesil=Integer.parseInt(binding.sodaYesil.getText().toString());
            printn(nsodayesil,"Yesil Cay Soda= ");

            sodayesil=Float.parseFloat(binding.soda200Yesil.getText().toString());
            sharedPreferences.edit().putFloat("soda200yesil"+name,sodayesil).apply();
            toplam+=sodayesil*nsodayesil;
            sharedPreferences.edit().putInt("yesil"+name,nsodayesil).apply();
            yeniNyenimetin += nmetin.get(nmetin.size() - 1) + "\n";

        }
        if(!binding.soda250.getText().toString().equals("")){
            saveit("soda250",Integer.parseInt(binding.soda250.getText().toString()));
            int nsoda250=Integer.parseInt(binding.soda250.getText().toString());
            printn(nsoda250,"Mandalina(250) Soda= ");

            soda250=Float.parseFloat(binding.soda250Satis.getText().toString());

            sharedPreferences.edit().putFloat("soda250satis"+name,soda250).apply();
            toplam+=soda250*nsoda250;
            sharedPreferences.edit().putInt("soda25"+name,nsoda250).apply();
            yeniNyenimetin += nmetin.get(nmetin.size() - 1) + "\n";
        }
        if(!binding.sodaNarr.getText().toString().equals("")){
            saveit("sodanarr",Integer.parseInt(binding.sodaNarr.getText().toString()));
            int nsodanarr=Integer.parseInt(binding.sodaNarr.getText().toString());
            printn(nsodanarr,"Nar(250) Soda= ");

            sodanarr=Float.parseFloat(binding.soda250Nar.getText().toString());
            sharedPreferences.edit().putFloat("soda250nar"+name,sodanarr).apply();
            toplam+=sodanarr*nsodanarr;
            sharedPreferences.edit().putInt("narr"+name,nsodanarr).apply();
            yeniNyenimetin += nmetin.get(nmetin.size() - 1) + "\n";
        }
        if(!binding.sodaLimonc.getText().toString().equals("")){
            saveit("sodalimonc",Integer.parseInt(binding.sodaLimonc.getText().toString()));
            int nsodalimonc=Integer.parseInt(binding.sodaLimonc.getText().toString());
            printn(nsodalimonc,"Limon C(250) Soda= ");

            sodalimonc=Float.parseFloat(binding.soda250Limonc.getText().toString());
            sharedPreferences.edit().putFloat("soda250limonc"+name,sodalimonc).apply();
            toplam+=sodalimonc*nsodalimonc;
            sharedPreferences.edit().putInt("limonc"+name,nsodalimonc).apply();
            yeniNyenimetin += nmetin.get(nmetin.size() - 1) + "\n";
        }
        if(!binding.sodaLimonata.getText().toString().equals("")){
            saveit("sodalimonata",Integer.parseInt(binding.sodaLimonata.getText().toString()));
            int nsodalimonata=Integer.parseInt(binding.sodaLimonata.getText().toString());
            printn(nsodalimonata,"Limonata(250) Soda= ");

            sodalimonata=Float.parseFloat(binding.soda250Limonata.getText().toString());
            sharedPreferences.edit().putFloat("soda250limonata"+name,sodalimonata).apply();
            toplam+=sodalimonata*nsodalimonata;
            sharedPreferences.edit().putInt("limonata"+name,nsodalimonata).apply();
            yeniNyenimetin += nmetin.get(nmetin.size() - 1) + "\n";
        }


        if(!binding.sodaMandalina.getText().toString().equals("")){
            saveit("sodamandalina",Integer.parseInt(binding.sodaMandalina.getText().toString()));
            int nsodamandalina=Integer.parseInt(binding.sodaMandalina.getText().toString());
            printn(nsodamandalina,"Mandalina(200) Soda= ");

                sodamandalina=Float.parseFloat(binding.sodaMandalinaSatis.getText().toString());
            sharedPreferences.edit().putFloat("sodamandalinasatis"+name,sodamandalina).apply();
            toplam+=sodamandalina*nsodamandalina;
            sharedPreferences.edit().putInt("sodam"+name,nsodamandalina).apply();
            yeniNyenimetin += nmetin.get(nmetin.size() - 1) + "\n";
        }


        if(!binding.ayderBardak.getText().toString().equals("")){
            saveit("ayderbardak",Integer.parseInt(binding.ayderBardak.getText().toString()));
            int nayderbardak=Integer.parseInt(binding.ayderBardak.getText().toString());
            printn(nayderbardak,"Ayder Bardak= ");

            ayderbardak=Float.parseFloat(binding.ayderBardakSatis.getText().toString());
            sharedPreferences.edit().putFloat("ayderbardaksatis"+name,ayderbardak).apply();
            toplam+=ayderbardak*nayderbardak;
            sharedPreferences.edit().putInt("aybardak"+name,nayderbardak).apply();
            yeniNyenimetin += nmetin.get(nmetin.size() - 1) + "\n";

        }


        if (!binding.bulakBardak.getText().toString().equals("")) {
            saveit("bulakbardak", Integer.parseInt(binding.bulakBardak.getText().toString()));
            int nbulakbardak=Integer.parseInt(binding.bulakBardak.getText().toString());
            printn(nbulakbardak,"Bulak Bardak= ");

                bulakbardak=Float.parseFloat(binding.bulakBardakSatis.getText().toString());
            sharedPreferences.edit().putFloat("bulakbardaksatis"+name,bulakbardak).apply();
            toplam+=bulakbardak*nbulakbardak;
            sharedPreferences.edit().putInt("bulbardak"+name,nbulakbardak).apply();
            yeniNyenimetin += nmetin.get(nmetin.size() - 1) + "\n";

        }


        if(!binding.didi330.getText().toString().equals("")){
            saveit("didi330",Integer.parseInt(binding.didi330.getText().toString()));
            int ndidi330=Integer.parseInt(binding.didi330.getText().toString());
            printn(ndidi330,"Şeftali Didi 330= ");

                didi330=Float.parseFloat(binding.didi330Satis.getText().toString());
            sharedPreferences.edit().putFloat("didi330satis"+name,didi330).apply();
            toplam+=didi330*ndidi330;
            sharedPreferences.edit().putInt("didi3"+name,ndidi330).apply();
            yeniNyenimetin += nmetin.get(nmetin.size() - 1) + "\n";

        }
        if(!binding.didiBergamot.getText().toString().equals("")){
            saveit("didibergamot",Integer.parseInt(binding.didiBergamot.getText().toString()));
            int ndidibergamot=Integer.parseInt(binding.didiBergamot.getText().toString());
            printn(ndidibergamot,"Bergamot Didi 330= ");

            didibergamot=Float.parseFloat(binding.didi330Bergamot.getText().toString());
            sharedPreferences.edit().putFloat("didi330bergamot"+name,didibergamot).apply();
            toplam+=didibergamot*ndidibergamot;
            sharedPreferences.edit().putInt("dbergamot"+name,ndidibergamot).apply();
            yeniNyenimetin += nmetin.get(nmetin.size() - 1) + "\n";

        }
        if(!binding.didiLimon.getText().toString().equals("")){
            saveit("didilimon",Integer.parseInt(binding.didiLimon.getText().toString()));
            int ndidilimon=Integer.parseInt(binding.didiLimon.getText().toString());
            printn(ndidilimon,"Limon Didi 330= ");

            didilimon=Float.parseFloat(binding.didi330Limon.getText().toString());
            sharedPreferences.edit().putFloat("didi330limon"+name,didilimon).apply();
            toplam+=didilimon*ndidilimon;
            sharedPreferences.edit().putInt("dlimon"+name,ndidilimon).apply();
            yeniNyenimetin += nmetin.get(nmetin.size() - 1) + "\n";

        }

        if(!binding.didi500.getText().toString().equals("")){
            saveit("didi500",Integer.parseInt(binding.didi500.getText().toString()));
            int ndidi500=Integer.parseInt(binding.didi500.getText().toString());
            printn(ndidi500,"Şeftali Didi 500= ");

                didi500=Float.parseFloat(binding.didi500Satis.getText().toString());
            sharedPreferences.edit().putFloat("didi500satis"+name,didi500).apply();
            toplam+=didi500*ndidi500;
            sharedPreferences.edit().putInt("didi5"+name,ndidi500).apply();
            yeniNyenimetin += nmetin.get(nmetin.size() - 1) + "\n";

        }
        if(!binding.didiBergamot5.getText().toString().equals("")){
            saveit("didibergamot500",Integer.parseInt(binding.didiBergamot5.getText().toString()));
            int ndidibergamot5=Integer.parseInt(binding.didiBergamot5.getText().toString());
            printn(ndidibergamot5,"Bergamot Didi 500= ");

            didibergamott=Float.parseFloat(binding.didi500Bergamot.getText().toString());
            sharedPreferences.edit().putFloat("didi500bergamot"+name,didibergamott).apply();
            toplam+=didibergamott*ndidibergamot5;
            sharedPreferences.edit().putInt("bergamot5"+name,ndidibergamot5).apply();
            yeniNyenimetin += nmetin.get(nmetin.size() - 1) + "\n";

        }
        if(!binding.didiLimon5.getText().toString().equals("")){
            saveit("didilimon500",Integer.parseInt(binding.didiLimon5.getText().toString()));
            int ndidilimon5=Integer.parseInt(binding.didiLimon5.getText().toString());
            printn(ndidilimon5,"Limon Didi 500= ");

            didilimonn=Float.parseFloat(binding.didi500Limon.getText().toString());
            sharedPreferences.edit().putFloat("didi500limon"+name,didilimonn).apply();
            toplam+=didilimonn*ndidilimon5;
            sharedPreferences.edit().putInt("limon5"+name,ndidilimon5).apply();
            yeniNyenimetin += nmetin.get(nmetin.size() - 1) + "\n";

        }

        if(!binding.didi25.getText().toString().equals("")){
            saveit("didi25",Integer.parseInt(binding.didi25.getText().toString()));
            int ndidi25=Integer.parseInt(binding.didi25.getText().toString());
            printn(ndidi25,"Şeftali Didi 2.5= ");

                didi25=Float.parseFloat(binding.didi25Satis.getText().toString());
            sharedPreferences.edit().putFloat("didi25satis"+name,didi25).apply();
            toplam+=didi25*ndidi25;
            sharedPreferences.edit().putInt("didi2"+name,ndidi25).apply();
            yeniNyenimetin += nmetin.get(nmetin.size() - 1) + "\n";
        }
        if(!binding.didiBergamot2.getText().toString().equals("")){
            saveit("didibergamot25",Integer.parseInt(binding.didiBergamot2.getText().toString()));
            int ndidibergamot25=Integer.parseInt(binding.didiBergamot2.getText().toString());
            printn(ndidibergamot25,"Bergamot Didi 2.5= ");

            didibergamottt=Float.parseFloat(binding.didi25Bergamot.getText().toString());
            sharedPreferences.edit().putFloat("didi25bergamot"+name,didibergamottt).apply();
            toplam+=didibergamottt*ndidibergamot25;
            sharedPreferences.edit().putInt("bergamot2"+name,ndidibergamot25).apply();
            yeniNyenimetin += nmetin.get(nmetin.size() - 1) + "\n";
        }
        if(!binding.didiLimon2.getText().toString().equals("")){
            saveit("didilimon25",Integer.parseInt(binding.didiLimon2.getText().toString()));
            int ndidilimon25=Integer.parseInt(binding.didiLimon2.getText().toString());
            printn(ndidilimon25,"Limonlu Didi 2.5= ");

            didilimonnn=Float.parseFloat(binding.didi25Limon.getText().toString());
            sharedPreferences.edit().putFloat("didi25limon"+name,didilimonnn).apply();
            toplam+=didilimonnn*ndidilimon25;
            sharedPreferences.edit().putInt("limon2"+name,ndidilimon25).apply();
            yeniNyenimetin += nmetin.get(nmetin.size() - 1) + "\n";
        }

        if(!binding.dinamikMeyve.getText().toString().equals("")){
            saveit("dinamik",Integer.parseInt(binding.dinamikMeyve.getText().toString()));
            int ndinamik=Integer.parseInt(binding.dinamikMeyve.getText().toString());
            printn(ndinamik,"Dinamik(Şeftali)= ");

                dinamik=Float.parseFloat(binding.dinamikMeyveSatis.getText().toString());
            sharedPreferences.edit().putFloat("dinamikmeyvesatis"+name,dinamik).apply();
            toplam+=dinamik*ndinamik;
            sharedPreferences.edit().putInt("din"+name,ndinamik).apply();
            yeniNyenimetin += nmetin.get(nmetin.size() - 1) + "\n";
        }
        if(!binding.dinamikVisne.getText().toString().equals("")){
            saveit("dinamikvisne",Integer.parseInt(binding.dinamikVisne.getText().toString()));
            int ndinamikvisne=Integer.parseInt(binding.dinamikVisne.getText().toString());
            printn(ndinamikvisne,"Dinamik(Visne)= ");

            dinamikvisne=Float.parseFloat(binding.dinamikMeyveVisne.getText().toString());
            sharedPreferences.edit().putFloat("dinamikmeyvevisne"+name,dinamikvisne).apply();
            toplam+=dinamikvisne*ndinamikvisne;
            sharedPreferences.edit().putInt("dinvisne"+name,ndinamikvisne).apply();
            yeniNyenimetin += nmetin.get(nmetin.size() - 1) + "\n";
        }
        if(!binding.dinamikKarSK.getText().toString().equals("")){
            saveit("dinamikkarısık",Integer.parseInt(binding.dinamikKarSK.getText().toString()));
            int ndinamikkarısık=Integer.parseInt(binding.dinamikKarSK.getText().toString());
            printn(ndinamikkarısık,"Dinamik(Karısık)= ");

            dinamikkarısık=Float.parseFloat(binding.dinamikMeyveKarSK.getText().toString());
            sharedPreferences.edit().putFloat("dinamikmeyvekarsk"+name,dinamikkarısık).apply();
            toplam+=dinamikkarısık*ndinamikkarısık;
            sharedPreferences.edit().putInt("dinkarısık"+name,ndinamikkarısık).apply();
            yeniNyenimetin += nmetin.get(nmetin.size() - 1) + "\n";
        }

        if(!binding.dinamik330.getText().toString().equals("")) {
            saveit("dinamik330", Integer.parseInt(binding.dinamik330.getText().toString()));
            int ndinamik330 = Integer.parseInt(binding.dinamik330.getText().toString());
            printn(ndinamik330, "Teneke Meyve Suyu(Şeftali)= ");

                dinamik330=Float.parseFloat(binding.dinamik330Satis.getText().toString());
            sharedPreferences.edit().putFloat("dinamik330satis"+name,dinamik330).apply();
            toplam+=dinamik330*ndinamik330;
            sharedPreferences.edit().putInt("din3"+name,ndinamik330).apply();
            yeniNyenimetin += nmetin.get(nmetin.size() - 1) + "\n";
        }
        if(!binding.dinamikVisne3.getText().toString().equals("")) {
            saveit("dinamikvisne330", Integer.parseInt(binding.dinamikVisne3.getText().toString()));
            int ndinamikvisne330 = Integer.parseInt(binding.dinamikVisne3.getText().toString());
            printn(ndinamikvisne330, "Teneke Meyve Suyu(Visne)= ");

            dinamik330visne=Float.parseFloat(binding.dinamik330Visne.getText().toString());
            sharedPreferences.edit().putFloat("dinamik330visne"+name,dinamik330visne).apply();
            toplam+=dinamik330visne*ndinamikvisne330;
            sharedPreferences.edit().putInt("dinvisne3"+name,ndinamikvisne330).apply();
            yeniNyenimetin += nmetin.get(nmetin.size() - 1) + "\n";
        }
        if(!binding.dinamikKarSK3.getText().toString().equals("")) {
            saveit("dinamikkarısık330", Integer.parseInt(binding.dinamikKarSK3.getText().toString()));
            int ndinamikkarısık330 = Integer.parseInt(binding.dinamikKarSK3.getText().toString());
            printn(ndinamikkarısık330, "Teneke Meyve Suyu(Karısık)= ");

            dinamik330karısık=Float.parseFloat(binding.dinamik330KarSK.getText().toString());
            sharedPreferences.edit().putFloat("dinamik330karsk"+name,dinamik330karısık).apply();
            toplam+=dinamik330karısık*ndinamikkarısık330;
            sharedPreferences.edit().putInt("dinkarısık3"+name,ndinamikkarısık330).apply();
            yeniNyenimetin += nmetin.get(nmetin.size() - 1) + "\n";
        }
        for (int i=0;i<nmetin.size();i++){
            if(nmetin.get(i)!=null){
                neskimetin=nmetin.get(i)+"\n";
            }
            nyenimetin=neskimetin+nyenimetin;
        }

            sharedPreferences.edit().putFloat("nakit"+name,toplam).apply();
            sharedPreferences.edit().putString("toplam",nyenimetin).apply();
            yeniNyenimetin+=toplam+".TL";
            Toast.makeText(this, "SİPARİS OLUŞTURULDU", Toast.LENGTH_SHORT).show();
            sharedPreferences.edit().putString("siparis","b").apply();
            sharedPreferences.edit().putString(siparisKey,yeniNyenimetin).apply();
            Intent intent=new Intent(this, SiparisGoster.class);

            toplam=0.0f;
            startActivity(intent);}
        else{
            Toast.makeText(this, "SİPARİS İSMİ BOS BIRAKILAMAZ AMINIZI YEMEYİNİZ", Toast.LENGTH_SHORT).show();
        }



    }
    @Override
    public void onBackPressed() {
        Toast.makeText(SiparisOlustur.this, "KAYDET SİKERİM HA", Toast.LENGTH_SHORT).show();
    }


    public void saveit(String name,int a){
        int smevcutsoda250=sharedPreferences.getInt(name,0);
        int syenisoda250=a+smevcutsoda250;
        sharedPreferences.edit().putInt(name,syenisoda250).apply();

    }
    public void turn(View view){
        Intent intent=new Intent(this, MainActivity.class);
        startActivity(intent);
    }
}