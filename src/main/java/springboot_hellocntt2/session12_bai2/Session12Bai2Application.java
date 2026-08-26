package springboot_hellocntt2.session12_bai2;

import org.springframework.boot.Banner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Session12Bai2Application {

    public static void main(String[] args) {
        SpringApplication app = new SpringApplication(Session12Bai2Application.class);
        // Tắt banner khởi động để tránh làm ô nhiễm luồng stdout (System.out)
        app.setBannerMode(Banner.Mode.OFF);
        app.run(args);
    }

}
