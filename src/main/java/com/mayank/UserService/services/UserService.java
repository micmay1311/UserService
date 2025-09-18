package com.mayank.UserService.services;

import com.mayank.UserService.exceptions.InvalidCredentialException;
import com.mayank.UserService.exceptions.UserAlreadyExistsException;
import com.mayank.UserService.models.Token;
import com.mayank.UserService.models.User;
import com.mayank.UserService.repos.TokenRepo;
import com.mayank.UserService.repos.UserRepo;
import org.apache.commons.lang3.RandomStringUtils;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.Optional;
import java.util.random.RandomGenerator;

@Service
public class UserService {

    private UserRepo userRepo;
    private BCryptPasswordEncoder bCryptPasswordEncoder;
    private TokenRepo tokenRepo;

    public UserService(UserRepo userRepo,
                       BCryptPasswordEncoder bCryptPasswordEncoder,
                       TokenRepo tokenRepo) {
        this.userRepo = userRepo;
        this.bCryptPasswordEncoder = bCryptPasswordEncoder;
        this.tokenRepo = tokenRepo;
    }

    public User addUser(String name, String email, String password) throws UserAlreadyExistsException {

        Optional<User> optionalUser = userRepo.findByEmail(email);
        if (optionalUser.isEmpty()) {
            throw new UserAlreadyExistsException("User with given Email already exists.");
        }

        User user = new User();
        user.setEmail(email);
        user.setName(name);
        user.setHashedPassword(bCryptPasswordEncoder.encode(password));

        return userRepo.save(user);
    }

    public Token login(String email, String password) throws InvalidCredentialException {
        Optional<User> optionalUser = userRepo.findByEmail(email);
        if (optionalUser.isEmpty()) {
            throw new UsernameNotFoundException("User with email does not exist.");
        }
        User user = optionalUser.get();
        if (!bCryptPasswordEncoder.matches(password, user.getHashedPassword())) {
            throw new InvalidCredentialException("Invalid credentials.");
        }

        Token token = generateToken(user);
        return tokenRepo.save(token);
    }

    private Token generateToken(User user) {
        Token token = new Token();

        token.setUser(user);
        token.setValue(RandomStringUtils.randomAlphabetic(10));
        token.setCreatedAt(System.currentTimeMillis());
        token.setExpiryAt(System.currentTimeMillis() + 600000);
        return token;
    }

    public Boolean validateToken(String token) {
        Optional<Token> optionalToken = tokenRepo.findByValueAndExpiryAtGreaterThan(token, System.currentTimeMillis());
        if (optionalToken.isEmpty()) {
            return false;
        }

        Token savedToken = optionalToken.get();

        return !savedToken.isDeleted();
    }
}
