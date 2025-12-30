package tsipora.rakhovskaya.basicmathapplication;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;

public class OpeningActivity extends AppCompatActivity {
    Context context;
    Button bStart;
    ImageView ivKidMath;
    Intent go;
    CountDownTimer cdt;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_opening);
        initComp();
        ivKidMath.animate().rotation(720f).setDuration(5000).start();
        bStart.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                cdt.cancel();
                startActivity(go);
            }
        });
        cdt=new CountDownTimer(7000,1000) {

            @Override
            public void onTick(long l) {

            }

            @Override
            public void onFinish() {
                startActivity(go);
            }
        }.start();
    }

    private void initComp() {
        context=this;
        bStart=findViewById(R.id.bStart);
        ivKidMath=findViewById(R.id.ivKidMath);
        go=new Intent(context,InputDetails.class);

    }
}