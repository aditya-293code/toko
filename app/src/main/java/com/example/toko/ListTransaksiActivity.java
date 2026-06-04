package com.example.toko;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ListTransaksiActivity extends AppCompatActivity {

    private DatabaseHelper dbHelper;
    private TextView tvDataList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_list_transaksi);

        dbHelper = new DatabaseHelper(this);
        tvDataList = findViewById(R.id.tvDataList);

        displayData();
    }

    private void displayData() {
        Cursor res = dbHelper.getAllData();
        if (res.getCount() == 0) {
            tvDataList.setText("Tidak ada data ditemukan");
            return;
        }

        StringBuilder buffer = new StringBuilder();
        int no = 1;
        while (res.moveToNext()) {
            buffer.append("No.   : ").append(no++).append("\n");
            buffer.append("Nama Pembeli : ").append(res.getString(0)).append("\n");
            buffer.append("Nama Barang  : ").append(res.getString(1)).append("\n");
            buffer.append("Total harga  : ").append(res.getString(4)).append("\n\n");
        }
        buffer.append("dst");

        tvDataList.setText(buffer.toString());
    }
}