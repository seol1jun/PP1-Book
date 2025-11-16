package com.book;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;

@Controller
@RequestMapping(value="/login")
public class LoginController {
    @Autowired
    UserServiceImpl service;

    @RequestMapping(value = "/login", method = RequestMethod.GET)
    public String login() {
        //하이
        return "login";
    }

    //로그인은 단순 조회가 아니라, 서버의 상태(Session)에 변화를 주는 작업이라서 POST를 사용해야 함.
    //get = 데이터조회,검색  ex) 검색,조회 Post = 데이터생성,변경 ex) 로그인,글쓰기,주문
    @RequestMapping(value = "/loginOk", method = RequestMethod.POST)
    public String loginCheck(HttpSession session, UserVO vo) {
        String returnURL = "";
        if (session.getAttribute("login") != null) {
            session.removeAttribute("login");
        }
        UserVO loginvo = service.getUser(vo);

        if (loginvo != null) { // 로그인성공
            System.out.println("로그인성공!");
            session.setAttribute("login", loginvo);
            returnURL = "redirect:/book/list";
        } else { // 로그인실패
            System.out.println("로그인실패!");
            returnURL = "redirect:/login/login";
        }
        return returnURL;
    }
    // 로그아웃하는부분
    @RequestMapping(value="/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login/login";
    }
}
    /*
@RequestMapping(value = "/loginOk", method = RequestMethod.POST)
public String loginCheck(@RequestParam("userid") String userid, @RequestParam("password") String password) {
    String returnURL = "";

    if (userid.equals("admin") && password.equals("1234")) { // 로그인성공
        UserVO.IsLogined = true;
        System.out.println("로그인성공!");
        returnURL = "redirect:/book/list";
    }
    else { // 로그인실패
        UserVO.IsLogined = false;
        System.out.println("로그인실패!");
        returnURL = "redirect:/login/login";
    }
    return returnURL;
}

}*/

