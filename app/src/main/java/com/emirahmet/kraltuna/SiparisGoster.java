package com.emirahmet.kraltuna;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.RotateAnimation;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.emirahmet.kraltuna.databinding.ActivitySiparisGosterBinding;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class SiparisGoster extends AppCompatActivity {
private ActivitySiparisGosterBinding binding;
private SharedPreferences sharedPreferences;

    private List<String> rectangleList;
    private RectangleAdapter adapter;
    ArrayList<String> nmetin;
    String neskimetin;
    String nyenimetin;

    String key;
  int a;
  int b;
  int c;
  int d;
  int e;
  int f;
  int g;
  int h;
  int ı;

  int k;
  int l;
  int m;
  int n;
  int s;
  int x;
  int z;
  int y;
  int p;
  int v;
  int t;
  int ş;
  String password;

    ArrayList<String> veresiyeler;
    String veresiyemetin;
    private int selectedPosition;
    boolean isGreen;
    ArrayList<String> smetin;
    String seskimetin;
    String syenimetin;
    ArrayList<String> namelist;
    String siparisKey;
    boolean isNakitClicked;
    SharedPreferences sharedPreferencess;
@Override
protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivitySiparisGosterBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        nmetin=new ArrayList<>();
        namelist=new ArrayList<>();

        sharedPreferences = getSharedPreferences("com.emirahmet.kraltuna", MODE_PRIVATE);
        sharedPreferencess = getSharedPreferences("com.emirahmet.kraltunaa", MODE_PRIVATE);
        sharedPreferences.edit().putString("sifre","oluştur").apply();
        rectangleList = new ArrayList<>();
        isGreen=false;
        veresiyemetin="";
        adapter = new RectangleAdapter(rectangleList);

    nyenimetin="";

    veresiyeler=new ArrayList<>();
    ş=0;

    initializeDataAndView();

         binding.recyclerView.setLayoutManager(new GridLayoutManager(this, 1));
         binding.recyclerView.setPadding(10,10,10,10);
         binding.recyclerView.setAdapter(adapter);
         loadRectangleListFromSharedPreferences();
           if(sharedPreferences.getString("siparis","").equals("b")&&sharedPreferences.getString("ahmet","").equals("emir")){
               addRectangle();
           }


       adapter.notifyDataSetChanged();
        }
    private void initializeDataAndView() {

        int nayder05=sharedPreferences.getInt("ayder05",0);
        int nkardag05=sharedPreferences.getInt("kardag05",0);
        int nbulak05=sharedPreferences.getInt("bulak05",0);
        int nbulak15=sharedPreferences.getInt("bulak15",0);
        int nbulak5=sharedPreferences.getInt("bulak5",0);
        int nbulakbardak=sharedPreferences.getInt("bulakbardak",0);
        int nayder15=sharedPreferences.getInt("ayder15",0);
        int nayder5=sharedPreferences.getInt("ayder5",0);
        int nayder19=sharedPreferences.getInt("ayder19",0);
        int nsodasade=sharedPreferences.getInt("sodasade",0);
        int nsoda200=sharedPreferences.getInt("soda200",0);
        int nsodaelma=sharedPreferences.getInt("sodaelma",0);
        int nsodakarpuz=sharedPreferences.getInt("sodakarpuz",0);
        int nsodavisne=sharedPreferences.getInt("sodavisne",0);
        int nsodanar=sharedPreferences.getInt("sodanar",0);
        int nsodaguava=sharedPreferences.getInt("sodaguava",0);
        int nsodalimon=sharedPreferences.getInt("sodalimon",0);
        int nsodakara=sharedPreferences.getInt("sodakara",0);
        int nsodayesil=sharedPreferences.getInt("sodayesil",0);
        int nsoda250=sharedPreferences.getInt("soda250",0);
        int nsodanarr=sharedPreferences.getInt("sodanarr",0);
        int nsodalimonc=sharedPreferences.getInt("sodalimonc",0);
        int nsodalimonata=sharedPreferences.getInt("sodalimonata",0);
        int nsodamandalina=sharedPreferences.getInt("sodamandalina",0);
        int nayderbardak=sharedPreferences.getInt("ayderbardak",0);
        int nkardagbardak=sharedPreferences.getInt("kardagbardak",0);
        int ndidi330=sharedPreferences.getInt("didi330",0);
        int ndidibergamot330=sharedPreferences.getInt("didibergamot",0);
        int ndidilimon330=sharedPreferences.getInt("didilimon",0);
        int ndidi500=sharedPreferences.getInt("didi500",0);
        int ndidibergamot500=sharedPreferences.getInt("didibergamot500",0);
        int ndidilimon500=sharedPreferences.getInt("didilimon500",0);
        int ndidi25=sharedPreferences.getInt("didi25",0);
        int ndidibergamot25=sharedPreferences.getInt("didibergamot25",0);
        int ndidilimon25=sharedPreferences.getInt("didilimon25",0);
        int ndinamik=sharedPreferences.getInt("dinamik",0);
        int ndinamikvisne=sharedPreferences.getInt("dinamikvisne",0);
        int ndinamikkarısık=sharedPreferences.getInt("dinamikkarısık",0);
        int ndinamik330=sharedPreferences.getInt("dinamik330",0);
        int ndinamikvisne330=sharedPreferences.getInt("dinamikvisne330",0);
        int ndinamikkarısık330=sharedPreferences.getInt("dinamikkarısık330",0);
        int ncola330=sharedPreferences.getInt("cola330",0);
        int nfanta330=sharedPreferences.getInt("fanta330",0);
        int ncola1=sharedPreferences.getInt("cola1",0);
        int nportakal15=sharedPreferences.getInt("portakal15",0);
        int ncola25=sharedPreferences.getInt("cola25",0);
        int nfanta25=sharedPreferences.getInt("fanta25",0);
        printn(nayder05,"Ayder 0.5= ");
        printn(nkardag05,"Kardag 0.5= ");
        printn(nbulak05,"Bulak 0.5= ");
        printn(nbulak15,"Bulak 1.5=");
        printn(nbulak5,"Bulak 5= ");
        printn(nbulakbardak,"Bulak Bardak= ");
        printn(nayder15,"Ayder 1.5= ");
        printn(nayder5,"Ayder 5= ");
        printn(nayder19,"19= ");
        printn(nsodasade,"Sade Soda= ");
        printn(nsoda200,"Limonlu Soda= ");
        printn(nsodaelma,"Elmalı Soda= ");
        printn(nsodakarpuz,"Karpuz-cilek Soda= ");
        printn(nsodavisne,"Visneli Soda= ");
        printn(nsodalimon,"Limon C(200)Soda= ");
        printn(nsodakara,"Karamürver Soda= ");
        printn(nsodaguava,"Guava Soda= ");
        printn(nsodayesil,"Yesil Cay Soda= ");
        printn(nsodanar,"Nar(200) Soda= ");
        printn(nsoda250,"Mandalina(250) Soda= ");
        printn(nsodalimonc,"Limon C(250) Soda= ");
        printn(nsodalimonata,"Limonata(250) Soda= ");
        printn(nsodanarr,"Nar(250) Soda= ");
        printn(nsodamandalina,"Mandalina(200) Soda= ");
        printn(nayderbardak,"Ayder Bardak= ");
        printn(nkardagbardak,"Kardag Bardak= ");
        printn(ndidi330,"Şefatali Didi 330= ");
        printn(ndidibergamot330,"Bergamot Didi 330= ");
        printn(ndidilimon330,"Limon Didi 330= ");
        printn(ndidi500,"Şeftali Didi 500= ");
        printn(ndidibergamot500,"Bergamot Didi 500= ");
        printn(ndidilimon500,"Limon Didi 500= ");
        printn(ndidi25,"Şeftali Didi 2.5= ");
        printn(ndidibergamot25,"Bergamot Didi 2.5= ");
        printn(ndidilimon25,"Limon Didi 2.5= ");
        printn(ndinamik,"Dinamik(Şeftali)= ");
        printn(ndinamikvisne,"Dinamik(Visne)= ");
        printn(ndinamikkarısık,"Dinamik(Karısık)= ");
        printn(ndinamik330,"Teneke Meyve Suyu(Şeftali)= ");
        printn(ndinamikvisne330,"Teneke Meyve Suyu(Visne)= ");
        printn(ndinamikkarısık330,"Teneke Meyve Suyu(Karısık)= ");
        printn(ncola330,"Coca-Cola 330= ");
        printn(nfanta330,"Fanta 330= ");
        printn(ncola1,"Cola 1L= ");
        printn(nportakal15,"Portakal 1.5L= ");
        printn(ncola25,"Cola 2.5L= ");
        printn(nfanta25,"Fanta 2.5L= ");
        for (int i=0;i<nmetin.size();i++){
            if(nmetin.get(i)!=null){
                neskimetin=nmetin.get(i)+"\n";
            }

            nyenimetin=neskimetin+nyenimetin;
        }
        binding.text.setText(nyenimetin);
    }

    public void printn(int a,String b){
        if(a!=0){
            nmetin.add(b+ a);
        }
    }
        public void textviewclk(View view){

            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            String name = sharedPreferences.getString("name", "");
            int selectedPosition = binding.recyclerView.getChildLayoutPosition(view);
            String selectedText = rectangleList.get(binding.recyclerView.getChildLayoutPosition(view));
            String[] selectedItems = selectedText.split("\n");
            String siparisName = selectedItems[0];
            if (siparisName.equals("NOT !!")) {
                // Eğer tıklanan öğe bir not ise
                builder.setMessage("Not silmek istediğinize emin misiniz?")
                        .setPositiveButton("Sil", new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                sharedPreferences.edit().remove("nota"+siparisName).apply();
                                rectangleList.remove(selectedPosition);
                                adapter.notifyItemRemoved(selectedPosition);
                                saveRectangleListToSharedPreferences();
                                dialog.dismiss();
                                Toast.makeText(SiparisGoster.this, "Not silindi", Toast.LENGTH_SHORT).show();
                            }
                        }).setNegativeButton("İptal", new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                dialog.dismiss();
                            }
                        });
            }
             else {
                    builder.setMessage("SİPARİS DURUM")
                            .setPositiveButton("Nakit", new DialogInterface.OnClickListener() {
                                public void onClick(DialogInterface dialog, int id) {
                                    binding.text.setText("");
                                    int selectedPosition = binding.recyclerView.getChildLayoutPosition(view);

                                    String selectedText = rectangleList.get(binding.recyclerView.getChildLayoutPosition(view));
                                    String[] selectedItems = selectedText.split("\n");
                                    String siparisName = selectedItems[0];
                                    Calendar cal = Calendar.getInstance();
                                    Date currentDate = cal.getTime();
                                    SimpleDateFormat dateFormat = new SimpleDateFormat("dd.MM.yyyy");
                                    String formattedDate = dateFormat.format(currentDate);
                                    SimpleDateFormat timeFormat = new SimpleDateFormat("HH:mm:ss");
                                    String formattedTime = timeFormat.format(currentDate);
                                    nyenimetin="";
                                    neskimetin="";
                                    nmetin.clear();
                                    Float kar=sharedPreferences.getFloat("nakit"+siparisName,0);
                                    Float mevcutkasa=sharedPreferences.getFloat("yenikasa",0);
                                    Float yenikasa=kar+mevcutkasa;
                                    sharedPreferences.edit().putFloat("yenikasa",yenikasa).apply();;
                                  // Animasyon süresine eşit bir gecikme
                                    String ınput=siparisName+"\n"+sharedPreferences.getString("siparis_"+siparisName,"")+"     NAKİT  "+"   "+formattedDate+" "+formattedTime+"\n\n\n";
                                    sharedPreferencess.edit().putString("ninput"+siparisName,ınput).apply();
                                    String veresiye=sharedPreferencess.getString("ninput"+siparisName,"");
                                    sharedPreferencess.edit().putString("nveresiye"+siparisName,veresiye).apply();
                                    String chip=sharedPreferencess.getString("nveresiye"+siparisName,"");
                                    String ekle= sharedPreferencess.getString("nekle","");
                                    String ne=chip+ekle;
                                    sharedPreferencess.edit().putString("nekle",ne).apply();
                                    check("ay05",siparisName,"ayder05");
                                    check("kar05",siparisName,"kardag05");
                                    check("bul05",siparisName,"bulak05");
                                    check("bul15",siparisName,"bulak15");
                                    check("bul5",siparisName,"bulak5");
                                    check("bulbardak",siparisName,"bulakbardak");
                                    check("ay15",siparisName,"ayder15");
                                    check("ay5",siparisName,"ayder5");
                                    check("ay19",siparisName,"ayder19");
                                    check("sade",siparisName,"sodasade");
                                    check("soda2",siparisName,"soda200");
                                    check("elma",siparisName,"sodaelma");
                                    check("karpuz",siparisName,"sodakarpuz");
                                    check("visne",siparisName,"sodavisne");
                                    check("guava",siparisName,"sodaguava");
                                    check("nar",siparisName,"sodanar");
                                    check("limon",siparisName,"sodalimon");
                                    check("yesil",siparisName,"sodayesil");
                                    check("kara",siparisName,"sodakara");
                                    check("soda25",siparisName,"soda250");
                                    check("narr",siparisName,"sodanarr");
                                    check("limonc",siparisName,"sodalimonc");
                                    check("limonata",siparisName,"sodalimonata");
                                    check("sodam",siparisName,"sodamandalina");
                                    check("aybardak",siparisName,"ayderbardak");
                                    check("karbardak",siparisName,"kardagbardak");
                                    check("didi3",siparisName,"didi330");
                                    check("dbergamot",siparisName,"didibergamot");
                                    check("dlimon",siparisName,"didilimon");
                                    check("didi5",siparisName,"didi500");
                                    check("bergamot5",siparisName,"didibergamot500");
                                    check("limon5",siparisName,"didilimon500");
                                    check("didi2",siparisName,"didi25");
                                    check("bergamot2",siparisName,"didibergamot25");
                                    check("limon2",siparisName,"didilimon25");
                                    check("din",siparisName,"dinamik");
                                    check("dinvisne",siparisName,"dinamikvisne");
                                    check("dinkarısık",siparisName,"dinamikkarısık");
                                    check("din3",siparisName,"dinamik330");
                                    check("dinvisne3",siparisName,"dinamikvisne330");
                                    check("dinkarısık3",siparisName,"dinamikkarısık330");
                                    check("co33",siparisName,"cola330");
                                    check("fa33",siparisName,"fanta330");
                                    check("co1",siparisName,"cola1");
                                    check("po15",siparisName,"portakal15");
                                    check("co25",siparisName,"cola25");
                                    check("fa25",siparisName,"fanta25");
                                    initializeDataAndView();
                                    checkk("ay05",siparisName,"ayder05satis");
                                    checkk("kar05",siparisName,"kardag05satis");
                                    checkk("bul05",siparisName,"bulak05satis");
                                    checkk("bul15",siparisName,"bulak15satis");
                                    checkk("bul5",siparisName,"bulak5satis");
                                    checkk("bulbardak",siparisName,"bulakbardaksatis");
                                    checkk("ay15",siparisName,"ayder15satis");
                                    checkk("ay5",siparisName,"ayder5satis");
                                    checkk("ay19",siparisName,"ayder19satis");
                                    checkk("sade",siparisName,"sodasadesatis");
                                    checkk("soda2",siparisName,"soda200satis");
                                    checkk("elma",siparisName,"soda200elma");
                                    checkk("karpuz",siparisName,"soda200karpuz");
                                    checkk("visne",siparisName,"soda200visne");
                                    checkk("guava",siparisName,"soda200guava");
                                    checkk("nar",siparisName,"soda200nar");
                                    checkk("limon",siparisName,"soda200limon");
                                    checkk("yesil",siparisName,"soda200yesil");
                                    checkk("kara",siparisName,"soda200kara");
                                    checkk("soda25",siparisName,"soda250satis");
                                    checkk("narr",siparisName,"soda250nar");
                                    checkk("limonc",siparisName,"soda250limonc");
                                    checkk("limonata",siparisName,"soda250limonata");
                                    checkk("sodam",siparisName,"sodamandalinasatis");
                                    checkk("aybardak",siparisName,"ayderbardaksatis");
                                    checkk("karbardak",siparisName,"kardagbardaksatis");
                                    checkk("didi3",siparisName,"didi330satis");
                                    checkk("dbergamot",siparisName,"didi330bergamot");
                                    checkk("dlimon",siparisName,"didi330limon");
                                    checkk("didi5",siparisName,"didi500satis");
                                    checkk("bergamot5",siparisName,"didi500bergamot");
                                    checkk("limon5",siparisName,"didi500limon");
                                    checkk("didi2",siparisName,"didi25satis");
                                    checkk("bergamot2",siparisName,"didi25bergamot");
                                    checkk("limon2",siparisName,"didi25limon");
                                    checkk("din",siparisName,"dinamikmeyvesatis");
                                    checkk("dinvisne",siparisName,"dinamikmeyvevisne");
                                    checkk("dinkarısık",siparisName,"dinamikmeyvekarsk");
                                    checkk("din3",siparisName,"dinamik330satis");
                                    checkk("dinvisne3",siparisName,"dinamik330visne");
                                    checkk("dinkarısık3",siparisName,"dinamik330karsk");
                                    checkk("co33",siparisName,"cola330satis");
                                    checkk("fa33",siparisName,"fanta330satis");
                                    checkk("co1",siparisName,"cola1satis");
                                    checkk("po15",siparisName,"portakal15satis");
                                    checkk("co25",siparisName,"cola25satis");
                                    checkk("fa25",siparisName,"fanta25satis");
                                    sharedPreferences.edit().remove(siparisName).apply();
                                    rectangleList.remove(selectedPosition);
                                    adapter.notifyItemRemoved(selectedPosition);
                                    saveRectangleListToSharedPreferences();
                                    dialog.dismiss();
                                    Toast.makeText(SiparisGoster.this, "NAKİT EKLENDİ", Toast.LENGTH_SHORT).show();
                                }
                            }).setNegativeButton("Veresiye", new DialogInterface.OnClickListener() {
                                @Override
                                public void onClick(DialogInterface dialog, int which) {
                                    int selectedPosition = binding.recyclerView.getChildLayoutPosition(view);
                                    String selectedText = rectangleList.get(binding.recyclerView.getChildLayoutPosition(view));
                                    String[] selectedItems = selectedText.split("\n");
                                    String siparisName = selectedItems[0];
                                    nyenimetin="";
                                    neskimetin="";
                                    nmetin.clear();
                                    Calendar cal = Calendar.getInstance();
                                    Date currentDate = cal.getTime();
                                    SimpleDateFormat dateFormat = new SimpleDateFormat("dd.MM.yyyy");
                                    String formattedDate = dateFormat.format(currentDate);
                                    SimpleDateFormat timeFormat = new SimpleDateFormat("HH:mm:ss");
                                    String formattedTime = timeFormat.format(currentDate);
                                    Float kar=sharedPreferences.getFloat("nakit"+siparisName,0);
                                    String ınput="VERESİYE  "+siparisName+"= "+kar+".TL\n";
                                    sharedPreferences.edit().putString("input"+siparisName,ınput).apply();
                                    String veresiye=sharedPreferences.getString("input"+siparisName,"");
                                    sharedPreferences.edit().putString("veresiye"+siparisName,veresiye).apply();
                                    String chip=sharedPreferences.getString("veresiye"+siparisName,"");
                                    String ekle= sharedPreferences.getString("ekle","");
                                    String ne=ekle+chip;
                                    sharedPreferences.edit().putString("ekle",ne).apply();
                                    String ınputt=siparisName+"\n"+sharedPreferences.getString("siparis_"+siparisName,"")+"    VERESİYE   "+"   "+formattedDate+" "+formattedTime+"\n\n\n";
                                    sharedPreferencess.edit().putString("ninput"+siparisName,ınputt).apply();
                                    String veresiyee=sharedPreferencess.getString("ninput"+siparisName,"");
                                    sharedPreferencess.edit().putString("nveresiye"+siparisName,veresiyee).apply();
                                    String chipp=sharedPreferencess.getString("nveresiye"+siparisName,"");
                                    String eklee= sharedPreferencess.getString("nekle","");
                                    String nee=chipp+eklee;
                                    sharedPreferencess.edit().putString("nekle",nee).apply();
                                    check("ay05",siparisName,"ayder05");
                                    check("kar05",siparisName,"kardag05");
                                    check("bul05",siparisName,"bulak05");
                                    check("bul15",siparisName,"bulak15");
                                    check("bul5",siparisName,"bulak5");
                                    check("bulbardak",siparisName,"bulakbardak");
                                    check("ay15",siparisName,"ayder15");
                                    check("ay5",siparisName,"ayder5");
                                    check("ay19",siparisName,"ayder19");
                                    check("sade",siparisName,"sodasade");
                                    check("soda2",siparisName,"soda200");
                                    check("elma",siparisName,"sodaelma");
                                    check("karpuz",siparisName,"sodakarpuz");
                                    check("visne",siparisName,"sodavisne");
                                    check("guava",siparisName,"sodaguava");
                                    check("nar",siparisName,"sodanar");
                                    check("limon",siparisName,"sodalimon");
                                    check("yesil",siparisName,"sodayesil");
                                    check("kara",siparisName,"sodakara");
                                    check("soda25",siparisName,"soda250");
                                    check("narr",siparisName,"sodanarr");
                                    check("limonc",siparisName,"sodalimonc");
                                    check("limonata",siparisName,"sodalimonata");
                                    check("sodam",siparisName,"sodamandalina");
                                    check("aybardak",siparisName,"ayderbardak");
                                    check("karbardak",siparisName,"kardagbardak");
                                    check("didi3",siparisName,"didi330");
                                    check("dbergamot",siparisName,"didibergamot");
                                    check("dlimon",siparisName,"didilimon");
                                    check("didi5",siparisName,"didi500");
                                    check("bergamot5",siparisName,"didibergamot500");
                                    check("limon5",siparisName,"didilimon500");
                                    check("didi2",siparisName,"didi25");
                                    check("bergamot2",siparisName,"didibergamot25");
                                    check("limon2",siparisName,"didilimon25");
                                    check("din",siparisName,"dinamik");
                                    check("dinvisne",siparisName,"dinamikvisne");
                                    check("dinkarısık",siparisName,"dinamikkarısık");
                                    check("din3",siparisName,"dinamik330");
                                    check("dinvisne3",siparisName,"dinamikvisne330");
                                    check("dinkarısık3",siparisName,"dinamikkarısık330");
                                    check("co33",siparisName,"cola330");
                                    check("fa33",siparisName,"fanta330");
                                    check("co1",siparisName,"cola1");
                                    check("po15",siparisName,"portakal15");
                                    check("co25",siparisName,"cola25");
                                    check("fa25",siparisName,"fanta25");
                                    initializeDataAndView();
                                    checkk("ay05",siparisName,"ayder05satis");
                                    checkk("kar05",siparisName,"kardag05satis");
                                    checkk("bul05",siparisName,"bulak05satis");
                                    checkk("bul15",siparisName,"bulak15satis");
                                    checkk("bul5",siparisName,"bulak5satis");
                                    checkk("bulbardak",siparisName,"bulakbardaksatis");
                                    checkk("ay15",siparisName,"ayder15satis");
                                    checkk("ay5",siparisName,"ayder5satis");
                                    checkk("ay19",siparisName,"ayder19satis");
                                    checkk("sade",siparisName,"sodasadesatis");
                                    checkk("soda2",siparisName,"soda200satis");
                                    checkk("elma",siparisName,"soda200elma");
                                    checkk("karpuz",siparisName,"soda200karpuz");
                                    checkk("visne",siparisName,"soda200visne");
                                    checkk("guava",siparisName,"soda200guava");
                                    checkk("nar",siparisName,"soda200nar");
                                    checkk("limon",siparisName,"soda200limon");
                                    checkk("yesil",siparisName,"soda200yesil");
                                    checkk("kara",siparisName,"soda200kara");
                                    checkk("soda25",siparisName,"soda250satis");
                                    checkk("narr",siparisName,"soda250nar");
                                    checkk("limonc",siparisName,"soda250limonc");
                                    checkk("limonata",siparisName,"soda250limonata");
                                    checkk("sodam",siparisName,"sodamandalinasatis");
                                    checkk("aybardak",siparisName,"ayderbardaksatis");
                                    checkk("karbardak",siparisName,"kardagbardaksatis");
                                    checkk("didi3",siparisName,"didi330satis");
                                    checkk("dbergamot",siparisName,"didi330bergamot");
                                    checkk("dlimon",siparisName,"didi330limon");
                                    checkk("didi5",siparisName,"didi500satis");
                                    checkk("bergamot5",siparisName,"didi500bergamot");
                                    checkk("limon5",siparisName,"didi500limon");
                                    checkk("didi2",siparisName,"didi25satis");
                                    checkk("bergamot2",siparisName,"didi25bergamot");
                                    checkk("limon2",siparisName,"didi25limon");
                                    checkk("din",siparisName,"dinamikmeyvesatis");
                                    checkk("dinvisne",siparisName,"dinamikmeyvevisne");
                                    checkk("dinkarısık",siparisName,"dinamikmeyvekarsk");
                                    checkk("din3",siparisName,"dinamik330satis");
                                    checkk("dinvisne3",siparisName,"dinamik330visne");
                                    checkk("dinkarısık3",siparisName,"dinamik330karsk");
                                    checkk("co33",siparisName,"cola330satis");
                                    checkk("fa33",siparisName,"fanta330satis");
                                    checkk("co1",siparisName,"cola1satis");
                                    checkk("po15",siparisName,"portakal15satis");
                                    checkk("co25",siparisName,"cola25satis");
                                    checkk("fa25",siparisName,"fanta25satis");
                                    sharedPreferences.edit().remove(siparisName).apply();
                                    rectangleList.remove(selectedPosition);
                                    adapter.notifyItemRemoved(selectedPosition);
                                    saveRectangleListToSharedPreferences();
                                    dialog.dismiss();
                                    Toast.makeText(SiparisGoster.this, "VERESİYE EKLENDİ", Toast.LENGTH_SHORT).show();
                                }
                            }) .setNeutralButton("Siparis Düzenle", new DialogInterface.OnClickListener() {
                                @Override
                                public void onClick(DialogInterface dialog, int which) {
                                    int selectedPosition = binding.recyclerView.getChildLayoutPosition(view);
                                    String selectedText = rectangleList.get(binding.recyclerView.getChildLayoutPosition(view));
                                    String[] selectedItems = selectedText.split("\n");
                                    String siparisName = selectedItems[0];
                                    sharedPreferences.edit().putString("sifre","düzenle").apply();
                                    sharedPreferences.edit().putString("düzenlename",siparisName).apply();
                                    sharedPreferences.edit().putString("düzenle_"+siparisName,siparisName).apply();

                                    Intent intent=new Intent(SiparisGoster.this, SiparisOlustur.class);
                                    startActivity(intent);
                                    rectangleList.remove(selectedPosition);
                                    adapter.notifyItemRemoved(selectedPosition);
                                    saveRectangleListToSharedPreferences();

                                    dialog.dismiss();
                                }
                            });
                }
               AlertDialog dialog = builder.create();
               dialog.show();
           }
    public void checkk(String a, String b,String si){
        sharedPreferences.edit().remove(a+b).apply();
        sharedPreferences.edit().remove(si+b).apply();

    }

    @Override
    public void onBackPressed() {
        Toast.makeText(SiparisGoster.this, "AMAN DAYICIM BUTONLARI KULLANALIM ", Toast.LENGTH_SHORT).show();
    }



    public void turn(View view){
        Intent intent=new Intent(this, MainActivity.class);
        startActivity(intent);
    }
    public void masraf(View view){
        Intent intent=new Intent(this, Masraf.class);
        startActivity(intent);
    }
    public void not(View view){
        Intent intent=new Intent(this, Not.class);
        startActivity(intent);
    }


 public void check(String a,String b,String c){
        if(sharedPreferences.getInt(a+b,0)!=0){
          int  gel=sharedPreferences.getInt(c,0)- sharedPreferences.getInt(a+b,0);
            sharedPreferences.edit().putInt(c,gel).apply();
        }
 }

    private void addRectangle() {
            String name = sharedPreferences.getString("name", "");
                if(sharedPreferences.getString("notmu","").equals("degil")){
                    rectangleList.add(name+"\n"+sharedPreferences.getString("siparis_"+name,""));

                }else if(sharedPreferences.getString("notmu","").equals("not")){
                    rectangleList.add(sharedPreferences.getString("not"+sharedPreferences.getString("notisim",""),""));
                }



            adapter.notifyItemInserted(rectangleList.size() - 1);
            binding.recyclerView.scrollToPosition(rectangleList.size() - 1);
            saveRectangleListToSharedPreferences();


    }
    private void saveRectangleListToSharedPreferences() {
        SharedPreferences.Editor editor = sharedPreferences.edit();
        Set<String> rectangleSet = new HashSet<>(rectangleList);
        editor.putStringSet("rectangle_list", rectangleSet);
        editor.apply();
    }
   private void loadRectangleListFromSharedPreferences() {
        Set<String> rectangleSet = sharedPreferences.getStringSet("rectangle_list", new HashSet<>());
        rectangleList.addAll(rectangleSet);
    }


    public void onTemizleButtonClick(View view) {
        Intent intent=new Intent(this, SiparisOlustur.class);
        startActivity(intent);
    }
    public void turna(View view){
    Intent intent=new Intent(this, Show.class);
    startActivity(intent);
    }

   private class RectangleAdapter extends RecyclerView.Adapter<RectangleAdapter.RectangleViewHolder> {

        private List<String> rectangleList;
        private boolean isNakitClicked = false;


        public RectangleAdapter(List<String> rectangleList) {
            this.rectangleList = rectangleList;
        }

        @Override
        public RectangleViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.recycler_row, parent, false);
            return new RectangleViewHolder(view);
        }

        @Override
        public void onBindViewHolder(RectangleViewHolder holder, int position) {
            String name = rectangleList.get(position);
            holder.rectangleTextView.setText(name);

        }

        @Override
        public int getItemCount() {
            return rectangleList.size();
        }

        public class RectangleViewHolder extends RecyclerView.ViewHolder {

            public TextView rectangleTextView;

            public RectangleViewHolder(View itemView) {
                super(itemView);
                rectangleTextView = itemView.findViewById(R.id.rectangle_textview);

            }
        }
    }
}