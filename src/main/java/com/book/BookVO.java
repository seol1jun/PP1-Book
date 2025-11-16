package com.book;

import lombok.Getter;
import lombok.Setter;

import java.util.Date;


//VO는 DTO 역할을 함. 데이터베이스 테이블과 1:1로 매칭되는 데이터 객체. DB에서 데이터를 가져오거나, 컨트롤러에서 화면(JSP)에 데이터를 보낼 때 사용
@Getter @Setter
public class BookVO { //책정보 
    private int seq;
    private String title;
    private String writer;
    private String category;
    private String publisher;
    private Date regdate;
    private Date retdate;
    private String rentok;
    private int isbn;
}
