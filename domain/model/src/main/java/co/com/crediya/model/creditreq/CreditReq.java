package co.com.crediya.model.creditreq;
import lombok.Builder;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class CreditReq {

    private String id;
    private String userId;
    private Integer amount;
    private Integer monthsDeadline;
    private CreditType creditType;

    @Builder.Default
    private CreditStatus creditStatus = CreditStatus.PENDIENTE;

}
