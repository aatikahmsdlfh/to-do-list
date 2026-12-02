/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

public class MataKuliah {

    private int idMatkul;
    private String namaMatkul;
    private String dosen;

    public MataKuliah() {
    }

    public MataKuliah(int idMatkul, String namaMatkul, String dosen) {
        this.idMatkul = idMatkul;
        this.namaMatkul = namaMatkul;
        this.dosen = dosen;
    }

    public int getIdMatkul() {
        return idMatkul;
    }

    public void setIdMatkul(int idMatkul) {
        this.idMatkul = idMatkul;
    }

    public String getNamaMatkul() {
        return namaMatkul;
    }

    public void setNamaMatkul(String namaMatkul) {
        this.namaMatkul = namaMatkul;
    }

    public String getDosen() {
        return dosen;
    }

    public void setDosen(String dosen) {
        this.dosen = dosen;
    }
}