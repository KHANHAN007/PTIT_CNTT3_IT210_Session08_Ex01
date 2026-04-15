package com.session05.ex01.controller;

import com.session05.ex01.model.dto.AddressDto;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("address")
public class UserController {
    @GetMapping("/form")
    public String showForm(Model model){
        model.addAttribute("address", new AddressDto());
        return "address-form";
    }

    @PostMapping("/submit")
    public String submit(@Valid @ModelAttribute("address") AddressDto address, BindingResult result, Model model){
        if(result.hasErrors()){

            return "address-form";
        }
        model.addAttribute("message", "Địa chỉ đã được lưu thành công!");
        return "address-success";
    }
}
