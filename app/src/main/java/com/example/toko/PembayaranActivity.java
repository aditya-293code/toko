package com.example.toko;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class PembayaranActivity extends AppCompatActivity {

    private EditText etPembeli, etEbook, etHarga, etBeli;
    private EditText etJumlahHarga, etDiscount, etTotalHarga, etBayar, etKembali;
    private Button btnProses, btnBayar, btnList;
    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pembayaran);

        dbHelper = new DatabaseHelper(this);
        initViews();

        btnProses.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateProses();
            }
        });

        btnBayar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateBayar();
            }
        });

        btnList.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(PembayaranActivity.this, ListTransaksiActivity.class);
                startActivity(intent);
            }
        });
    }

    private void initViews() {
        etPembeli = findViewById(R.id.etpembeli);
        etEbook = findViewById(R.id.etebook);
        etHarga = findViewById(R.id.etharga);
        etBeli = findViewById(R.id.etbeli);
        etJumlahHarga = findViewById(R.id.etjumlahharga);
        etDiscount = findViewById(R.id.etdiscount);
        etTotalHarga = findViewById(R.id.ettotalharga);
        etBayar = findViewById(R.id.etbayar);
        etKembali = findViewById(R.id.etkembali);
        btnProses = findViewById(R.id.btnproses);
        btnBayar = findViewById(R.id.btnbayar);
        btnList = findViewById(R.id.btnlist);
    }

    private void calculateProses() {
        String sHarga = etHarga.getText().toString();
        String sBeli = etBeli.getText().toString();

        if (sHarga.isEmpty() || sBeli.isEmpty()) {
            Toast.makeText(this, "Harga dan Jumlah Beli harus diisi", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double harga = Double.parseDouble(sHarga);
            int jumlahBeli = Integer.parseInt(sBeli);

            double jumlahHarga = harga * jumlahBeli;
            double discount = 0;

            if (jumlahBeli > 14) {
                discount = 0.10 * jumlahHarga;
            } else if (jumlahBeli > 9) {
                discount = 0.05 * jumlahHarga;
            } else if (jumlahBeli > 4) {
                discount = 0.02 * jumlahHarga;
            }

            double totalHarga = jumlahHarga - discount;

            etJumlahHarga.setText(String.valueOf((int) jumlahHarga));
            etDiscount.setText(String.valueOf((int) discount));
            etTotalHarga.setText(String.valueOf((int) totalHarga));
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Input harus angka", Toast.LENGTH_SHORT).show();
        }
    }

    private void calculateBayar() {
        String sTotal = etTotalHarga.getText().toString();
        String sBayar = etBayar.getText().toString();
        String sPembeli = etPembeli.getText().toString();
        String sBarang = etEbook.getText().toString();
        String sHarga = etHarga.getText().toString();
        String sBeli = etBeli.getText().toString();

        if (sTotal.isEmpty() || sBayar.isEmpty() || sPembeli.isEmpty() || sBarang.isEmpty()) {
            Toast.makeText(this, "Lengkapi data dan hitung proses dahulu", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double totalHarga = Double.parseDouble(sTotal);
            double uangBayar = Double.parseDouble(sBayar);

            if (uangBayar < totalHarga) {
                Toast.makeText(this, "Uang Bayar Kurang", Toast.LENGTH_SHORT).show();
                etKembali.setText("0");
            } else {
                double kembali = uangBayar - totalHarga;
                etKembali.setText(String.valueOf((int) kembali));

                boolean isInserted = dbHelper.insertData(
                        sPembeli,
                        sBarang,
                        Integer.parseInt(sHarga),
                        Integer.parseInt(sBeli),
                        (int) totalHarga
                );

                if (isInserted) {
                    Toast.makeText(this, "Data Berhasil Disimpan", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(this, "Gagal Menyimpan Data", Toast.LENGTH_SHORT).show();
                }
            }
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Input harus angka", Toast.LENGTH_SHORT).show();
        }
    }
}
