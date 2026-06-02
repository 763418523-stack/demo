package com.example.demo.mapper;

import com.example.demo.entity.Student;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Result;
import org.apache.ibatis.annotations.ResultMap;
import org.apache.ibatis.annotations.Results;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

@Mapper
public interface StudentMapper {

    @Results(id = "studentResultMap", value = {
            @Result(property = "className", column = "class_name")
    })
    @Select("select id, name, age, gender, class_name from student order by id")
    List<Student> findAll();

    @ResultMap("studentResultMap")
    @Select("select id, name, age, gender, class_name from student where id = #{id}")
    Student findById(Long id);

    @Insert("insert into student(name, age, gender, class_name) values(#{name}, #{age}, #{gender}, #{className})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(Student student);

    @Update("update student set name = #{name}, age = #{age}, gender = #{gender}, class_name = #{className} where id = #{id}")
    int update(Student student);

    @Delete("delete from student where id = #{id}")
    int deleteById(Long id);
}
