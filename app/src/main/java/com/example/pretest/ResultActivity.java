package com.example.pretest;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class ResultActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        TextView tvNilai = findViewById(R.id.tvNilaiAkhir);
        TextView tvKeterangan = findViewById(R.id.tvKeterangan);
        Button btnBack = findViewById(R.id.btnBack);
        Button btnCopy = findViewById(R.id.btnCopy);

        ArrayList<Siswa> daftarSiswa = (ArrayList<Siswa>) getIntent().getSerializableExtra("daftarSiswa");

        if (daftarSiswa == null || daftarSiswa.isEmpty()) {
            tvNilai.setText("Data nilai belum tersedia");
            tvKeterangan.setText("");
            return;
        }

        StringBuilder semuaSiswaStr = new StringBuilder();
        int totalSemuaSiswa = 0;
        int jumlahMapelSemuaSiswa = 0;

        for (int j = 0; j < daftarSiswa.size(); j++) {
            Siswa siswa = daftarSiswa.get(j);
            semuaSiswaStr.append("Siswa ").append(j + 1).append(":\n");
            semuaSiswaStr.append("Nama : ").append(siswa.nama).append("\n");
            semuaSiswaStr.append("Kelas : ").append(siswa.kelas).append("\n");
            semuaSiswaStr.append("Absen : ").append(siswa.absen).append("\n\n");
            semuaSiswaStr.append("Daftar Nilai:\n");

            int totalSiswa = 0;
            for (int i = 0; i < siswa.mapel.size(); i++) {
                int n = siswa.nilai.get(i);
                totalSiswa += n;
                totalSemuaSiswa += n;
                jumlahMapelSemuaSiswa++;
                String predikat = getPredikat(n);
                semuaSiswaStr.append("• ").append(siswa.mapel.get(i))
                        .append(" : ")
                        .append(n)
                        .append(" (").append(predikat).append(")\n");
            }

            int rataSiswa = siswa.mapel.isEmpty() ? 0 : totalSiswa / siswa.mapel.size();
            semuaSiswaStr.append("\nRata-rata Siswa: ").append(rataSiswa)
                         .append(" (").append(getPredikat(rataSiswa)).append(")\n\n");
            semuaSiswaStr.append("----------------------------------\n\n");
        }

        tvNilai.setText(semuaSiswaStr.toString().trim());

        int rataRataTotal = jumlahMapelSemuaSiswa == 0 ? 0 : totalSemuaSiswa / jumlahMapelSemuaSiswa;
        String predikatAkhir = getPredikat(rataRataTotal);

        tvKeterangan.setText("Rata-rata Kelas (Seluruh Siswa): " + rataRataTotal + "\nPredikat Kelas: " + predikatAkhir);

        btnCopy.setOnClickListener(v -> {
            ClipboardManager clipboard =
                    (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);

            ClipData clip = ClipData.newPlainText("Nilai Raport", tvNilai.getText().toString() + "\n\n" + tvKeterangan.getText().toString());
            clipboard.setPrimaryClip(clip);

            Toast.makeText(this, "Hasil berhasil disalin", Toast.LENGTH_SHORT).show();
        });

        btnBack.setOnClickListener(v -> finish());
    }

    private String getPredikat(int nilai) {
        if (nilai >= 90) return "A";
        else if (nilai >= 80) return "B";
        else if (nilai >= 70) return "C";
        else if (nilai >= 60) return "D";
        else return "E";
    }
}
