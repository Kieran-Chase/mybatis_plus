package com.xzit.test;

import com.baomidou.mybatisplus.core.MybatisSqlSessionFactoryBuilder;
import com.xzit.entity.Teacher;
import com.xzit.mapper.TeacherMapper;
import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;

import javax.annotation.Resource;
import java.io.IOException;
import java.util.List;

/**
 * @author Kieran_Chase
 * @project mybatis_plus
 * @date 2025/11/17
 */
public class TestMybatis {
    public static void main(String[] args) throws IOException {
        SqlSessionFactoryBuilder builder=new MybatisSqlSessionFactoryBuilder();
        SqlSessionFactory factory=builder.build(Resources.getResourceAsStream("SqlMapConfig.xml"));
        SqlSession session = factory.openSession();
        TeacherMapper mapper = session.getMapper(TeacherMapper.class);

        Teacher teacher =new Teacher(100,"teacherZhang","man",33);
        mapper.insert(teacher);
        //查找方法
        /*List<Teacher> List = mapper.selectList(null);
        List.forEach(System.out::println);*/
        session.commit();
        session.close();
    }
}
