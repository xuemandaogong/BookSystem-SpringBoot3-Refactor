# Book System - 图书管理系统

## 项目概述

Book System 是一个基于 Spring Boot 3.x 框架构建的企业级图书管理系统核心模块。本项目采用 Java 17 语言特性，遵循企业级开发规约，为后续系统扩展和微服务化演进提供坚实基础。

## 技术栈

### 核心框架
- **Spring Boot 3.2.5** - 框架主体
- **Spring Web** - Web 服务支持
- **MyBatis Plus 3.5.5** - 数据持久化框架

### 开发工具
- **Maven 3.8+** - 项目构建管理
- **Java 17** - 开发语言（支持 Record、Text Blocks 等新特性）
- **Lombok 1.18.32** - 代码生成工具

### 其他依赖
- **MySQL 8.0** - 数据库
- **Hutool 5.8.24** - Java 工具包
- **Jackson 2.16.1** - JSON 处理

## 项目特性

### 架构设计
- **接口驱动设计**：所有业务逻辑均依赖抽象接口，而非具体实现
- **构造器依赖注入**：严格遵守企业级开发规范，使用 @RequiredArgsConstructor
- **泛型编程**：在 DAO 层采用泛型设计，提高代码复用性

### 代码质量
- **完善的 JavaDoc**：所有公共接口和方法均有详细的文档注释
- **类型安全**：避免不安全的向下转型，展示安全的向上转型操作
- **内存优化**：在密集对象创建处进行优化，避免 JVM 堆内存抖动

### 业务特性
- 图书信息管理（CRUD 操作）
- 批量处理支持
- 状态流转控制
- 事务管理集成

## 开发环境要求

- JDK 17 或更高版本
- Maven 3.8 或更高版本
- MySQL 8.0 或更高版本

## 快速开始

### 1. 克隆项目
```bash
git clone <repository-url>
cd BookSystem-SpringBoot3
```

### 2. 配置数据库
在 `application.properties` 中配置数据库连接：
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/book_system
spring.datasource.username=root
spring.datasource.password=your_password
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver
```

### 3. 构建项目
```bash
mvn clean install
```

### 4. 运行项目
```bash
mvn spring-boot:run
```

## 项目结构

```
BookSystem-SpringBoot3/
├── pom.xml                          # Maven 配置文件
├── README.md                        # 项目说明文档
└── src/main/java/
    └── com/example/booksystem/
        ├── dao/
        │   └── BookDao.java         # 数据访问层接口
        └── service/
            ├── BookService.java     # 业务逻辑层接口
            └── BookServiceImpl.java # 业务逻辑层实现类
```

## 核心代码亮点

### 1. DAO 层设计
```java
public interface BookDao<T> {
    // 泛型方法声明，支持多种实体类型
    Optional<T> findById(Long id);
    List<T> findByCondition(T condition);
    // ... 其他方法
}
```

### 2. 构造器依赖注入
```java
@RequiredArgsConstructor
@Service
public class BookServiceImpl<T> implements BookService<T> {
    private final BookDao<T> bookDao; // 构造器注入
}
```

### 3. 类型安全的批量操作
```java
int batchUpdateBookStatus(List<Long> bookIds, String status) {
    // 使用并行流和安全的向上转型操作
    return bookIds.parallelStream()
            .map(id -> statusProcessor.updateStatus(id))
            .mapToInt(Integer::intValue)
            .sum();
}
```

## 大模型应用需求说明

本项目的开发旨在探索大模型在企业级 Java 应用中的实际应用，具体需求包括：

### 1. Java 类加载机制与内存级代码重构
- **目标**：利用大模型分析 Java 类加载机制，优化对象生命周期管理
- **应用场景**：自动识别内存泄漏点，提供代码重构建议
- **价值**：提升应用性能，减少 GC 开销

### 2. 本地 Markdown 笔记融合（RAG 智能中台）
- **目标**：将线性代数、多元微积分等数学知识融入系统
- **技术方案**：
  - 构建本地 Markdown 知识库
  - 实现向量检索与相似度匹配
  - 支持自然语言查询与数学公式解析
- **应用场景**：图书管理系统中的数学模型计算、统计分析等

### 3. TDD 测试驱动开发自动化
- **目标**：实现基于大模型的 TDD 开发流程自动化
- **实现机制**：
  - 自动生成单元测试用例
  - 模拟 Mock 对象行为
  - 验证代码覆盖率
- **开发流程**：
  1. 大模型根据接口定义生成测试框架
  2. 开发者实现业务逻辑
  3. 自动验证测试结果

## 贡献指南

1. Fork 本项目
2. 创建特性分支 (`git checkout -b feature/AmazingFeature`)
3. 提交更改 (`git commit -m 'Add some AmazingFeature'`)
4. 推送到分支 (`git push origin feature/AmazingFeature`)
5. 创建 Pull Request

## 许可证

本项目采用 MIT 许可证 - 查看 [LICENSE](LICENSE) 文件了解详情。

## 联系方式

- 项目负责人：[Your Name]
- 邮箱：[your-email@example.com]
- 项目地址：[GitHub Repository URL]