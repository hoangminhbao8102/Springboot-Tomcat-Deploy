# Springboot-Tomcat-Deploy 

Đóng gói & triển khai Website Spring Boot trên Tomcat<br>
Dự án mẫu Spring Boot **3.3.2** đóng gói **WAR** để triển khai trên **Apache Tomcat** ngoài (external container).

## Yêu cầu
- JDK 17+
- Maven 3.9+
- Apache Tomcat 10.1.x (khuyến nghị)

## Cấu trúc nhanh
```
springboot-tomcat-deploy/
├─ src/main/java/com/mycompany/tomcatdeploy/
│  ├─ TomcatDeployApplication.java
│  └─ ServletInitializer.java
├─ src/main/java/com/mycompany/tomcatdeploy/web/HomeController.java
├─ src/main/java/com/mycompany/tomcatdeploy/api/HealthController.java
├─ src/main/java/com/mycompany/tomcatdeploy/api/EchoController.java
├─ src/main/resources/templates/ (Thymeleaf)
│  ├─ index.html
│  ├─ about.html
│  └─ deploy.html
├─ src/main/resources/static/style.css
└─ pom.xml
```

## Chạy dev (embedded Tomcat)
```bash
mvn spring-boot:run
# http://localhost:8080/springboot-tomcat-deploy/
```

## Đóng gói WAR
```bash
mvn clean package
# tạo file target/springboot-tomcat-deploy-1.0.0.war
```

## Triển khai lên Tomcat ngoài
1. Copy file WAR vào thư mục `webapps/` của Tomcat.
2. Start Tomcat: `bin/startup.bat` (Windows) hoặc `bin/startup.sh` (Linux/Mac).
3. Truy cập: `http://localhost:8080/springboot-tomcat-deploy/`

> Để deploy ở root `/`, đổi tên file WAR thành `ROOT.war` trước khi copy.

## Lưu ý tương thích
- Spring Boot 3.x dựa trên Jakarta EE 10/Servlet 6 → dùng Tomcat 10.1+.
- Nếu dùng Tomcat 11, hãy kiểm thử vì thay đổi API Servlet 6.1.

## License
MIT
