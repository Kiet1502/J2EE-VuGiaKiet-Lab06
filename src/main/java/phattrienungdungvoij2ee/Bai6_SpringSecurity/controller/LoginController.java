package phattrienungdungvoij2ee.Bai6_SpringSecurity.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import phattrienungdungvoij2ee.Bai6_SpringSecurity.model.Account;
import phattrienungdungvoij2ee.Bai6_SpringSecurity.model.Role;
import phattrienungdungvoij2ee.Bai6_SpringSecurity.repository.AccountRepository;
import phattrienungdungvoij2ee.Bai6_SpringSecurity.repository.RoleRepository;

import java.util.Collections;
import java.util.HashSet;

@Controller
public class LoginController {

    @Autowired
    private AccountRepository accountRepo;

    @Autowired
    private RoleRepository roleRepo;

    // Hiển thị trang đăng nhập
    @GetMapping("/login")
    public String login() {
        return "login"; // Trả về file login.html
    }

    // Hiển thị trang đăng ký
    @GetMapping("/register")
    public String register() {
        return "register"; // Trả về file register.html
    }

    // Xử lý logic khi người dùng bấm nút Đăng ký trên web
    @PostMapping("/register")
    public String processRegister(@RequestParam String username,
                                  @RequestParam String password,
                                  @RequestParam String role) { // Nhận thêm biến role từ thẻ <select>

        Account acc = new Account();
        acc.setLoginName(username);
        acc.setPassword(password);

        // Tìm quyền trong Database theo đúng cái người dùng vừa chọn (ROLE_USER hoặc ROLE_ADMIN)
        Role selectedRole = roleRepo.findByName(role);

        // Nếu tìm thấy quyền đó, gán nó cho tài khoản mới
        if(selectedRole != null) {
            acc.setRoles(new HashSet<>(Collections.singletonList(selectedRole)));
        }

        // Lưu tài khoản xuống Database
        accountRepo.save(acc);

        // Chuyển hướng về trang đăng nhập kèm thông báo thành công
        return "redirect:/login?success";
    }
}