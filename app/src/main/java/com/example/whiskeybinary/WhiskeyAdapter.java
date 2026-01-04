package com.example.whiskeybinary;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class WhiskeyAdapter extends RecyclerView.Adapter<WhiskeyAdapter.ViewHolder> {

    private List<Whiskey> whiskeyList;
    private Context context;

    public WhiskeyAdapter(List<Whiskey> whiskeyList, Context context) {
        this.whiskeyList = whiskeyList;
        this.context = context;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.whiskey_item, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Whiskey whiskey = whiskeyList.get(position);

        holder.textWhiskeyName.setText(whiskey.getName());
        holder.textWhiskeyRating.setText("평점: " + whiskey.getRating());
        holder.imageWhiskey.setImageResource(whiskey.getImageResource());

        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // Whiskey_Info 액티비티로 이동하는 코드
                Intent intent = new Intent(context, Whiskey_Info.class);
                intent.putExtra("whiskeyName", whiskey.getName());
                context.startActivity(intent);
            }
        });
    }

    @Override
    public int getItemCount() {
        return whiskeyList.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        ImageView imageWhiskey;
        TextView textWhiskeyName;
        TextView textWhiskeyRating;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            imageWhiskey = itemView.findViewById(R.id.imageWhiskey);
            textWhiskeyName = itemView.findViewById(R.id.textWhiskeyName);
            textWhiskeyRating = itemView.findViewById(R.id.textWhiskeyRating);
        }
    }
}