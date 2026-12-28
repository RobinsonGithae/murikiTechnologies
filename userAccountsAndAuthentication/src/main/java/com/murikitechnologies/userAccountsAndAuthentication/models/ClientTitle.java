package com.murikitechnologies.userAccountsAndAuthentication.models;



import com.murikitechnologies.userAccountsAndAuthentication.enums.Gender;
import com.murikitechnologies.userAccountsAndAuthentication.models.audit.BaseAudit;

import jakarta.persistence.*;
import lombok.*;

@EqualsAndHashCode(callSuper = true)
@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Builder
@Table(name = "TQC_CLIENT_TITLES", schema = "TQ_CRM")
@AttributeOverrides({
        @AttributeOverride(name = "createdBy", column = @Column(name = "CLT_CREATED_BY")),
        @AttributeOverride(name = "createdDate", column = @Column(name = "CLT_CREATED_DATE")),
        @AttributeOverride(name = "modifiedBy", column = @Column(name = "CLT_MODIFIED_BY")),
        @AttributeOverride(name = "modifiedDate", column = @Column(name = "CLT_MODIFIED_DATE"))
})
public class ClientTitle extends BaseAudit {

    /**
	 * 
	 */
	@Transient
	private static final long serialVersionUID = 1L;

	@Id
    @GeneratedValue
    @SequenceGenerator(name = "TQC_CLT_CODE_SEQ", schema = "TQ_CRM")
    @Column(name = "CLT_CODE")
    private Long id;

    @Column(name = "CLT_SHT_DESC")
    private String shortDescription;

    @Column(name = "CLNT_DESC")
    private String description;

    @Column(name = "CLT_GENDER")
    @Enumerated(EnumType.STRING)
    private Gender gender;
    
    @Column(name = "CLT_ORG_CODE")
    private Long organizationId;
}
