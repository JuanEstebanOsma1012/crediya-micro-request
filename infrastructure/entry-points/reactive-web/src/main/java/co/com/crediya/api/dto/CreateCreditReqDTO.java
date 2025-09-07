package co.com.crediya.api.dto;

import co.com.crediya.model.creditreq.CreditStatus;
import co.com.crediya.model.creditreq.CreditType;

public record CreateCreditReqDTO(

    String userId,
    Integer amount,
    Integer monthsDeadline,
    CreditType creditType,
    CreditStatus creditStatus

) {}
