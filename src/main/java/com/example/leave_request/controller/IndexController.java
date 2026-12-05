package com.example.leave_request.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import com.example.leave_request.repository.LeaveRequestsRepository;


@Controller 
public class IndexController {
    
    final LeaveRequestsRepository requestsRepository;


    IndexController(LeaveRequestsRepository requestsRepository) {
        this.requestsRepository = requestsRepository;
    }


    /*
     * 初期画面
     * @return "redirect:/login" ログイン画面へリダイレクト
     */
    @RequestMapping(path="/", method = RequestMethod.GET)
    public String index(){
        return "redirect:/login";
    }

    //ログイン時のPOSTパスを追加必要あり。
    /*
     * ログイン画面
     * @return "index"　初期表示(index)を表示
     */
    @RequestMapping(path="/login", method = RequestMethod.GET)
    public String login(){
        return "index";
    }

    /*
     * 一覧画面_表示(GET)
     * @return "list"
     */
    @RequestMapping(path="/list", method = RequestMethod.GET)
    public String getList(Model model){
        model.addAttribute("requests", requestsRepository.findAll());
        var list = requestsRepository.findAll();

        System.out.println("件数=" + list.size());

        list.forEach(System.out::println);
        return "list";
    }

    /*
     * 登録画面_表示(GET)
     * @return "register"
     */
    @RequestMapping(path="/register", method = RequestMethod.GET)
    public String getRegister(){
        return "register";
    }

    /*
     * 登録処理(POST)
     * @return "register"
     */
    @RequestMapping(path="/register", method = RequestMethod.POST)
    public String postRegister(){
        return "register";
    }
}
