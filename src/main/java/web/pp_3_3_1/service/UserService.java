package web.pp_3_3_1.service;

import web.pp_3_3_1.model.User;
import java.util.List;

public interface UserService {
    List<User> getAll();
    User getById(Long id);
    void create(User user);
    void update(User user);
    void delete(Long id);
}
