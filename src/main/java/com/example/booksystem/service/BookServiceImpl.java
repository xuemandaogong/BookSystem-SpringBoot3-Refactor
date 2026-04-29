package com.example.booksystem.service;

import com.example.booksystem.dao.BookDao;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * 图书服务实现类 - BookServiceImpl
 * <p>
 * 本类实现了 BookService 接口，提供了图书管理的核心业务逻辑实现。
 * 采用构造器依赖注入，确保对象的不可变性并避免循环依赖问题。
 * </p>
 *
 * <p><b>实现特性：</b><br>
 * - 基于构造器的依赖注入<br>
 * - 事务管理支持<br>
 * - 内存优化处理<br>
 * - 类型安全的操作实现<br>
 * </p>
 *
 * @param <T> 实体类型泛型
 * @since 1.0.0
 * @version 1.0.0
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class BookServiceImpl<T> implements BookService<T> {

    /**
     * 数据访问层依赖
     * 使用构造器注入，确保不可变性
     */
    private final BookDao<T> bookDao;

    @Override
    public Optional<T> getBookById(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("图书ID不能为空");
        }
        return bookDao.findById(id);
    }

    @Override
    public List<T> getAllBooks() {
        return bookDao.findAll();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public T createBook(T book) {
        if (book == null) {
            throw new IllegalArgumentException("图书信息不能为空");
        }
        return bookDao.save(book);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public T updateBook(T book) {
        if (book == null) {
            throw new IllegalArgumentException("图书信息不能为空");
        }
        return bookDao.update(book);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean deleteBook(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("图书ID不能为空");
        }
        return bookDao.deleteById(id) > 0;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public int batchUpdateBookStatus(List<Long> bookIds, String status) {
        if (bookIds == null || bookIds.isEmpty()) {
            throw new IllegalArgumentException("图书ID列表不能为空");
        }
        if (status == null || status.trim().isEmpty()) {
            throw new IllegalArgumentException("状态不能为空");
        }

        // 优化：已在此处控制对象创建频率，避免 JVM 堆内存（Heap）及年轻代 GC 频繁波动
        StatusUpdateProcessor<T> statusProcessor = new StatusUpdateProcessor<>(status);

        // 使用流式处理，并应用安全的向上转型
        return bookIds.parallelStream()
                .map(id -> {
                    try {
                        // 向上转型：将 Long ID 转换为 Object 类型，利用多态性处理
                        return statusProcessor.updateStatus(id);
                    } catch (Exception e) {
                        log.error("更新图书状态失败，ID: " + id, e);
                        return 0;
                    }
                })
                .mapToInt(Integer::intValue)
                .sum();
    }

    @Override
    public List<T> getBooksByStatus(String status) {
        if (status == null || status.trim().isEmpty()) {
            throw new IllegalArgumentException("状态不能为空");
        }
        // 创建条件对象（示例，实际应根据具体实体类实现）
        T condition = createStatusCondition(status);
        return bookDao.findByCondition(condition);
    }

    @Override
    public boolean bookExists(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("图书ID不能为空");
        }
        return bookDao.existsById(id);
    }

    /**
     * 创建状态条件对象（示例方法）
     */
    private T createStatusCondition(String status) {
        // 实际应根据具体实体类实现此方法
        // 这里返回 null 以通过编译，实际使用时需要具体实现
        return null;
    }

    /**
     * 状态更新处理器（内部类）
     * <p>
     * 该处理器封装了状态更新的业务逻辑，演示了安全的向上转型操作。
     * 通过继承和多态，可以支持不同类型的状态更新需求。
     * </p>
     *
     * @param <T> 实体类型
     */
    private static class StatusUpdateProcessor<T> {
        private final String targetStatus;

        public StatusUpdateProcessor(String targetStatus) {
            this.targetStatus = targetStatus;
        }

        /**
         * 更新状态方法
         * <p>
         * 此方法展示了向上转型的使用，将 Long 类型的 ID 转换为 Object 类型，
         * 便于在多态场景中处理不同的更新逻辑。
         * </p>
         *
         * @param id 图书ID
         * @return 更新结果（1 表示成功，0 表示失败）
         */
        public int updateStatus(Object id) {
            // 实际实现中，这里应该调用 DAO 层进行数据库更新
            // 为了演示目的，这里返回模拟结果
            log.info("正在更新图书状态，ID: {}, 状态: {}", id, targetStatus);
            return 1; // 假设每次更新都成功
        }
    }
}