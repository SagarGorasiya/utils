package com.opl.ans.utils.model.oamplus;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor

public class Profile {
    private String name;
    private String majorActivity;
    private String organizationType;
    private String ownerName;
    private String pan;
    private Object previousITRStatus;
    private Object itrType;
    private String gstnStatus;
    private String mobile;
    private String emailId;
    private String socialCategory;
    private String gender;
    private String speciallyAbled;
    private String dateOfIncorporation;
    private String dateOfCommencement;
    private String enterpriseType;
}