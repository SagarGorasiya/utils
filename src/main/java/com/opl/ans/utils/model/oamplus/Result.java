package com.opl.ans.utils.model.oamplus;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Result {

    private String panStatusCode;
    private String panStatus;
    private String message;
    private String status;
    private Boolean nameMatch;
    private Boolean dobMatch;

    private String udyamRegistrationNo;
    private String dateOfRegistration;
    private String interestedInTreds;
    private String interestedInGem;
    private Profile profile;
    private BankDetails bankDetails;
    private Details details;
    private EmploymentDetails employmentDetails;
    private Financials financials;
    private List<BranchDetail> branchDetails;
    private OfficialAddress officialAddress;
    private List<Industry> industry;
    private List<EnterpriseType> enterpriseType;

}
