package com.opl.ans.utils.model.oamplus;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor

public class OfficialAddress {
    private String flat;
    private String premises;
    private String village;
    private String block;
    private String road;
    private String city;
    private String state;
    private String pincode;
    private String district;
    private String email;
    private String mobile;
}