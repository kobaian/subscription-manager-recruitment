package com.example.subscriptionmanager.infrastructure.time;

import com.example.subscriptionmanager.domain.port.TransactionalRunner;
import org.springframework.transaction.support.TransactionTemplate;

public class SpringTransactionalRunner implements TransactionalRunner {

    private final TransactionTemplate template;

    public SpringTransactionalRunner(TransactionTemplate template) {
        this.template = template;
    }

    @Override
    public <T> T required(SupplierWithException<T> supplier) {
        return template.execute(status -> supplier.get());
    }
}