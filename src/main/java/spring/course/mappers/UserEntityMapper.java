package spring.course.mappers;

import org.springframework.stereotype.Component;
import spring.course.data.UserEntity;
import spring.course.model.UserModel;

@Component
public class UserEntityMapper implements EntityMapper<UserEntity, UserModel> {
    @Override
    public UserModel map(UserEntity entity) {
        UserModel model = new UserModel();
        model.setFirstName(entity.getFirstName());
        model.setLastName(entity.getLastName());
        model.setMembershipId(entity.getMembershipId());
        model.setCreationTime(entity.getCreationTime());

        return model;
    }

    @Override
    public UserEntity reverseMap(UserModel model) {
        UserEntity entity = new UserEntity();
        entity.setFirstName(model.getFirstName());
        entity.setLastName(model.getLastName());
        entity.setMembershipId(model.getMembershipId());
        entity.setCreationTime(model.getCreationTime());

        return entity;
    }
}
