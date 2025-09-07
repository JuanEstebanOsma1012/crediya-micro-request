package co.com.crediya.r2dbc;

import co.com.crediya.model.creditreq.CreditReq;
import co.com.crediya.model.creditreq.gateways.CreditReqRepository;
import co.com.crediya.r2dbc.entity.CreditReqEntity;
import co.com.crediya.r2dbc.helper.ReactiveAdapterOperations;
import org.reactivecommons.utils.ObjectMapper;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
public class MyReactiveRepositoryAdapter extends ReactiveAdapterOperations<
    CreditReq,
    CreditReqEntity,
    String,
    MyReactiveRepository
> implements CreditReqRepository {
    public MyReactiveRepositoryAdapter(MyReactiveRepository repository, ObjectMapper mapper) {
        /**
         *  Could be use mapper.mapBuilder if your domain model implement builder pattern
         *  super(repository, mapper, d -> mapper.mapBuilder(d,ObjectModel.ObjectModelBuilder.class).build());
         *  Or using mapper.map with the class of the object model
         */
        super(repository, mapper, d -> mapper.map(d, CreditReq.class/* change for domain model */));
    }

    @Override
    @Transactional
    public void saveCreditReq(CreditReq creditReq) {
        repository.save(toData(
            creditReq
        ));
    }

}
