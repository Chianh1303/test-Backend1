package org.example.test_backend1.model;


import jakarta.persistence.*;
import org.springframework.data.annotation.Id;


@Entity
@Table(name = "student")
public class Student {
    @jakarta.persistence.Id
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String name;

    @Column(name = "diem_ly_thuyet")
    private Double diemLyThuyet;

    @Column(name = "diem_thuc_hanh")
    private Double diemThucHanh;

    private String moTa;
    private String danhGia;


    private int classId;

    public Student() {
    }

    public Student(Integer id, int classId, String danhGia, Double diemLyThuyet, Double diemThucHanh, String moTa, String name) {
        this.id = id;
        this.classId = classId;
        this.danhGia = danhGia;
        this.diemLyThuyet = diemLyThuyet;
        this.diemThucHanh = diemThucHanh;
        this.moTa = moTa;
        this.name = name;
    }

    public int getClassId() {
        return classId;
    }

    public void setClassId(int classId) {
        this.classId = classId;
    }

    public String getDanhGia() {
        return danhGia;
    }

    public void setDanhGia(String danhGia) {
        this.danhGia = danhGia;
    }

    public Double getDiemLyThuyet() {
        return diemLyThuyet;
    }

    public void setDiemLyThuyet(Double diemLyThuyet) {
        this.diemLyThuyet = diemLyThuyet;
    }

    public Double getDiemThucHanh() {
        return diemThucHanh;
    }

    public void setDiemThucHanh(Double diemThucHanh) {
        this.diemThucHanh = diemThucHanh;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getMoTa() {
        return moTa;
    }

    public void setMoTa(String moTa) {
        this.moTa = moTa;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
