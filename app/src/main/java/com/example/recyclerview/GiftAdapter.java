package com.example.recyclerview;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class GiftAdapter extends RecyclerView.Adapter<GiftAdapter.GiftViewHolder> {

    private final List<Gift> giftList;

    public GiftAdapter(List<Gift> giftList) {
        this.giftList = giftList;
    }

    @NonNull
    @Override
    public GiftViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_gift, parent, false);
        return new GiftViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull GiftViewHolder holder, int position) {
        Gift gift = giftList.get(position);

        // Обнуляем предыдущий слушатель, чтобы избежать проблем с CheckBox при скролле
        holder.checkBox.setOnCheckedChangeListener(null);

        holder.name.setText(gift.getName());
        holder.price.setText(gift.getPrice() + " грн");
        holder.image.setImageResource(gift.getImageResId());
        holder.checkBox.setChecked(gift.isSelected());

        // Слушатель изменения состояния CheckBox
        holder.checkBox.setOnCheckedChangeListener((buttonView, isChecked) -> gift.setSelected(isChecked));
    }

    @Override
    public int getItemCount() {
        return giftList.size();
    }

    public static class GiftViewHolder extends RecyclerView.ViewHolder {
        ImageView image;
        TextView name, price;
        CheckBox checkBox;

        public GiftViewHolder(@NonNull View itemView) {
            super(itemView);
            image = itemView.findViewById(R.id.imageViewGift);
            name = itemView.findViewById(R.id.textViewName);
            price = itemView.findViewById(R.id.textViewPrice);
            checkBox = itemView.findViewById(R.id.checkBoxSelect);
        }
    }
}
