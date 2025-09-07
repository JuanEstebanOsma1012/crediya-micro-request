package co.com.crediya.api;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;

import co.com.crediya.api.mapper.CreditReqDTOMapper;
import co.com.crediya.usecase.creditreq.CreditReqUseCase;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class Handler {
//private  final UseCase useCase;
//private  final UseCase2 useCase2;

    /* public Mono<ServerResponse> listenGETUseCase(ServerRequest serverRequest) {
        // useCase.logic();
        return ServerResponse.ok().bodyValue("");
    }

    public Mono<ServerResponse> listenGETOtherUseCase(ServerRequest serverRequest) {
        // useCase2.logic();
        return ServerResponse.ok().bodyValue("");
    } */

    private final CreditReqUseCase creditReqUseCase;
    private final CreditReqDTOMapper creditReqDTOMapper;

    public Mono<ServerResponse> listenPOSTUseCase(ServerRequest serverRequest) {

        return serverRequest.bodyToMono(co.com.crediya.api.dto.CreateCreditReqDTO.class)
                .map(creditReqDTOMapper::toCreditReq)
                .flatMap(creditReq -> {
                    try {
                        creditReqUseCase.createCreditReq(creditReq);
                        return Mono.just(creditReq);
                    } catch (Exception e) {
                        return Mono.error(new RuntimeException("Credit request couldn't be sended"));
                    }
                })
                .flatMap(creditReq -> ServerResponse.ok().bodyValue("Credit request sended successfully"));
    }
}
