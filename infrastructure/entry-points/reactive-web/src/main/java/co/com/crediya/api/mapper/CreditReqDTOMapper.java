package co.com.crediya.api.mapper;

import org.mapstruct.Mapper;

import co.com.crediya.api.dto.CreateCreditReqDTO;
import co.com.crediya.model.creditreq.CreditReq;

@Mapper(componentModel = "spring")
public interface CreditReqDTOMapper {
    
    CreateCreditReqDTO toCreateCreditReqDTO(CreditReq creditReq);

    CreditReq toCreditReq(CreateCreditReqDTO createCreditReqDTO);

}
