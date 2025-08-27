package com.example.townmanagment;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.graphics.Insets;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.drawerlayout.widget.DrawerLayout;

import com.google.android.material.navigation.NavigationView;

public class MainActivity extends AppCompatActivity {
     ImageView drawer;
     DrawerLayout drawerLayout;
     NavigationView navigation_view;
     CardView cv_totalTown,cv_totalPlots,cr_dealer,cr_buyer,cr_manageStaff;
     TextView tv_addTown,tv_dealerCount;
     TownDataBase townDataBase;
     dealerDataBase dealerDataBase;
     @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        cv_totalPlots=findViewById(R.id.cv_totalPlots);
        cv_totalTown=findViewById(R.id.cv_totalTown);
        cr_dealer=findViewById(R.id.cr_dealer);
         cr_buyer=findViewById(R.id.cr_buyer);
        drawer=findViewById(R.id.drawer);
        tv_addTown=findViewById(R.id.tv_addTown);
         tv_dealerCount=findViewById(R.id.tv_dealerCount);
         cr_manageStaff=findViewById(R.id.cr_manageStaff);

        cr_buyer.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(MainActivity.this, buyerItems.class);
                startActivity(intent);
            }
        });

         cr_manageStaff.setOnClickListener(new View.OnClickListener() {
             @Override
             public void onClick(View view) {
                 Intent intent=new Intent(MainActivity.this, staff.class);
                 startActivity(intent);
             }
         });
        townDataBase=new TownDataBase(this);
        upDateTownCount();
        dealerDataBase=new dealerDataBase(this);
        upDateDealer();



        cv_totalPlots.setOnClickListener(new View.OnClickListener() {
    @Override
    public void onClick(View view) {
        Intent intent=new Intent(MainActivity.this, SelllerItems.class);
        startActivity(intent);
    }
});


        cr_dealer.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(MainActivity.this, dealer.class);
                startActivity(intent);

            }
        });

        cv_totalTown.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(MainActivity.this, Towns.class);
                startActivity(intent);
            }
        });



        drawerLayout=findViewById(R.id.drawer_layout);
        navigation_view=findViewById(R.id.navigation_view);
         drawer.setOnClickListener(new View.OnClickListener() {
             @Override
             public void onClick(View view) {
                 drawerLayout.openDrawer(GravityCompat.START);
             }
         });
    }

    private void upDateTownCount() {
         int count=townDataBase.getTownCount();
         tv_addTown.setText(""+count);
    }
    private void upDateDealer(){
         int count=dealerDataBase.UpDateDealers();
        tv_dealerCount.setText(""+count);
    }

    @Override
    protected void onResume() {
        super.onResume();
        upDateTownCount();
        upDateDealer();
    }
}