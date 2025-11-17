package com.xzit.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author Kieran_Chase
 * @project mybatis_plus
 * @date 2025/11/17
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Teacher {
    private int id;
    private String teacherName;
    private String gender;
    private int age;
}
