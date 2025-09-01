package com.crudResource.CrudResource.DataLoader;


import com.crudResource.CrudResource.Entity.Product;
import com.crudResource.CrudResource.Entity.User;
import com.crudResource.CrudResource.Repository.ProductRepository;
import com.crudResource.CrudResource.Repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class DataLoader implements CommandLineRunner {

    private static final Logger logger = LoggerFactory.getLogger(DataLoader.class);

    private final ProductRepository productRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Autowired
    public DataLoader(ProductRepository productRepository,
                      UserRepository userRepository,
                      PasswordEncoder passwordEncoder) {
        this.productRepository = productRepository;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) throws Exception {
        loadUsers();
        loadSampleProducts();
    }

    private void loadUsers() {
        if (userRepository.count() == 0) {
            logger.info("Loading sample users...");

            // Create admin user
            User admin = new User();
            admin.setUsername("admin");
            admin.setEmail("admin@example.com");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setRole(User.Role.ADMIN);
            admin.setEnabled(true);
            userRepository.save(admin);

            // Create regular user
            User user = new User();
            user.setUsername("user");
            user.setEmail("user@example.com");
            user.setPassword(passwordEncoder.encode("user123"));
            user.setRole(User.Role.USER);
            user.setEnabled(true);
            userRepository.save(user);

            logger.info("Sample users loaded successfully");
        }
    }

    private void loadSampleProducts() {
        if (productRepository.count() == 0) {
            logger.info("Loading sample products...");

            Product laptop = new Product();
            laptop.setName("Gaming Laptop");
            laptop.setDescription("High-performance gaming laptop with RTX graphics");
            laptop.setPrice(new BigDecimal("1299.99"));
            laptop.setStockQuantity(15);
            laptop.setActive(true);
            productRepository.save(laptop);

            Product mouse = new Product();
            mouse.setName("Wireless Mouse");
            mouse.setDescription("Ergonomic wireless mouse with long battery life");
            mouse.setPrice(new BigDecimal("29.99"));
            mouse.setStockQuantity(50);
            mouse.setActive(true);
            productRepository.save(mouse);

            Product keyboard = new Product();
            keyboard.setName("Mechanical Keyboard");
            keyboard.setDescription("RGB mechanical keyboard with blue switches");
            keyboard.setPrice(new BigDecimal("89.99"));
            keyboard.setStockQuantity(25);
            keyboard.setActive(true);
            productRepository.save(keyboard);

            Product monitor = new Product();
            monitor.setName("4K Monitor");
            monitor.setDescription("27-inch 4K UHD monitor with HDR support");
            monitor.setPrice(new BigDecimal("399.99"));
            monitor.setStockQuantity(8);
            monitor.setActive(true);
            productRepository.save(monitor);

            Product headphones = new Product();
            headphones.setName("Noise-Canceling Headphones");
            headphones.setDescription("Premium wireless headphones with active noise cancellation");
            headphones.setPrice(new BigDecimal("249.99"));
            headphones.setStockQuantity(20);
            headphones.setActive(true);
            productRepository.save(headphones);

            logger.info("Sample products loaded successfully");
        }
    }
}
