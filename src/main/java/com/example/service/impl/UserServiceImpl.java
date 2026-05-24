package com.example.service.impl;

import com.example.dto.UserDto;
import com.example.entity.User;
import com.example.exception.UserNotFoundException;
import com.example.repository.UserRepository;
import com.example.service.UserService;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final ModelMapper modelMapper;

    @Override
    public UserDto saveUser(UserDto userDto) {
        User user=modelMapper.map(userDto,User.class);
        User saved= userRepository.save(user);
        return modelMapper.map(saved,UserDto.class);
    }

    @Override
    public List<UserDto> getAllUsers() {
        return userRepository.findAll()
                .stream()
                .map(r->modelMapper.map(r,UserDto.class))
                .toList();
    }

    @Override
    public UserDto getUserById(Long id) {
        User u= userRepository.findById(id).orElseThrow(()->new UserNotFoundException("user not found"));
        return modelMapper.map(u,UserDto.class);
    }

    @Override
    public UserDto updateUser(Long id, UserDto userDto) {
        User u= userRepository.findById(id).orElseThrow(()->new UserNotFoundException("user not found"));
        u.setFull_name(userDto.getFull_name());
        u.setEmail(userDto.getEmail());
        u.setPhone(userDto.getPhone());
        u.setAge(userDto.getAge());
        u.getAddress().setCity(userDto.getAddressDto().getCity());
        u.getAddress().setCity(userDto.getAddressDto().getState());
        u.getAddress().setPinCode(userDto.getAddressDto().getPin_code());

        User saved= userRepository.save(u);
        return modelMapper.map(saved, UserDto.class);
    }

    @Override
    public String deleteUser(Long id) {
        User u= userRepository.findById(id).orElseThrow(()->new UserNotFoundException("user not found"));
        userRepository.delete(u);
        return "user deleted with id: "+id;
    }
}
