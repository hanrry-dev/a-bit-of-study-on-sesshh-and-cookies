
package br.unit.sessao_cookies.controller;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final String SENHA_CORRETA = "123456";

    @PostMapping("/login")
    public String login(
            @RequestParam String email,
            @RequestParam String senha,
            HttpServletRequest request,
            HttpServletResponse response) {

        if (!senha.equals(SENHA_CORRETA)) {
            return "Senha incorreta!";
        }

        // Criando sessão
        HttpSession session = request.getSession(true);

        // Salvando email na sessão
        session.setAttribute("email", email);

        // Criando cookie
        Cookie cookie = new Cookie("email", email);
        cookie.setPath("/");
        cookie.setMaxAge(3600);

        // Enviando cookie
        response.addCookie(cookie);

        return "Login realizado com sucesso!";
    }

    @PostMapping("/logout")
    public String logout(
            HttpServletRequest request,
            HttpServletResponse response) {

        // Recuperando sessão sem criar outra
        HttpSession session = request.getSession(false);

        // Invalidando sessão
        if (session != null) {
            session.invalidate();
        }

        // Apagando cookie
        Cookie cookie = new Cookie("email", "");
        cookie.setPath("/");
        cookie.setMaxAge(0);

        response.addCookie(cookie);

        return "Logout realizado com sucesso!";
    }
}
