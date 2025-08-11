package service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import entity.User;
import mapper.UserMapper;
import org.springframework.stereotype.Service;
import service.IUserService;

import java.util.List;

@Service
public class IUserServiceImpl extends ServiceImpl<UserMapper, User> implements IUserService {
    @Override
    public List<User> getActiveUsers() {
        return baseMapper.selectByStatus(1);
    }

    @Override
    public List<User> searchUserByKeyword(String keyword) {
        return baseMapper.selectByKeyword(keyword);
    }
}
