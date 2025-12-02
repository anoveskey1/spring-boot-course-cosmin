package spring.course.services;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import spring.course.data.UserEntity;
import spring.course.data.UserRepository;
import spring.course.mappers.EntityMapper;
import spring.course.model.UserModel;

import java.util.HashMap;
import java.util.Map;

@Service
@Qualifier("primary")
public class UserServiceImpl implements UserService {
    private final Map<String, UserModel> userMap = new HashMap<>();
    private final TimeService timeService;
    private UserRepository userRepository;
    private EntityMapper<UserEntity, UserModel> entityMapper;

    public UserServiceImpl(
            TimeService timeService,
            UserRepository userRepository,
            EntityMapper<UserEntity, UserModel> entityMapper
    ) {
        this.timeService = timeService;
        userMap.put("John", new UserModel("John", "Doe", 12345));
        userMap.put("Jane", new UserModel("Jane", "Doe", 67890));
    }

    public UserModel getUser(String userName) {
        return entityMapper.map(userRepository.findByFirstName(userName));
        // return userMap.get(userName);
    }

    public void addUser(UserModel user) {
        user.setCreationTime(timeService.getCurrentTime("Detroit"));
        userRepository.save(entityMapper.reverseMap(user));
        // userMap.put(user.getFirstName(), user);
    }

    public void deleteUser(String userName) {
        userRepository.deleteByFirstName(userName);
        // userMap.remove(userName);
    }
}
