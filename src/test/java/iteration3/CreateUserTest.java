package iteration3;

import iteration3.generators.RandomModelGenerator;
import iteration3.models.CreateUserRequest;
import iteration3.models.CreateUserResponse;
import iteration3.skeleton.Endpoint;
import iteration3.skeleton.requesters.ValidatedCrudRequester;
import iteration3.specs.RequestSpecs;
import iteration3.specs.ResponseSpecs;
import org.junit.jupiter.api.Test;

public class CreateUserTest extends BaseTest {

    @Test
    public void adminCanCreateUserWithCorrectData() {
        CreateUserRequest createUserRequest =
                RandomModelGenerator.generate(CreateUserRequest.class);

        CreateUserResponse createUserResponse = new ValidatedCrudRequester<CreateUserResponse>(
                RequestSpecs.adminSpec(),
                Endpoint.ADMIN_USER,
                ResponseSpecs.entityWasCreated())
                .post(createUserRequest);

        softly.assertThat(createUserResponse.getUsername()).isEqualTo(createUserRequest.getUsername());
        softly.assertThat(createUserResponse.getRole()).isEqualTo(createUserRequest.getRole());
    }
}