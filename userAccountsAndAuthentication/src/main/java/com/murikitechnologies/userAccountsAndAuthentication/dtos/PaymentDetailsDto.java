/**
 * RobinsonGithae
 * Nov 17th, 2026 8:47:00 AM
 */
package com.murikitechnologies.userAccountsAndAuthentication.dtos;

import java.io.Serializable;
import java.util.Date;

import com.murikitechnologies.userAccountsAndAuthentication.enums.YesNo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

/**
 * @author
 * @Since v1.0.0
 *
 */
@AllArgsConstructor
@Builder
@Data
public class PaymentDetailsDto implements Serializable{

    private Long id;
	
    private Long bank_branch_id;
	
    private Long currency_id;
	
    private String account_number;

    private Date effective_from_date;
	
    private Date effective_to_date;

    private YesNo is_default_channel;

    private Long partyAccountId;

    private String MPAYNO;

    private String IBAN;

    private String preferedChannel;
}
