package phattrienungdungvoij2ee.Bai6_SpringSecurity.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable()) // Tắt CSRF để tránh lỗi 403 khi submit form
                .authorizeHttpRequests(auth -> auth
                        // 1. Những trang mở cửa tự do (Đăng ký, Đăng nhập)
                        .requestMatchers("/login", "/register", "/css/**", "/js/**").permitAll()

                        // 2. KHU VỰC CẤM: CHỈ ADMIN MỚI ĐƯỢC VÀO (Thêm, Sửa, Xóa, Lưu)
                        .requestMatchers("/products/add", "/products/edit/**", "/products/delete/**", "/products/save").hasAuthority("ROLE_ADMIN")

                        // 3. Khu vực chung: USER và ADMIN đều xem được bảng danh sách
                        .requestMatchers("/products", "/products/").hasAnyAuthority("ROLE_USER", "ROLE_ADMIN")

                        // 4. Các trang còn lại: Chỉ cần có tài khoản (đăng nhập) là được
                        .anyRequest().authenticated()
                )
                .formLogin(form -> form
                        .loginPage("/login")
                        .defaultSuccessUrl("/products", true) // Đăng nhập thành công bay thẳng vào /products
                        .permitAll()
                )
                .logout(logout -> logout
                        .logoutUrl("/logout")
                        .logoutSuccessUrl("/login") // Đăng xuất xong về lại trang login
                        .permitAll()
                );

        return http.build();
    }

    // Bean này giúp hệ thống đọc mật khẩu chữ thường (không mã hóa) để test cho dễ
    @Bean
    public PasswordEncoder passwordEncoder() {
        return NoOpPasswordEncoder.getInstance();
    }
}