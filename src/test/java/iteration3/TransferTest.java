package iteration3;

import iteration3.models.CreateAccountResponse;
import iteration3.models.DepositRequest;
import iteration3.models.DepositResponse;
import iteration3.models.TransferRequest;
import iteration3.models.TransferResponse;
import iteration3.skeleton.Endpoint;
import iteration3.skeleton.requesters.ValidatedCrudRequester;
import iteration3.specs.RequestSpecs;
import iteration3.specs.ResponseSpecs;
import iteration3.steps.AdminSteps;
import org.junit.jupiter.api.Test;

public class TransferTest extends BaseTest {

    @Test
    public void userCanTransferMoneyTest() {
        var userRequest = AdminSteps.createUser();

        var sender = new ValidatedCrudRequester<CreateAccountResponse>(
                RequestSpecs.authAsUser(userRequest.getUsername(), userRequest.getPassword()),
                Endpoint.ACCOUNTS,
                ResponseSpecs.entityWasCreated())
                .post();

        var receiver = new ValidatedCrudRequester<CreateAccountResponse>(
                RequestSpecs.authAsUser(userRequest.getUsername(), userRequest.getPassword()),
                Endpoint.ACCOUNTS,
                ResponseSpecs.entityWasCreated())
                .post();

        double depositAmount = 100.00;
        double transferAmount = 50.00;

        var depositRequest = DepositRequest.builder()
                .id(sender.getId())
                .balance(depositAmount)
                .build();

        new ValidatedCrudRequester<DepositResponse>(
                RequestSpecs.authAsUser(userRequest.getUsername(), userRequest.getPassword()),
                Endpoint.DEPOSIT,
                ResponseSpecs.requestReturnsOK())
                .post(depositRequest);

        var transferRequest = TransferRequest.builder()
                .senderAccountId(sender.getId())
                .receiverAccountId(receiver.getId())
                .amount(transferAmount)
                .build();

        var transferResponse = new ValidatedCrudRequester<TransferResponse>(
                RequestSpecs.authAsUser(userRequest.getUsername(), userRequest.getPassword()),
                Endpoint.TRANSFER,
                ResponseSpecs.requestReturnsOK())
                .post(transferRequest);

        softly.assertThat(transferResponse.getAmount()).isEqualTo(transferAmount);
    }
}