package com.example.booksystem.service;

import java.util.List;
import java.util.Optional;

/**
 * 业务逻辑层接口 - BookService
 * <p>
 * 本接口定义了图书管理的核心业务操作规范，严格遵循接口驱动设计原则。
 * 所有业务实现类必须基于此接口进行开发，确保代码的可维护性和可扩展性。
 * </p>
 *
 * <p><b>业务特性：</b><br>
 * - 图书信息管理<br>
 * - 图书状态流转控制<br>
 * - 批量处理支持<br>
 * - 事务管理集成<br>
 * </p>
 *
 * @param <T> 实体类型泛型
 * @since 1.0.0
 * @version 1.0.0
 */
public interface BookService<T> {

    /**
     * 根据ID获取图书信息
     *
     * @param id 图书ID
     * @return 图书信息包装对象
     */
    Optional<T> getBookById(Long id);

    /**
     * 获取所有图书信息
     *
     * @return 图书列表
     */
    List<T> getAllBooks();

    /**
     * 创建新图书
     *
     * @param book 图书信息
     * @return 创建后的图书信息
     */
    T createBook(T book);

    /**
     * 更新图书信息
     *
     * @param book 图书信息
     * @return 更新后的图书信息
     */
    T updateBook(T book);

    /**
     * 删除图书
     *
     * @param id 图书ID
     * @return 删除成功返回 true
     */
    boolean deleteBook(Long id);

    /**
     * 批量更新图书状态
     * <p>
     * 注意：此方法展示了安全的向上转型操作，利用多态特性处理不同类型的
     * 状态更新需求，避免了类型不安全的向下转型操作。
     * </p>
     *
     * @param bookIds 图书ID列表
     * @param status 目标状态
     * @return 更新成功的数量
     */
    int batchUpdateBookStatus(List<Long> bookIds, String status);

    /**
     * 查询指定状态的图书
     *
     * @param status 图书状态
     * @return 符合条件的图书列表
     */
    List<T> getBooksByStatus(String status);

    /**
     * 检查图书是否存在
     *
     * @param id 图书ID
     * @return 存在返回 true
     */
    boolean bookExists(Long id);
}