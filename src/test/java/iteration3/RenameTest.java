package iteration3;

import iteration3.models.RenameRequest;
import iteration3.models.RenameResponse;
import iteration3.skeleton.Endpoint;
import iteration3.skeleton.requesters.ValidatedCrudRequester;
import iteration3.specs.RequestSpecs;
import iteration3.specs.ResponseSpecs;
import iteration3.steps.AdminSteps;
import org.junit.jupiter.api.Test;

public class RenameTest extends BaseTest {

    @Test
    public void userCanRenameTest() {
        var userRequest = AdminSteps.createUser();

        String newName = "Artem Gusev";

        var renameRequest = RenameRequest.builder()
                .name(newName)
                .build();

        var renameResponse = new ValidatedCrudRequester<RenameResponse>(
                RequestSpecs.authAsUser(userRequest.getUsername(), userRequest.getPassword()),
                Endpoint.RENAME,
                ResponseSpecs.requestReturnsOK())
                .put(renameRequest);

        softly.assertThat(renameResponse.getCustomer().getName()).isEqualTo(newName);

        var profileResponse = new ValidatedCrudRequester<RenameResponse>(
                RequestSpecs.authAsUser(userRequest.getUsername(), userRequest.getPassword()),
                Endpoint.RENAME,
                ResponseSpecs.requestReturnsOK())
                .get();

        softly.assertThat(profileResponse.getName()).isEqualTo(newName);
    }
}