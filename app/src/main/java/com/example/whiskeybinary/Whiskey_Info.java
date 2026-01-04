package com.example.whiskeybinary;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class Whiskey_Info extends AppCompatActivity {
    private FirebaseAuth mAuth;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.whiskey_info);

        Intent intent = getIntent();
        String whiskeyName = intent.getStringExtra("whiskeyName");

        DatabaseReference databaseReference = FirebaseDatabase.getInstance().getReference("whiskeys").child(whiskeyName);
        databaseReference.addListenerForSingleValueEvent(new ValueEventListener() {
                @Override
                public void onDataChange(@NonNull DataSnapshot dataSnapshot) {
                    if (dataSnapshot.exists()) {
                        // dataSnapshot을 사용하여 Whiskey 객체를 만들어서 데이터 표시
                        Whiskey whiskey = dataSnapshot.getValue(Whiskey.class);
                        Log.d("Whiskey_Info", "Whiskey Name: " + whiskey.getName());
                        Log.d("Whiskey_Info", "Whiskey Rating: " + whiskey.getRating());
                        Log.d("Whiskey_Info", "Whiskey Description: " + whiskey.getDescription());
                        displayWhiskeyInfo(whiskey);
                    }
                }

                @Override
                public void onCancelled(@NonNull DatabaseError databaseError) {
                    // 처리 중 오류가 발생한 경우
                    Toast.makeText(Whiskey_Info.this, "데이터를 가져오는 중 오류가 발생했습니다.", Toast.LENGTH_SHORT).show();
                }
            });
        findViewById(R.id.btnAddToMyCollection).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                addToMyCollection(whiskeyName);
            }
        });
    }


    private void displayWhiskeyInfo(Whiskey whiskey) {
        if (whiskey != null) {
            // 데이터를 뷰에 표시
            TextView textWhiskeyName = findViewById(R.id.textWhiskeyName_info);
            TextView textWhiskeyRating = findViewById(R.id.textWhiskeyRating_info);
            TextView whiskeyInfoText = findViewById(R.id.whiskeyInfoText);
            ImageView imageWhiskey_info = findViewById(R.id.imageWhiskey_info);
            textWhiskeyName.setText(whiskey.getName());
            textWhiskeyRating.setText("평점: " + whiskey.getRating());
            whiskeyInfoText.setText(whiskey.getDescription());
            imageWhiskey_info.setImageResource(whiskey.getImageResource());
        }
    }

    private void addToMyCollection(String whiskeyId) {
        mAuth = FirebaseAuth.getInstance(); // mAuth를 초기화
        FirebaseUser user = mAuth.getCurrentUser();
        if (user != null) {
            String uid = user.getUid();
            // 마이 컬렉션에 데이터 추가
            DatabaseReference myCollectionRef = FirebaseDatabase.getInstance().getReference("users").child(uid).child("whiskeys");
            myCollectionRef.child(whiskeyId).setValue(true);
            Toast.makeText(this, "마이 컬렉션에 추가되었습니다.", Toast.LENGTH_SHORT).show();
        } else {
            // 사용자가 로그인되어 있지 않은 경우
            Toast.makeText(this, "로그인이 필요합니다.", Toast.LENGTH_SHORT).show();
        }
    }
}

