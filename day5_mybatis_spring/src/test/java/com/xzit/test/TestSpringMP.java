package com.xzit.test;
import com.xzit.entity.Teacher;
import com.xzit.mapper.TeacherMapper;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;
import javax.annotation.Resource;
import java.util.List;

/**
 * @author Kieran_Chase
 * @project mybatis_plus
 * @date 2025/11/17
 */
@RunWith(SpringJUnit4ClassRunner.class)
@ContextConfiguration("classpath:applicationContext.xml")
public class TestSpringMP {
    @Resource
    private TeacherMapper mapper;
    @Test
    public void testList(){
        List<Teacher> list=mapper.selectList(null);
        list.forEach(System.out::println);
    }
}