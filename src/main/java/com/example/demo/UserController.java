package com.example.demo;

import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.concurrent.TimeUnit;

/**
 * @author Zhang Junlong
 * @date 2025/8/5
 * @description
 */
@RequiredArgsConstructor
@RestController
@RequestMapping("user")
public class UserController {

    private final UserMapper userMapper;

    private final RedisTemplate redisTemplate;

    @PostMapping("insert")
    public Result insert(@RequestBody User user) {
        return Result.ok(userMapper.insert(user));
    }

    @DeleteMapping("del/{id}")
    public Result del(@PathVariable Integer id) {
        userMapper.deleteById(id);
        return new Result();
    }

    @PostMapping("update")
    public Result update(@RequestBody User user) {
        userMapper.updateById(user);
        return new Result();
    }

    @Transactional(rollbackFor = Exception.class)
    @PostMapping("list")
    public Result list(){
        userMapper.selectList(Wrappers.<User>lambdaQuery().select(User::getId, User::getName).orderByAsc(User::getId));
        return new Result();
    }

    @PostMapping("redis")
    public Result redis(){
        redisTemplate.opsForValue().set("hello","world");
        redisTemplate.expire("hello",5, TimeUnit.MINUTES);
        redisTemplate.opsForValue().get("hello");
        redisTemplate.delete("hello");
        return Result.ok(null);
    }

}
