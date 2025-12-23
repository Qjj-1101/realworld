package io.zhc1.user;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
public class UserController {
    private final UserService userService;
    private final JwtService jwtService;

    public UserController(UserService userService, JwtService jwtService) {
        this.userService = userService;
        this.jwtService = jwtService;
    }

    /**
     * Realworld 规范注册接口: POST /api/users
     * 注意：规范要求接收一个嵌套的 "user" JSON 对象
     */
//    @PostMapping("/api/users")
//    public User register(@RequestBody Map<String,Map<String,String>> request){
//        //从JSON 中提取 user对象下的字段
//        Map<String,String> userData  = request.get("user");
//
//        return userService.register(userData.get("username"),userData.get("email"),userData.get("password"));
//    }

    @PostMapping("/api/users")
    public Map<String,Object> register(@RequestBody Map<String,Map<String,String>> request){
            Map<String,String> userData = request.get("user");
            User user =userService.register(userData.get("username"),userData.get("email"),userData.get("password"));

        // 注册成功后，直接生成 Token 并返回
             return makeUserResponse(user);
    }

    @PostMapping("/api/users/login")
    public Map<String,Object> login(@RequestBody Map<String,Map<String,String>> request){
        Map<String,String> userData = request.get("user");

        // 1. 这里需要你去 UserService 实现一个 login 校验逻辑 在service里面实现
        User user = userService.login(userData.get("email"),userData.get("password"));

        //2.登陆成功待会 Token 的用户信息
        return makeUserResponse(user);


    }

    // 封装符合 RealWorld 规范的返回格式
    private Map<String,Object> makeUserResponse(User user){
        Map<String,Object> userMap = new HashMap<>();
        userMap.put("email",user.getEmail());
        userMap.put("username",user.getUsername());
        userMap.put("bio",user.getBio());
        userMap.put("image",user.getImage());
        userMap.put("token",jwtService.generateToken(user));  //生成令牌

        Map<String,Object> response = new HashMap<>();
        response.put("user",userMap);
        return  response;

    }

}
