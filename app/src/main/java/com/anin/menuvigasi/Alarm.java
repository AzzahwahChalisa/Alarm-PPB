package com.anin.menuvigasi;

public class Alarm {

    private String nama;
    private String jam;
    private boolean aktif;

    public Alarm(String nama, String jam, boolean aktif) {
        this.nama = nama;
        this.jam = jam;
        this.aktif = aktif;
    }

    public String getNama() {
        return nama;
    }

    public String getJam() {
        return jam;
    }

    public boolean isAktif() {
        return aktif;
    }

    public void setAktif(boolean aktif) {
        this.aktif = aktif;
    }
}