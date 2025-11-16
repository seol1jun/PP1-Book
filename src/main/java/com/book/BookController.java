package com.book;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

@Controller
@RequestMapping("/book")
public class BookController {
    @Autowired
    BookDAO bookDAO;

    //목록보기
    @RequestMapping(value="/list", method= RequestMethod.GET)
    public String booklist(Model model){
        System.out.println("hello");
        model.addAttribute("list", bookDAO.getBookList());
        return "posts";
    }

    @RequestMapping(value="/add", method = RequestMethod.GET)
    public String addPost(){
        return "addform";
    }

    @RequestMapping(value="/addok", method = RequestMethod.POST)
    public String addPostOK(BookVO vo){
        int i = bookDAO.insertBook(vo);
        if(i==0)
            System.out.println("데이터 추가 실패");
        else
            System.out.println("데이터 추가 성공!!!");
        return "redirect:list";
    }

    @RequestMapping(value="/editpost/{id}", method = RequestMethod.GET)
    public String editPost(@PathVariable("id") int id, Model model){
        BookVO bookVO = bookDAO.getBook(id);
        model.addAttribute("bookVO", bookVO);
        return "editform";
    }

    @RequestMapping(value="/editok", method = RequestMethod.POST)
    public String editPostOk(BookVO vo){
        int i = bookDAO.updateBook(vo);
        if(i==0)
            System.out.println("데이터 수정 실패");
        else
            System.out.println("데이터 수정 성공!!!");
        return "redirect:list";
    }

    @RequestMapping(value="/delete/{id}", method=RequestMethod.GET)
    public String deletePostOk(@PathVariable("id")int id){
        int i = bookDAO.deleteBook(id);
        if(i==0)
            System.out.println("데이터 삭제 실패");
        else
            System.out.println("데이터 삭제 성공!!!");
        return "redirect:../list";
    }

    @RequestMapping(value="/view/{id}", method = RequestMethod.GET)
    public String viewPost(@PathVariable("id") int id, Model model) {
        BookDAO boardDAO = new BookDAO();
        BookVO bookVO = bookDAO.getBook(id);
        model.addAttribute("selectedPost", bookVO);
        return "view";
    }
}

/*
VO → 데이터 구조

DAO → DB 접근

Service → 비즈니스 로직

Controller → 요청/응답 처리

Interceptor → 공통 처리(로그인 여부 체크 등)

    <전체 동작 예시>

        사용자가 브라우저에서 /login 요청
        → LoginController 실행
        → UserDAO.login() 호출해서 DB에서 사용자 확인
        → 성공 시 HttpSession에 사용자 정보 저장.

        사용자가 /book/list 요청
        → LoginInterceptor가 먼저 실행되어 세션에 사용자 있는지 확인
        → 있으면 BookController.list() 실행
        → BookDAO.getBooks() 호출해서 DB에서 책 데이터 가져오기
        → 결과를 Model에 담아서 list.jsp로 전달
        → JSP에서 사용자에게 책 목록 보여줌.
 */