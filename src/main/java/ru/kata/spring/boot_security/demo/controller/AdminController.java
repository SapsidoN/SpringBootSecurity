package ru.kata.spring.boot_security.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import ru.kata.spring.boot_security.demo.entity.User;
import ru.kata.spring.boot_security.demo.service.RoleService;
import ru.kata.spring.boot_security.demo.service.UserService;

import java.util.List;

@Controller
public class AdminController {

    private final RoleService roleService;

    private final UserService userService;


    public AdminController(RoleService roleService, UserService userService) {
        this.roleService = roleService;
        this.userService = userService;
    }

    @GetMapping("/admin")
    public String getAllUsers(Model model) {
        model.addAttribute("users",userService.getAllUsers());
        model.addAttribute("user",new User());
        return "users";
    }

    @GetMapping("/admin/add")
    public String addUserForm(Model model) {
        model.addAttribute("user",new User());
        model.addAttribute("allRoles",roleService.findAll());
        return "user-form";
    }

    @PostMapping("/admin/save")
    public String createUser(@ModelAttribute User user, @RequestParam("roleIds") List<Long> rolesId) {
        userService.createUser(user,rolesId);
        return "redirect:/admin";

    }

    @GetMapping("/admin/edit")
    public String editUserForm (@RequestParam("id") Long id,
                                Model model) {
        User user = userService.getUser(id);

        if (user == null) {
            return "redirect:/admin";
        }

        model.addAttribute("user",user);
        return "user-form";
    }

    @PostMapping("/admin/update")
    public String update(@RequestParam("id") Long id,
                         @ModelAttribute User user){
        user.setId(id);
        userService.updateUser(user);

        return "redirect:/admin";
    }

    @PostMapping("/admin/delete")
    public String deleteUser(@RequestParam("id") Long id) {
        userService.deleteUser(id);

        return "redirect:/admin";
    }

}
