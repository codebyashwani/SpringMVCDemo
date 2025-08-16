package com.genie.SpringMVCdemo.controller;


import com.genie.SpringMVCdemo.dto.Book;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.ArrayList;
import java.util.List;

@Controller
public class BookController {


    private List<Book> bookList= new ArrayList<>();
    @GetMapping("/books")
    public String getBooks(Model model)
    {
        Book book1=new Book("Genie","Ashwani");
        bookList.add(book1);
        model.addAttribute("books",bookList);
        return "books";
    }


}
