package com.mycompany.presensia.model;

import java.util.Date;

public class LogAbsensi {
    private String idAbsensi;
    private String username;
    private Date waktuHadir;
    private String status; // Contoh: "Hadir", "Izin", "Sakit"

    // Constructor
    public LogAbsensi(String idAbsensi, String username, Date waktuHadir, String status) {
        this.idAbsensi = idAbsensi;
        this.username = username;
        this.waktuHadir = waktuHadir;
        this.status = status;
    }

    // Getter dan Setter
    public String getIdAbsensi() {
        return idAbsensi;
    }

    public void setIdAbsensi(String idAbsensi) {
        this.idAbsensi = idAbsensi;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public Date getWaktuHadir() {
        return waktuHadir;
    }

    public void setWaktuHadir(Date waktuHadir) {
        this.waktuHadir = waktuHadir;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}