package com.xzit.entity;

import lombok.Data;

/**
 * @author Kieran_Chase
 * @project mybatis_plus
 * @date 2025/11/17
 */
@Data
public class Teacher {
    private Integer id;
    private String teacherName;
    private String gender;
    private Integer age;
}
