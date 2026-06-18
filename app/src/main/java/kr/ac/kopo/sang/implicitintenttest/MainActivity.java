package kr.ac.kopo.sang.implicitintenttest;

import android.app.SearchManager;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.util.Log;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        int[] btnIds = {R.id.btnDial, R.id.btnWeb, R.id.btnMap, R.id.btnSearch, R.id.btnSms, R.id.btnPhoto, R.id.btnFinish};
        Button[] btns = new Button[btnIds.length];

        int i = 0;
        for (int btnId : btnIds) {
            btns[i] = findViewById(btnId);
            btns[i].setOnClickListener(btnListener);
            i++;
        }
        Log.i("로그확인","onCreat() 호출");
    }
    @Override
    protected void onStart(){
        super.onStart();
        Log.i("로그확인","onStart() 호출");
    }

    @Override
    protected void onResume(){
        super.onResume();
        Log.i("로그확인","onSResume() 호출");
    }
    @Override
    protected void onPause(){
        super.onPause();
        Log.i("로그확인","onPause() 호출");
    }
    @Override
    protected void onStop(){
        super.onStop();
        Log.i("로그확인","onStop() 호출");
    }
    @Override
    protected void onDestroy(){
        super.onDestroy();
        Log.i("로그확인","onDestroy() 호출");
    }
    @Override
    protected void onRestart(){
        super.onRestart();
        Log.i("로그확인","onReStart() 호출");
    }
    View.OnClickListener btnListener = new View.OnClickListener() {
        @Override
        public void onClick(View v) {
            Intent intent = null;
            Uri uri = null;
            int selected = v.getId();
            if(selected == R.id.btnDial){
                uri = Uri.parse("tel: 01082864493");
                intent = new Intent(Intent.ACTION_DIAL, uri);
            }
            else if (selected == R.id.btnWeb) {
                uri = Uri.parse("http://www.naver.com");
                intent = new Intent(Intent.ACTION_VIEW, uri);
            }
            else if (selected == R.id.btnMap) {
                uri = Uri.parse("http://maps.google.co.kr/maps?q=37.5259136,126.992384");
                intent = new Intent(Intent.ACTION_VIEW, uri);
            }
            else if (selected == R.id.btnSearch) {
                intent = new Intent(Intent.ACTION_WEB_SEARCH);
                intent.putExtra("query","푸들");
            }
            else if (selected == R.id.btnSms) {
                intent = new Intent(Intent.ACTION_SENDTO);
                intent.putExtra("sms_body","쫑이젤귀");
                uri = Uri.parse("smsto:01082864493");
                intent.setData(uri);
            }
            else if(selected == R.id.btnPhoto){
                intent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
            }
            if(selected == R.id.btnFinish){
                finish();
            } else{

            }
            startActivity(intent);
        }
    };
}