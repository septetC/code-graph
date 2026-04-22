package com.qrx.common.model.dto;

import java.io.Serializable;

/**
 * 分页查询参数类
 *
 * <p>提供分页查询所需的基本参数，包括页码、每页大小等</p>
 *
 * <p>使用示例：</p>
 * <pre>
 * PageQuery query = new PageQuery();
 * query.setPageNum(1);
 * query.setPageSize(10);
 * </pre>
 *
 * @author qrx
 * @version 1.0.0
 * @since 2024-01-01
 */
public class PageQuery implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 默认页码
     */
    public static final int DEFAULT_PAGE_NUM = 1;

    /**
     * 默认每页大小
     */
    public static final int DEFAULT_PAGE_SIZE = 10;

    /**
     * 最大每页大小
     */
    public static final int MAX_PAGE_SIZE = 1000;

    /**
     * 页码（从1开始）
     */
    private int pageNum = DEFAULT_PAGE_NUM;

    /**
     * 每页大小
     */
    private int pageSize = DEFAULT_PAGE_SIZE;

    /**
     * 排序字段
     */
    private String orderBy;

    /**
     * 排序方向（asc/desc）
     */
    private String orderDirection = "asc";

    /**
     * 默认构造函数
     */
    public PageQuery() {
    }

    /**
     * 构造函数
     *
     * @param pageNum  页码
     * @param pageSize 每页大小
     */
    public PageQuery(final int pageNum, final int pageSize) {
        this.pageNum = pageNum;
        this.pageSize = pageSize;
    }

    /**
     * 获取页码
     *
     * @return 页码
     */
    public int getPageNum() {
        return pageNum;
    }

    /**
     * 设置页码
     *
     * @param pageNum 页码
     */
    public void setPageNum(final int pageNum) {
        if (pageNum < 1) {
            this.pageNum = DEFAULT_PAGE_NUM;
        } else {
            this.pageNum = pageNum;
        }
    }

    /**
     * 获取每页大小
     *
     * @return 每页大小
     */
    public int getPageSize() {
        return pageSize;
    }

    /**
     * 设置每页大小
     *
     * @param pageSize 每页大小
     */
    public void setPageSize(final int pageSize) {
        if (pageSize < 1) {
            this.pageSize = DEFAULT_PAGE_SIZE;
        } else if (pageSize > MAX_PAGE_SIZE) {
            this.pageSize = MAX_PAGE_SIZE;
        } else {
            this.pageSize = pageSize;
        }
    }

    /**
     * 获取排序字段
     *
     * @return 排序字段
     */
    public String getOrderBy() {
        return orderBy;
    }

    /**
     * 设置排序字段
     *
     * @param orderBy 排序字段
     */
    public void setOrderBy(final String orderBy) {
        this.orderBy = orderBy;
    }

    /**
     * 获取排序方向
     *
     * @return 排序方向
     */
    public String getOrderDirection() {
        return orderDirection;
    }

    /**
     * 设置排序方向
     *
     * @param orderDirection 排序方向
     */
    public void setOrderDirection(final String orderDirection) {
        if ("asc".equalsIgnoreCase(orderDirection) || "desc".equalsIgnoreCase(orderDirection)) {
            this.orderDirection = orderDirection.toLowerCase();
        } else {
            this.orderDirection = "asc";
        }
    }

    /**
     * 计算偏移量
     *
     * @return 偏移量
     */
    public int getOffset() {
        return (pageNum - 1) * pageSize;
    }

    /**
     * 判断是否需要排序
     *
     * @return true-需要排序，false-不需要排序
     */
    public boolean hasOrderBy() {
        return orderBy != null && !orderBy.trim().isEmpty();
    }

    /**
     * 判断是否为升序
     *
     * @return true-升序，false-降序
     */
    public boolean isAscending() {
        return "asc".equalsIgnoreCase(orderDirection);
    }

    /**
     * 校验参数有效性
     *
     * @throws IllegalArgumentException 如果参数无效
     */
    public void validate() {
        if (pageNum < 1) {
            throw new IllegalArgumentException("Page number must be greater than 0");
        }
        if (pageSize < 1) {
            throw new IllegalArgumentException("Page size must be greater than 0");
        }
        if (pageSize > MAX_PAGE_SIZE) {
            throw new IllegalArgumentException("Page size must not exceed " + MAX_PAGE_SIZE);
        }
    }

    @Override
    public String toString() {
        return "PageQuery{" +
                "pageNum=" + pageNum +
                ", pageSize=" + pageSize +
                ", orderBy='" + orderBy + '\'' +
                ", orderDirection='" + orderDirection + '\'' +
                '}';
    }
}
