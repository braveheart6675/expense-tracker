package com.expensetracker.repository;

import com.expensetracker.entity.Category;
import com.expensetracker.entity.Transaction;
import com.expensetracker.entity.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import java.math.BigDecimal;
import java.time.LocalDateTime;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class RepositoryTests {

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private CategoryRepository categoryRepository;
    @Autowired
    private TransactionRepository transactionRepository;

    @Test
    void shouldSaveAndLoadEntities() {
        User user = userRepository.save(User.builder().username("arman").password("1234").email("a@a.com").build());
        Category category = categoryRepository.save(Category.builder().name("Food").build());
        Transaction t = transactionRepository.save(Transaction.builder()
                .description("Lunch")
                .amount(BigDecimal.valueOf(15.5))
                .createdAt(LocalDateTime.now())
                .user(user)
                .category(category)
                .build());

        assertThat(transactionRepository.findById(t.getId())).isPresent();
        assertThat(userRepository.findByUsername("arman")).isPresent();
    }
}
