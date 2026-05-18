package com.example.btth4;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;

@RestController
public class SinhVienController {

    @GetMapping(
            value = "/sinhvien",
            produces = {
                    MediaType.APPLICATION_JSON_VALUE,
                    MediaType.APPLICATION_XML_VALUE
            }
    )
    public SinhVienList getSinhVien() {
        return new SinhVienList(Arrays.asList(
                new SinhVien("SV01", "Nguyen Van A", 8.5),
                new SinhVien("SV02", "Tran Thi B", 7.8),
                new SinhVien("SV03", "Le Van C", 9.0)
        ));
    }
}