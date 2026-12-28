package com.murikitechnologies.userAccountsAndAuthentication.models;

import java.util.Date;

import com.murikitechnologies.userAccountsAndAuthentication.models.audit.BaseAudit;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@EqualsAndHashCode(callSuper = true)
@Data
@AllArgsConstructor
@Builder
@Entity
@Table(name = "TQC_CLIENT_SYSTEMS")
@NoArgsConstructor
@AttributeOverrides({
        @AttributeOverride(name = "createdBy", column = @Column(name = "CSYS_CREATED_BY")),
        @AttributeOverride(name = "createdDate", column = @Column(name = "CSYS_CREATED_DATE")),
        @AttributeOverride(name = "modifiedBy", column = @Column(name = "CSYS_MODIFIED_BY")),
        @AttributeOverride(name = "modifiedDate", column = @Column(name = "CSYS_MODIFIED_DATE"))
})
public class ClientSystem extends BaseAudit {

	@Transient
	private static final long serialVersionUID = 1L;

	@Id
    @Column(name = "CSYS_CODE")
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @ManyToOne
    @NotFound(action = NotFoundAction.IGNORE)
    @JoinColumn(name = "CSYS_CLNT_CODE")
    @JsonIgnoreProperties({"clienSystems"})
    private Client client;

    @Column(name = "CSYS_SYS_CODE")
    private Long systemId;

    @Column(name = "CSYS_WEF")
    private Date withEffectFrom;

    @Column(name = "CSYS_WET")
    private Date withEffectTo;
}
