package com.example.subscriptionmanager.domain.port;

public interface TransactionalRunner {
    <T> T required(SupplierWithException<T> supplier);

    @FunctionalInterface
    interface SupplierWithException<T> {
        T get();
    }
}