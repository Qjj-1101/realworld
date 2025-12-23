package io.zhc1.tag;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * 标签 API 控制器
 */
@RestController
public class TagController {

    private final TagService tagService;

    //构造函数注入 spring会自动把TagService实例传入进来
    public TagController(TagService tagService) {
        this.tagService = tagService;
    }

    /**
     * 对应Realworld规范的接口: GET /api/tags
     */
    @GetMapping("/api/tags")
    public List<Tag> getTags(){
        //调用Service层数据
        return tagService.findAllTags();

    }
}
