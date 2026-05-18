package com.example.btth4;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlElementWrapper;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlRootElement;
import java.util.List;

@JacksonXmlRootElement(localName = "danhSachSinhVien")
public class SinhVienList {

    @JacksonXmlElementWrapper(useWrapping = false)
    private List<SinhVien> sinhVien;

    public SinhVienList() {
    }

    public SinhVienList(List<SinhVien> sinhVien) {
        this.sinhVien = sinhVien;
    }

    public List<SinhVien> getSinhVien() {
        return sinhVien;
    }

    public void setSinhVien(List<SinhVien> sinhVien) {
        this.sinhVien = sinhVien;
    }
}
