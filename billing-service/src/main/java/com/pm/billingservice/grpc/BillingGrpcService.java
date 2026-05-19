package com.pm.billingservice.grpc;

import billing.BillingRequest;
import billing.BillingResponse;
import billing.BillingServiceGrpc.BillingServiceImplBase;
import io.grpc.stub.StreamObserver;
import lombok.extern.slf4j.Slf4j;
import net.devh.boot.grpc.server.service.GrpcService;

@Slf4j
@GrpcService
public class BillingGrpcService extends BillingServiceImplBase {

    @Override
    public void createBillingAccount(BillingRequest billingRequest, StreamObserver<BillingResponse> responseObserver){
         log.info("CreateBillingAccount request received {}", billingRequest.toString());

         //business logic like saving or updating etc

        BillingResponse billingResponse = BillingResponse
                .newBuilder()
                .setAccountId("123")
                .setStatus("ACTIVE")
                .build();
        responseObserver.onNext(billingResponse);
        // we can send many onNext responses before we complete unlike REST where only 1 response can be sent
        responseObserver.onCompleted();
    }
}
