package com.example.recyclerview;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private List<Gift> giftList;
    private GiftAdapter adapter;
    private TextView selectedText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        selectedText = findViewById(R.id.textViewSelected);

        RecyclerView recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        giftList = new ArrayList<>();
        // Добавляем подарки
        giftList.add(new Gift("Телефон", 10000, R.drawable.phone));
        giftList.add(new Gift("Наушники", 2000, R.drawable.headphones));
        giftList.add(new Gift("Книга", 300, R.drawable.book));

        adapter = new GiftAdapter(giftList);
        recyclerView.setAdapter(adapter);

        Button showButton = findViewById(R.id.buttonShowSelected);
        showButton.setOnClickListener(v -> showSelectedGifts());
    }

    private void showSelectedGifts() {
        StringBuilder sb = new StringBuilder("Выбраны подарки:\n");
        for (Gift gift : giftList) {
            if (gift.isSelected()) {
                sb.append(gift.getName()).append(" - ").append(gift.getPrice()).append(" грн\n");
            }
        }
        selectedText.setText(sb.toString());
    }
}
