package com.example.bmibodymarkindex;



import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        EditText weight,hft,hic;
        Button calculate;
        TextView result;
        LinearLayout llmain;
        weight=findViewById(R.id.edtweight);
        hft=findViewById(R.id.hft);
        hic=findViewById(R.id.hic);
        calculate=findViewById(R.id.calculateres);
        result=findViewById(R.id.result);
        llmain=findViewById(R.id.llmain);
        calculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
             int wt=   Integer.parseInt(weight.getText().toString());
             int ft=Integer.parseInt(hft.getText().toString());
             int in=Integer.parseInt(hic.getText().toString());
             int totalIn=ft*12+in;
             double totalCm=totalIn*2.53;
             double totalMtr=totalCm/100;
             double bmi=wt/(totalMtr*totalMtr);
             if(bmi>25)
             {
                 result.setText("You are Over Weight !");
                 llmain.setBackgroundColor(getResources().getColor(R.color.red));

             } else if (bmi<18) {
                 result.setText("You are Under Weight !");
                 llmain.setBackgroundColor(getResources().getColor(R.color.yellow));
             }
             else {
                 result.setText("You are Healthy !");
                 llmain.setBackgroundColor(getResources().getColor(R.color.green));
             }
            }
        });
    }
}