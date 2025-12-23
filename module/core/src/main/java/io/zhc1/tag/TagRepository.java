package io.zhc1.tag;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TagRepository extends JpaRepository<Tag,String> {

    //继承JpaRepository就不用手动写 SQL 了
    //它自带sava(),findAll(),findById()等常用功能


}
