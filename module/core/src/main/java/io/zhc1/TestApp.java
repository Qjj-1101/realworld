package io.zhc1;

import io.zhc1.tag.Tag;

public class TestApp {
    public static void main(String[] args) {

        //1.使用静态工厂创建一个标签
        Tag tag =Tag.of("spring-boot-2.7");

        //2.打印验证
        System.out.println("=======================================");
        System.out.println("🚀 Realworld 核心模型测试");

        //3.注意：如果能成功调用.getname() 且不报错,说明Lombok已经生效
        System.out.println("标签名称："+tag.getName());
        System.out.println("标签ID:"+tag.getId());
        System.out.println("====================================");


    }
}
