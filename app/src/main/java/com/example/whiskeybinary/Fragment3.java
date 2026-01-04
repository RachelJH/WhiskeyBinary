package com.example.whiskeybinary;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;
import java.util.List;

public class Fragment3 extends Fragment {
    public boolean isGoogleLoggedIn = false;
    private RecyclerView myCollectionRecyclerView;
    private WhiskeyAdapter myCollectionAdapter;
    private List<Whiskey> myCollectionList;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment3, container, false);

        myCollectionRecyclerView = view.findViewById(R.id.recyclerView);
        myCollectionList = new ArrayList<>();
        myCollectionAdapter = new WhiskeyAdapter(myCollectionList, requireContext());

        myCollectionRecyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        myCollectionRecyclerView.setAdapter(myCollectionAdapter);

        // Firebase에서 사용자의 위스키 컬렉션을 로드
        loadMyCollection();

        return view;
    }




    private void loadMyCollection() {
        FirebaseAuth mAuth = FirebaseAuth.getInstance();
        FirebaseUser user = mAuth.getCurrentUser();

        if (user != null) {
            String uid = user.getUid();
            DatabaseReference myCollectionRef = FirebaseDatabase.getInstance().getReference("users").child(uid).child("whiskeys");

            myCollectionRef.addListenerForSingleValueEvent(new ValueEventListener() {
                @Override
                public void onDataChange(@NonNull DataSnapshot dataSnapshot) {
                    // 리스트가 비어 있는지 확인한 후에만 지우도록 수정
                    if (!myCollectionList.isEmpty()) {
                        myCollectionList.clear();
                    }

                    for (DataSnapshot snapshot : dataSnapshot.getChildren()) {
                        if (snapshot.getValue(Boolean.class) != null && snapshot.getValue(Boolean.class)) {
                            // snapshot.getKey()를 사용하여 위스키의 이름을 가져옵니다.
                            String whiskeyName = snapshot.getKey();

                            // 위스키의 이름을 사용하여 해당 위스키의 데이터를 가져오고 My Collection 리스트에 추가합니다.
                            DatabaseReference whiskeyRef = FirebaseDatabase.getInstance().getReference("whiskeys").child(whiskeyName);
                            whiskeyRef.addListenerForSingleValueEvent(new ValueEventListener() {
                                @Override
                                public void onDataChange(@NonNull DataSnapshot whiskeySnapshot) {
                                    if (whiskeySnapshot.exists()) {
                                        // Whiskey 객체를 생성하여 My Collection 리스트에 추가합니다.
                                        Whiskey whiskey = whiskeySnapshot.getValue(Whiskey.class);
                                        if (whiskey != null) {
                                            myCollectionList.add(whiskey);
                                            myCollectionAdapter.notifyDataSetChanged();
                                        }
                                    }
                                }

                                @Override
                                public void onCancelled(@NonNull DatabaseError databaseError) {
                                    Toast.makeText(requireContext(), "위스키 데이터를 가져오는 중 오류가 발생했습니다.", Toast.LENGTH_SHORT).show();
                                }
                            });
                        }
                    }
                }

                @Override
                public void onCancelled(@NonNull DatabaseError databaseError) {
                    Toast.makeText(requireContext(), "컬렉션을 로드하는 데 실패했습니다: " + databaseError.getMessage(), Toast.LENGTH_SHORT).show();
                }
            });
        }
    }
}