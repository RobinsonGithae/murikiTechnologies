package com.murikitechnologies.userAccountsAndAuthentication.models;

import com.murikitechnologies.userAccountsAndAuthentication.enums.Category;
import com.murikitechnologies.userAccountsAndAuthentication.enums.Status;
import com.murikitechnologies.userAccountsAndAuthentication.models.audit.BaseAudit;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;


@Entity
@Data
@EqualsAndHashCode(callSuper = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "EVNT_CLIENTS", schema = "EVENTS_DB")
public class Client extends BaseAudit {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "CLNT_CODE", updatable = false, nullable = false)
    private Long id;

    @Column(name = "CLNT_SHT_DESC")
    private String shortDescription;

    @Column(name = "CLNT_CLIENT_LEVEL")
    private String level;

    @Column(name = "CLNT_NAME")
    private String name;

    @Column(name = "CLNT_OTHER_NAMES")
    private String otherNames;

    @Column(name = "CLNT_SURNAME")
    private String surname;

    @Column(name = "CLNT_ID_REG_NO")
    private String idNumber;

    @Column(name = "CLNT_DOB")
    private LocalDate dateOfBirth;

    @Column(name = "CLNT_PIN")
    private String pinNumber;

    @Column(name = "CLNT_SMS_TEL")
    private String smsTelephone;

    @Column(name = "CLNT_PHYSICAL_ADDRS")
    private String physicalAddress;

    @Column(name = "CLNT_POSTAL_ADDRS")
    private String postalAddress;

    @Column(name = "CLNT_PASSPORT_NO")
    private String passportNumber;

    @Column(name = "CLNT_EMAIL_ADDRS")
    private String emailAddress;

    @Column(name = "CLNT_TEL")
    private String telephone1;

    @Column(name = "CLNT_TEL2")
    private String telephone2;

    @Column(name = "CLNT_FAX")
    private String fax;

    @Column(name = "CLNT_STATUS")
    @Enumerated(EnumType.STRING)
    private Status status;

    @ManyToOne
    @JoinColumn(name = "CLNT_TYPE", referencedColumnName = "CLNTY_TYPE")
    private ClientType clientType;

    @Column(name = "CLNT_GENDER")
    private String gender;

    @Column(name = "CLNT_TITLE")
    private String title;

    @Column(name = "CLNT_BUSINESS")
    private String business;

    @Column(name = "CLNT_CNTCT_NAME_1")
    private String contactName;

    @Column(name = "CLNT_CNTCT_NAME_2")
    private String contactName2;

    @Column(name = "CLNT_CNTCT_EMAIL_1")
    private String contactEmail;

    @Column(name = "CLNT_CNTCT_EMAIL_2")
    private String contactEmail2;

    @Column(name = "CLNT_CNTCT_PHONE_1")
    private String contactPhone;

    @Column(name = "CLNT_CNTCT_PHONE_2")
    private String secondContactPhone;

    @Column(name = "CLNT_WEF")
    private LocalDate withEffectFromDate;

    @Column(name = "CLNT_WET")
    private LocalDate withEffectToDate;

    @Column(name = "CLNT_ORG_CODE")
    private Long organizationId;

    @Column(name = "CLNT_COU_CODE")
    private Long countryId;

    @Column(name = "CLNT_TWN_CODE")
    private Long townId;

    @Column(name = "CLNT_BRN_CODE")
    private Long branchId;

    @Column(name = "CLNT_OCC_CODE")
    private Long occupationId;

    @Column(name = "CLNT_OCCUPATION")
    private String occupation;

    @Column(name = "CLNT_ID_TYPE")
    private String modeOfIdentity;

//    @ManyToOne(fetch = FetchType.LAZY)
//    @JoinColumn(name = "CLNT_ACT_CODE", referencedColumnName = "TPA_CODE")
//    private Account account;

    @Column(name = "CLTN_CLIENT_TYPES")
    @Enumerated(EnumType.STRING)
    private Category category;

    public String getFullName() {
        String fullName= this.getTitle();

        fullName = fullName.concat(this.getName() == null ? "" : this.getName().concat(" "));
        fullName = fullName.concat(this.getOtherNames() == null ? " " : this.getOtherNames().concat(" "));
        fullName = fullName.concat(this.getSurname() == null ? " " : this.getSurname());
        return fullName;
    }

}
