package com.qrx.admin.controller;

import com.qrx.admin.model.dto.LoginDTO;
import com.qrx.admin.model.vo.LoginVO;
import com.qrx.admin.service.AuthService;
import com.qrx.common.model.vo.Response;
import javax.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@CrossOrigin
public class AuthController {

    private static final Logger logger = LogManager.getLogger(AuthController.class);

    private final AuthService authService;

    @PostMapping("/login")
    public Response<LoginVO> login(@Valid @RequestBody LoginDTO loginDTO) {
        logger.info("用户登录请求: {}", loginDTO.getUsername());
        LoginVO loginVO = authService.login(loginDTO);
        return Response.success("登录成功", loginVO);
    }

    @PostMapping("/refresh")
    public Response<LoginVO> refreshToken(@RequestParam String token) {
        logger.info("刷新 token 请求");
        LoginVO loginVO = authService.refreshToken(token);
        return Response.success(loginVO);
    }

    @PostMapping("/logout")
    public Response<Void> logout(@RequestParam String token) {
        logger.info("用户登出请求");
        authService.logout(token);
        return Response.success("登出成功");
    }
}
