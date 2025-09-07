package co.com.crediya.usecase.creditreq;

import lombok.RequiredArgsConstructor;
@RequiredArgsConstructor
public class CreditReqUseCase {

    private final co.com.crediya.model.creditreq.gateways.CreditReqRepository creditReqRepository;

    public void createCreditReq(co.com.crediya.model.creditreq.CreditReq creditReq) {
        creditReqRepository.saveCreditReq(creditReq);
    }

}
