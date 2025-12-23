package io.zhc1.tag;

import org.springframework.stereotype.Service;

import javax.annotation.PostConstruct;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 标签业务类
 */
@Service
public class TagService {
    private final TagRepository tagRepository;

    //函数注入TagRepository
    public TagService(TagRepository tagRepository) {
        this.tagRepository = tagRepository;
    }

    /**
     * @PostConstruct 标注的方法会在spring容器启动并且初始化好该 Service 后自动执行
     * 作用：在程序启动时，自动往 H2 数据库中塞入一些基础数据
     */
    @PostConstruct
    public void initData(){
        //先检查一下数据库是不是空的 避免每次重复插入 (虽然 H2 内存模式重启会清空)
        if(tagRepository.count() == 0){
            List<String> names = Arrays.asList("java","spring","realworld","docker","jpa");
            names.forEach(name -> tagRepository.save(Tag.of(name)));
            System.out.println("已经向 H2数据库初始化5个标签数据");
        }
    }



    /**
     * 获取所有标签的模拟方法
     */
    public List<Tag> findAllTags(){
      return tagRepository.findAll();
    }
}
