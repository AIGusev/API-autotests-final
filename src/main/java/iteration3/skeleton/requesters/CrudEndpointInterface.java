package iteration3.skeleton.requesters;

import iteration3.models.BaseModel;

public interface CrudEndpointInterface {
    Object post(BaseModel model);
}