package iteration3.steps;

import iteration3.generators.RandomModelGenerator;
import iteration3.models.CreateUserRequest;
import iteration3.models.CreateUserResponse;
import iteration3.skeleton.Endpoint;
import iteration3.skeleton.requesters.ValidatedCrudRequester;
import iteration3.specs.RequestSpecs;
import iteration3.specs.ResponseSpecs;

public class AdminSteps {
    public static CreateUserRequest createUser() {
        CreateUserRequest userRequest =
                RandomModelGenerator.generate(CreateUserRequest.class);

        new ValidatedCrudRequester<CreateUserResponse>(
                RequestSpecs.adminSpec(),
                Endpoint.ADMIN_USER,
                ResponseSpecs.entityWasCreated())
                .post(userRequest);

        return userRequest;
    }
}