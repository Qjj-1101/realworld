package io.zhc1.user;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


import javax.transaction.Transactional;

@Service
public class UserService {

    private final UserRepository userRepository;

    //使用标准的BCrypt算法
    private final PasswordEncoder passwordEncoder =new BCryptPasswordEncoder();

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    /**
     * 实现realworld注册逻辑
     */
    @Transactional
    public User register(String username, String email, String password){
        //1.验证邮箱唯一性
        if(userRepository.findByEmail(email).isPresent()){
            throw new RuntimeException("Email already exists");
        }

        //2.验证用户名唯一性
        if(userRepository.findByUsername(username).isPresent()){
            throw new RuntimeException("username already exists");
        }

        //3.加密密码 不能在数据库存明文
        String encodePassword =passwordEncoder.encode(password);

        //4.创建用户实体并且保存
        User user = User.of(username, email, encodePassword);
        return userRepository.save(user);
    }


    public User login(String email,String password) {
        User user = userRepository.findByEmail(email).orElseThrow(() -> new RuntimeException("用户不存在"));

        //使用passwordEncoder 比较明文和密文
        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new RuntimeException("密码错误");
        }
        return user;
    }

}
