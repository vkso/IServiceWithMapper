package service;

import com.baomidou.mybatisplus.extension.service.IService;
import entity.User;

import java.util.List;

public interface IUserService extends IService<User> {

    // 业务层方法示例
    List<User> getActiveUsers();

    List<User> searchUserByKeyword(String keyword);
}
