package com.qrx.admin.service;

import com.qrx.admin.model.dto.LoginDTO;
import com.qrx.admin.model.vo.LoginVO;
import com.qrx.common.exception.BusinessException;
import lombok.RequiredArgsConstructor;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.stereotype.Service;

import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AuthService {

    private static final Logger logger = LogManager.getLogger(AuthService.class);

    private static final Map<String, String> USER_TOKENS = new HashMap<>();

    public LoginVO login(LoginDTO loginDTO) {
        logger.info("处理登录请求，用户名: {}", loginDTO.getUsername());

        // 模拟验证用户
        if ("admin".equals(loginDTO.getUsername()) && "admin123".equals(loginDTO.getPassword())) {
            String token = generateToken();
            Calendar calendar = Calendar.getInstance();
            calendar.add(Calendar.HOUR, 24);
            Date expireTime = calendar.getTime();

            LoginVO loginVO = new LoginVO();
            loginVO.setToken(token);
            loginVO.setUsername(loginDTO.getUsername());
            loginVO.setNickname("管理员");
            loginVO.setExpireTime(expireTime);

            USER_TOKENS.put(token, loginDTO.getUsername());
            logger.info("用户登录成功，token: {}", token);

            return loginVO;
        }

        throw new BusinessException("用户名或密码错误");
    }

    public LoginVO refreshToken(String token) {
        if (token == null || token.trim().isEmpty()) {
            throw new BusinessException("token不能为空");
        }

        String username = USER_TOKENS.get(token);
        if (username == null) {
            throw new BusinessException("token无效或已过期");
        }

        String newToken = generateToken();
        Calendar calendar = Calendar.getInstance();
        calendar.add(Calendar.HOUR, 24);
        Date expireTime = calendar.getTime();

        USER_TOKENS.remove(token);
        USER_TOKENS.put(newToken, username);

        LoginVO loginVO = new LoginVO();
        loginVO.setToken(newToken);
        loginVO.setUsername(username);
        loginVO.setNickname("管理员");
        loginVO.setExpireTime(expireTime);

        return loginVO;
    }

    public void logout(String token) {
        if (token != null && !token.trim().isEmpty()) {
            USER_TOKENS.remove(token);
            logger.info("用户登出成功");
        }
    }

    private String generateToken() {
        return "token_" + UUID.randomUUID().toString().replace("-", "");
    }
}
