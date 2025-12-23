package io.zhc1.tag;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import java.util.UUID;

/**
 * Tag领域模型
 * 使用Lombok 注解来消除冗长的Getter和构造函数
 */
@Entity  //告诉spring这是一个数据库实体
@Table(name = "tags")
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class Tag {
    @Id  //标记为主键
    private String id;
    private String name;

    /**
     * 静态工厂方法 ：创建一个新标签
     * @param name 标签名称
     * @return 带有随机 UUID 的Tag对象
     */

    public static Tag of(String name){
        //返回一个随机id和 自定义name
        return  new Tag(UUID.randomUUID().toString(),name);
    }

}
