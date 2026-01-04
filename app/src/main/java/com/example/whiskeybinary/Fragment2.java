package com.example.whiskeybinary;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;
import java.util.List;

//위스키 검색
public class Fragment2 extends Fragment {
    private EditText searchEditText;
    private Button searchButton;
    private ListView searchResultListView;
    private ArrayAdapter<String> searchResultAdapter;
    private List<String> searchResults;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment2, container, false);

        searchEditText = view.findViewById(R.id.editTextSearch);
        searchButton = view.findViewById(R.id.buttonSearch);
        searchResultListView = view.findViewById(R.id.listViewSearchResults);

        searchResults = new ArrayList<>();
        searchResultAdapter = new ArrayAdapter<>(requireContext(), android.R.layout.simple_list_item_1, searchResults);
        searchResultListView.setAdapter(searchResultAdapter);

        searchResultListView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                String selectedWhiskey = searchResults.get(position);
                openWhiskeyInfo(selectedWhiskey);
            }
        });

        searchButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                searchWhiskeys();
            }
        });

        return view;
    }

    private void searchWhiskeys() {
        String searchQuery = searchEditText.getText().toString().trim();
        if (!searchQuery.isEmpty()) {
            DatabaseReference databaseReference = FirebaseDatabase.getInstance().getReference("whiskeys");
            databaseReference.orderByChild("name").startAt(searchQuery).endAt(searchQuery + "\uf8ff")
                    .addListenerForSingleValueEvent(new ValueEventListener() {
                        @Override
                        public void onDataChange(@NonNull DataSnapshot dataSnapshot) {
                            searchResults.clear();
                            for (DataSnapshot snapshot : dataSnapshot.getChildren()) {
                                Whiskey whiskey = snapshot.getValue(Whiskey.class);
                                if (whiskey != null) {
                                    searchResults.add(whiskey.getName());
                                }
                            }
                            searchResultAdapter.notifyDataSetChanged();
                        }

                        @Override
                        public void onCancelled(@NonNull DatabaseError databaseError) {
                            Toast.makeText(requireContext(), "데이터를 가져오는 중 오류가 발생했습니다.", Toast.LENGTH_SHORT).show();
                        }
                    });
        } else {
            Toast.makeText(requireContext(), "검색어를 입력하세요.", Toast.LENGTH_SHORT).show();
        }
    }

    private void openWhiskeyInfo(String whiskeyName) {
        Intent intent = new Intent(requireContext(), Whiskey_Info.class);
        intent.putExtra("whiskeyName", whiskeyName);
        startActivity(intent);
    }
}
