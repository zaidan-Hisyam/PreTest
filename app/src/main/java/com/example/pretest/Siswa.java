package com.example.pretest;

import java.io.Serializable;
import java.util.ArrayList;

public class Siswa implements Serializable {
    public String nama;
    public String kelas;
    public String absen;
    public ArrayList<String> mapel = new ArrayList<>();
    public ArrayList<Integer> nilai = new ArrayList<>();

    public Siswa(String nama, String kelas, String absen) {
        this.nama = nama;
        this.kelas = kelas;
        this.absen = absen;
    }
}
