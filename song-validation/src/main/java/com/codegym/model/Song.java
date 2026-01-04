package com.codegym.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "song")
public class Song {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotEmpty(message = "Tên bài hát không được để trống")
    @Size(max = 800)
    @Pattern(regexp = "^[\\p{L}0-9 ]+$", message = "Tên bài hát không được chứa ký tự đặc biệt")
    @Column(name = "ten_bai_hat")
    private String tenBaiHat;

    @NotEmpty(message = "Nghệ sĩ không được để trống")
    @Size(max = 300)
    @Pattern(regexp = "^[\\p{L}0-9 ]+$", message = "Nghệ sĩ không được chứa ký tự đặc biệt")
    @Column(name = "nghe_si")
    private String ngheSi;

    @NotEmpty(message = "Thể loại không được để trống")
    @Size(max = 1000)
    @Pattern(regexp = "^[\\p{L}0-9 ,]+$", message = "Thể loại chỉ được chứa chữ, số, khoảng trắng và dấu phẩy")
    @Column(name = "the_loai")
    private String theLoai;

    public Song() {}

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getTenBaiHat() { return tenBaiHat; }
    public void setTenBaiHat(String tenBaiHat) { this.tenBaiHat = tenBaiHat; }

    public String getNgheSi() { return ngheSi; }
    public void setNgheSi(String ngheSi) { this.ngheSi = ngheSi; }

    public String getTheLoai() { return theLoai; }
    public void setTheLoai(String theLoai) { this.theLoai = theLoai; }
}
