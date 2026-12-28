package com.murikitechnologies.userAccountsAndAuthentication.models;

import com.murikitechnologies.userAccountsAndAuthentication.models.audit.BaseAudit;

import jakarta.persistence.*;
import lombok.*;

/**
 * @author
 * @Since v1.0.0
 * 
 * This class manages all parties/Entity mode of Identity {@link ModeOfIdentity}
 *
 */
@EqualsAndHashCode(callSuper = true)
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "TQC_MODE_OF_IDENTITY", schema = "EVENTS_DB")
@AttributeOverrides({
        @AttributeOverride(name = "createdBy", column = @Column(name = "MOI_CREATED_BY")),
        @AttributeOverride(name = "createdDate", column = @Column(name = "MOI_CREATED_DATE")),
        @AttributeOverride(name = "modifiedBy", column = @Column(name = "MOI_MODIFIED_BY")),
        @AttributeOverride(name = "modifiedDate", column = @Column(name = "MOI_MODIFIED_DATE"))
})
public class ModeOfIdentity extends BaseAudit {

	@Transient
	private static final long serialVersionUID = 1L;

	@Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "MOI_CODE", updatable = false, nullable = false)
    private Long id;

	@Column(name = "MOI_ORG_CODE", nullable = false)
    private Long orgCode;
	
	@Column(name = "MOI_NAME", nullable = false)
    private String name;

    @Column(name = "MOI_FORMAT")
    private String identityFormat;

    @Column(name = "MOI_FORMAT_ERROR")
    private String identityFormatError;
}
