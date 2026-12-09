package ru.kata.spring.boot_security.demo.controller;



import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import ru.kata.spring.boot_security.demo.entity.User;
import ru.kata.spring.boot_security.demo.service.RoleService;
import ru.kata.spring.boot_security.demo.service.UserService;

import java.security.Principal;

@Controller
public class UserController {

    private final UserService userService;
    private final RoleService roleService;


    public UserController(UserService userService, RoleService roleService) {
        this.userService = userService;
        this.roleService = roleService;
    }

    @GetMapping("/admin")
    public String getAllUsers(Model model) {
        model.addAttribute("users", userService.getAllUsers());
        model.addAttribute("user",new User());

        return "users";
    }

    @GetMapping("/admin/add")
    public String addUserForm(Model model) {
        model.addAttribute("user", new User());
        model.addAttribute("allRoles",roleService.findAll());
        return "user-form";
    }

    @PostMapping("/admin/save")
    public String createUser(@ModelAttribute User user) {
        userService.createUser(user);
        return "redirect:/admin";
    }

    @GetMapping("/admin/edit")
    public String editUserForm(@RequestParam("id") Long id,
                               Model model) {
        User user = userService.getUser(id);

        if (user == null) {
            return "redirect:/users";
        }

        model.addAttribute("user", user);
        return "user-form";
    }

    @PostMapping("/admin/update")
    public String update(@RequestParam Long id, @ModelAttribute User user) {
        user.setId(id);
        userService.updateUser(user);
        return "redirect:/users";
    }

    @PostMapping("/admin/delete")
    public String deleteUser(@RequestParam Long id) {
        userService.deleteUser(id);
        return "redirect:/users";
    }

    @GetMapping
    public String getUserPage(Principal principal , Model model) {
        User user = userService.findByEmail(principal.getName()).orElseThrow();

        model.addAttribute("user",user);

        return "user";
    }
}
