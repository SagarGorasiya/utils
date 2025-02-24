package com.opl.ans.utils.model.oamplus;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor

public class BankDetails {
    private String bank;
    private String ifsc;
    private String acNo;
}