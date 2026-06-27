package com.example.pretest;

import android.content.Intent;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    EditText etUts, etUas, etTugas, etMapel;
    EditText etNama, etKelas, etAbsen;
    TextView tvRataTugas;
    CheckBox cbTugas;
    RadioButton rbUjianDominan, rbSeimbang;
    Button btnTambah, btnHitung, btnReset;
    public static ArrayList<Siswa> daftarSiswa = new ArrayList<>();
    ArrayList<Integer> listTugas = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etUts = findViewById(R.id.etUts);
        etUas = findViewById(R.id.etUas);
        etTugas = findViewById(R.id.etTugas);
        etMapel = findViewById(R.id.etMapel);
        etNama = findViewById(R.id.etNama);
        etKelas = findViewById(R.id.etKelas);
        etAbsen = findViewById(R.id.etAbsen);
        tvRataTugas = findViewById(R.id.tvRataTugas);

        cbTugas = findViewById(R.id.cbTugas);
        rbUjianDominan = findViewById(R.id.rbUjianDominan);
        rbSeimbang = findViewById(R.id.rbSeimbang);

        btnTambah = findViewById(R.id.btnTambah);
        btnHitung = findViewById(R.id.btnHitung);
        btnReset = findViewById(R.id.btnReset);

        btnTambah.setOnClickListener(v -> tambahTugas());
        btnHitung.setOnClickListener(v -> hitungNilai());
        btnReset.setOnClickListener(v -> resetSemuaData());
    }

    void resetSemuaData() {
        daftarSiswa.clear();
        etNama.setText("");
        etKelas.setText("");
        etAbsen.setText("");
        etMapel.setText("");
        etUts.setText("");
        etUas.setText("");
        listTugas.clear();
        tvRataTugas.setText("Rata-rata tugas: 0 (0 tugas)");
        etNama.requestFocus();
        Toast.makeText(this, "Semua data siswa berhasil direset", Toast.LENGTH_SHORT).show();
    }

    void tambahTugas() {
        if (etTugas.getText().toString().trim().isEmpty()) {
            Toast.makeText(this, "Nilai tugas kosong", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            int nilai = Integer.parseInt(etTugas.getText().toString().trim());
            listTugas.add(nilai);
            etTugas.setText("");

            int total = 0;
            for (int n : listTugas) {
                total += n;
            }

            int rata = total / listTugas.size();
            tvRataTugas.setText("Rata-rata tugas: " + rata + " (" + listTugas.size() + " tugas)");
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Nilai tugas tidak valid", Toast.LENGTH_SHORT).show();
        }
    }

    void hitungNilai() {

        if (etNama.getText().toString().trim().isEmpty() ||
                etKelas.getText().toString().trim().isEmpty() ||
                etAbsen.getText().toString().trim().isEmpty() ||
                etMapel.getText().toString().trim().isEmpty()) {

            Toast.makeText(this, "Lengkapi data siswa dan mapel", Toast.LENGTH_SHORT).show();
            return;
        }

        if (etUts.getText().toString().trim().isEmpty() || etUas.getText().toString().trim().isEmpty()) {
            Toast.makeText(this, "UTS dan UAS wajib diisi", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            int uts = Integer.parseInt(etUts.getText().toString().trim());
            int uas = Integer.parseInt(etUas.getText().toString().trim());

            int rataTugas = 0;
            if (cbTugas.isChecked() && listTugas.size() > 0) {
                int total = 0;
                for (int n : listTugas) total += n;
                rataTugas = total / listTugas.size();
            }

            int nilaiAkhir;
            if (rbUjianDominan.isChecked()) {
                nilaiAkhir = (int) ((uts * 0.3) + (uas * 0.5) + (rataTugas * 0.2));
            } else {
                nilaiAkhir = (int) ((uts * 0.4) + (uas * 0.4) + (rataTugas * 0.2));
            }

            String namaStr = etNama.getText().toString().trim();
            String kelasStr = etKelas.getText().toString().trim();
            String absenStr = etAbsen.getText().toString().trim();
            String mapelStr = etMapel.getText().toString().trim();

            Siswa currentSiswa = null;
            for (Siswa s : daftarSiswa) {
                if (s.nama.equalsIgnoreCase(namaStr)) {
                    currentSiswa = s;
                    break;
                }
            }
            if (currentSiswa == null) {
                currentSiswa = new Siswa(namaStr, kelasStr, absenStr);
                daftarSiswa.add(currentSiswa);
            }

            currentSiswa.mapel.add(mapelStr);
            currentSiswa.nilai.add(nilaiAkhir);

            // Menyiapkan data intent
            Intent intent = new Intent(this, ResultActivity.class);
            intent.putExtra("daftarSiswa", daftarSiswa);

            // Reset field nilai mapel agar mudah menambah mapel selanjutnya
            etMapel.setText("");
            etUts.setText("");
            etUas.setText("");
            listTugas.clear();
            tvRataTugas.setText("Rata-rata tugas: 0 (0 tugas)");
            etMapel.requestFocus();

            startActivity(intent);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Nilai UTS/UAS tidak valid", Toast.LENGTH_SHORT).show();
        }
    }
}
