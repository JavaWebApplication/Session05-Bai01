package com.restaurant.bai1.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.thymeleaf.spring6.SpringTemplateEngine;
import org.thymeleaf.spring6.templateresolver.SpringResourceTemplateResolver;
import org.thymeleaf.spring6.view.ThymeleafViewResolver;


//1. Chỉ ra 2 điểm sai (Lỗi cấu hình)
//Dựa trên tiêu chuẩn của Thymeleaf, đoạn code trên sai ở 2 điểm chí mạng sau:
//Sai lầm 1: Nhầm lẫn về hậu tố (Suffix)
//Lỗi: resolver.setSuffix(".jsp");
//Giải thích: Thymeleaf là Template Engine dành cho file .html. Việc để hậu tố là .jsp sẽ khiến Thymeleaf đi tìm file HTML nhưng lại mang đuôi JSP. Điều này dẫn đến việc Engine không thể phân giải được các cú pháp đặc thù của Thymeleaf (như th:text) vì bản chất file JSP cần một bộ máy xử lý khác hoàn toàn.
//Sai lầm 2: Thiếu dấu gạch chéo ở Tiền tố (Prefix)
//Lỗi: resolver.setPrefix("/WEB-INF/views");
//Giải thích: Trong Spring MVC, Prefix và Suffix sẽ được nối chuỗi trực tiếp với tên View. Nếu thiếu dấu / ở cuối Prefix, khi Controller trả về "home", đường dẫn sẽ bị ghép thành /WEB-INF/viewshome.html (sai thư mục). Đúng ra phải là /WEB-INF/views/].
@Configuration
@EnableWebMvc
@ComponentScan(basePackages = "com.restaurant.bai1")
public class WebConfig implements WebMvcConfigurer {

    @Bean
    public SpringResourceTemplateResolver templateResolver() {
        SpringResourceTemplateResolver resolver = new SpringResourceTemplateResolver();
        resolver.setPrefix("/WEB-INF/templates/");
        resolver.setSuffix(".html");
        resolver.setTemplateMode("HTML");
        resolver.setCharacterEncoding("UTF-8");
        return resolver;
    }

    @Bean
    public SpringTemplateEngine templateEngine() {
        SpringTemplateEngine engine = new SpringTemplateEngine();
        engine.setTemplateResolver(templateResolver());
        return engine;
    }

    @Bean
    public ThymeleafViewResolver viewResolver() {
        ThymeleafViewResolver viewResolver = new ThymeleafViewResolver();
        viewResolver.setTemplateEngine(templateEngine());
        viewResolver.setCharacterEncoding("UTF-8");
        return viewResolver;
    }
}