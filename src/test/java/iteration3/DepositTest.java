package iteration3;

import iteration3.models.CreateAccountResponse;
import iteration3.models.DepositRequest;
import iteration3.models.DepositResponse;
import iteration3.skeleton.Endpoint;
import iteration3.skeleton.requesters.ValidatedCrudRequester;
import iteration3.specs.RequestSpecs;
import iteration3.specs.ResponseSpecs;
import iteration3.steps.AdminSteps;
import org.junit.jupiter.api.Test;

public class DepositTest extends BaseTest {

    @Test
    public void userCanDepositMoneyTest() {
        var userRequest = AdminSteps.createUser();

        var accountResponse = new ValidatedCrudRequester<CreateAccountResponse>(
                RequestSpecs.authAsUser(userRequest.getUsername(), userRequest.getPassword()),
                Endpoint.ACCOUNTS,
                ResponseSpecs.entityWasCreated())
                .post(null);

        double amount = 100.50;

        var depositRequest = DepositRequest.builder()
                .id(accountResponse.getId())
                .balance(amount)
                .build();

        var depositResponse = new ValidatedCrudRequester<DepositResponse>(
                RequestSpecs.authAsUser(userRequest.getUsername(), userRequest.getPassword()),
                Endpoint.DEPOSIT,
                ResponseSpecs.requestReturnsOK())
                .post(depositRequest);

        softly.assertThat(depositResponse.getBalance()).isEqualTo(amount);
    }
}