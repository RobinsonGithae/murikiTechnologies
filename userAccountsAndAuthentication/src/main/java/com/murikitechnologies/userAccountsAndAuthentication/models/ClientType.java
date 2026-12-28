package com.murikitechnologies.userAccountsAndAuthentication.models;

import com.murikitechnologies.userAccountsAndAuthentication.enums.Category;
import com.murikitechnologies.userAccountsAndAuthentication.enums.YesNo;
import com.murikitechnologies.userAccountsAndAuthentication.models.audit.BaseAudit;

import jakarta.persistence.*;
import lombok.*;


@EqualsAndHashCode(callSuper = true)
@Entity
@Data
@AllArgsConstructor
@Builder
@NoArgsConstructor
@Table(name = "EVNT_CLIENT_TYPES", schema = "EVENTS_DB")
@AttributeOverrides({
        @AttributeOverride(name = "createdBy", column = @Column(name = "CLNTY_CREATED_BY")),
        @AttributeOverride(name = "createdDate", column = @Column(name = "CLNTY_CREATED_DATE")),
        @AttributeOverride(name = "modifiedBy", column = @Column(name = "CLNTY_MODIFIED_BY")),
        @AttributeOverride(name = "modifiedDate", column = @Column(name = "CLNTY_MODIFIED_DATE"))
})
public class ClientType extends BaseAudit {

	@Transient
	private static final long serialVersionUID = 1L;

	@Id
    @GeneratedValue
    @Column(name = "CLNTY_CODE")
    @SequenceGenerator(name = "TQC_CLNTY_CODE_SEQ", schema = "TQ_CRM")
    private Long code;

    @Column(name = "CLNTY_CLNT_TYPE")
    private String clientTypeName;

    @Column(name = "CLNTY_CATEGORY")
    @Enumerated(EnumType.STRING)
    private Category category;

    @Column(name = "CLNTY_DESC")
    private String description;

    @Column(name = "CLNTY_TYPE")
    private String type;

    @Column(name = "CLNTY_PERSON")
    @Enumerated(EnumType.STRING)
    private YesNo person;
    
    @Column(name = "CLNTY_ORG_CODE")
    private Long organizationId;

}