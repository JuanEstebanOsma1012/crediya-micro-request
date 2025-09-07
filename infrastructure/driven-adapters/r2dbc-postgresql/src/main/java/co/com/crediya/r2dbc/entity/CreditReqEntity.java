package co.com.crediya.r2dbc.entity;

import co.com.crediya.model.creditreq.CreditStatus;
import co.com.crediya.model.creditreq.CreditType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class CreditReqEntity {
    
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @Column(nullable = false)
    @NotBlank
    private String userId;

    @Column(nullable = false)
    @Min(10000000)
    @NotBlank
    private Integer amount;

    private Integer monthsDeadline;

    @Column(nullable = false)
    @NotBlank
    private CreditType creditType;

    @Column(nullable = false)
    @NotBlank
    private CreditStatus creditStatus;

}
