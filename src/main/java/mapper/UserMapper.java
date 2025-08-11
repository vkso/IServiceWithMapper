package mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import entity.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface UserMapper extends BaseMapper<User> {

    // 注解方式
    @Select("SELECT * FROM user WHERE status = #{status}")
    List<User> selectByStatus(@Param("status") Integer status);

    // XML配置方式
    List<User> selectByKeyword(@Param("keyword") String keyword);
}
