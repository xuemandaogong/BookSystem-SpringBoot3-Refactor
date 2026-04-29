package com.example.booksystem.dao;

import java.util.List;
import java.util.Optional;

/**
 * 数据访问层接口 - BookDao
 * <p>
 * 本接口定义了图书数据访问的基础操作规范，遵循 Java SE 原生接口规范。
 * 接口设计采用泛型方法声明，支持灵活的实体类型操作。
 *
 * <p><b>架构说明：</b><br>
 * 当前 DAO 层为 Java SE 原生接口规范演示，后续将利用 MiMo 大模型自动化重构
 * 并对接底层 ORM 框架。该接口设计遵循接口驱动设计原则，为后续扩展提供基础。
 * </p>
 *
 * <p><b>技术特性：</b><br>
 * - 支持泛型方法，可适配多种实体类型<br>
 * - 遵循 Java Bean 规范<br>
 * - 提供标准 CRUD 操作声明<br>
 * - 支持 Optional 风格的空值安全操作<br>
 * </p>
 *
 * @param <T> 实体类型泛型
 * @since 1.0.0
 * @version 1.0.0
 */
public interface BookDao<T> {

    /**
     * 根据ID查询实体
     *
     * @param id 实体唯一标识符
     * @return 查询结果的包装对象，可能为空
     * @throws IllegalArgumentException 当 id 为 null 时抛出
     */
    Optional<T> findById(Long id);

    /**
     * 查询所有实体
     *
     * @return 实体列表，若无数据返回空列表
     */
    List<T> findAll();

    /**
     * 根据条件查询实体列表
     *
     * @param condition 查询条件对象
     * @return 符合条件的实体列表
     */
    List<T> findByCondition(T condition);

    /**
     * 保存实体
     *
     * @param entity 要保存的实体对象
     * @return 保存后的实体，可能包含自动生成的主键
     * @throws IllegalArgumentException 当 entity 为 null 时抛出
     */
    T save(T entity);

    /**
     * 批量保存实体
     *
     * @param entities 实体列表
     * @return 成功保存的实体数量
     * @throws IllegalArgumentException 当 entities 为 null 或空列表时抛出
     */
    int saveBatch(List<T> entities);

    /**
     * 更新实体
     *
     * @param entity 要更新的实体对象
     * @return 更新后的实体
     * @throws IllegalArgumentException 当 entity 为 null 时抛出
     */
    T update(T entity);

    /**
     * 根据ID删除实体
     *
     * @param id 实体唯一标识符
     * @return 删除的实体数量
     * @throws IllegalArgumentException 当 id 为 null 时抛出
     */
    int deleteById(Long id);

    /**
     * 根据条件删除实体
     *
     * @param condition 删除条件对象
     * @return 删除的实体数量
     */
    int deleteByCondition(T condition);

    /**
     * 检查实体是否存在
     *
     * @param id 实体唯一标识符
     * @return 存在返回 true，否则返回 false
     * @throws IllegalArgumentException 当 id 为 null 时抛出
     */
    boolean existsById(Long id);

    /**
     * 统计实体总数
     *
     * @return 实体总数
     */
    long count();
}