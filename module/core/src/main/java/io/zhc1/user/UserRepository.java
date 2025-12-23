package io.zhc1.user;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User,String> {
    //规范要求： 通过邮箱查找用户，用于登陆和注册校验
    Optional<User>  findByEmail(String email);

    //规范要求： 通过用户名查找用户，用于注册校验
    Optional<User> findByUsername(String username);
}
