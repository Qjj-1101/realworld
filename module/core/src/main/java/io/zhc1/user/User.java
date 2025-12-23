package io.zhc1.user;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import java.util.UUID;

@Entity //高速数据库这是一个实体类
@Table(name = "users") //对应数据库表名
@Getter  //自动生成 GET方法
@NoArgsConstructor //自动生成无参构造
@AllArgsConstructor //自动生成全参构造函数
public class User {
    @Id
    private String id;
    private String email;
    private String password;  //之后会储存加密的密文
    private String username;
    private String bio;
    private String image;

    /**
     * 静态工厂方法：用于注册新用户
     */

    public static User of(String username,String email,String password){
        return  new User(UUID.randomUUID().toString(),email,password,username,"","");
    }

}
