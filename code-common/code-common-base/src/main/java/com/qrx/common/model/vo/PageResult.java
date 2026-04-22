package com.qrx.common.model.vo;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.io.Serializable;
import java.util.List;

/**
 * 分页结果类
 *
 * <p>封装分页查询的结果，包含总记录数、当前页数据等</p>
 *
 * <p>使用示例：</p>
 * <pre>
 * PageResult<User> result = new PageResult<>();
 * result.setTotal(100L);
 * result.setPageNum(1);
 * result.setPageSize(10);
 * result.setList(userList);
 * </pre>
 *
 * @author qrx
 * @version 1.0.0
 * @since 2024-01-01
 * @param <T> 数据类型
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class PageResult<T> implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 总记录数
     */
    private long total;

    /**
     * 总页数
     */
    private int pages;

    /**
     * 当前页码
     */
    private int pageNum;

    /**
     * 每页大小
     */
    private int pageSize;

    /**
     * 是否有上一页
     */
    private boolean hasPrevious;

    /**
     * 是否有下一页
     */
    private boolean hasNext;

    /**
     * 是否为首页
     */
    private boolean isFirst;

    /**
     * 是否为末页
     */
    private boolean isLast;

    /**
     * 当前页数据
     */
    private List<T> list;

    /**
     * 数据
     */
    private List<T> data;

    /**
     * 默认构造函数
     */
    public PageResult() {
    }

    /**
     * 构造函数
     *
     * @param list     数据列表
     * @param total   总记录数
     * @param pageNum  当前页码
     * @param pageSize 每页大小
     */
    public PageResult(final List<T> list, final long total, final int pageNum, final int pageSize) {
        this.list = list;
        this.data = list;
        this.total = total;
        this.pageNum = pageNum;
        this.pageSize = pageSize;
        this.pages = (int) Math.ceil((double) total / pageSize);
        this.hasPrevious = pageNum > 1;
        this.hasNext = pageNum < pages;
        this.isFirst = pageNum == 1;
        this.isLast = pageNum >= pages;
    }

    /**
     * 创建空的分页结果
     *
     * @param <T> 数据类型
     * @return 空的分页结果
     */
    public static <T> PageResult<T> empty() {
        return new PageResult<>(null, 0, 1, 10);
    }

    /**
     * 创建分页结果
     *
     * @param list     数据列表
     * @param total   总记录数
     * @param pageNum  当前页码
     * @param pageSize 每页大小
     * @param <T>     数据类型
     * @return 分页结果
     */
    public static <T> PageResult<T> of(final List<T> list, final long total, final int pageNum, final int pageSize) {
        return new PageResult<>(list, total, pageNum, pageSize);
    }

    /**
     * 获取总记录数
     *
     * @return 总记录数
     */
    public long getTotal() {
        return total;
    }

    /**
     * 设置总记录数
     *
     * @param total 总记录数
     */
    public void setTotal(final long total) {
        this.total = total;
    }

    /**
     * 获取总页数
     *
     * @return 总页数
     */
    public int getPages() {
        return pages;
    }

    /**
     * 设置总页数
     *
     * @param pages 总页数
     */
    public void setPages(final int pages) {
        this.pages = pages;
    }

    /**
     * 获取当前页码
     *
     * @return 当前页码
     */
    public int getPageNum() {
        return pageNum;
    }

    /**
     * 设置当前页码
     *
     * @param pageNum 当前页码
     */
    public void setPageNum(final int pageNum) {
        this.pageNum = pageNum;
        updatePageFlags();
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
        this.pageSize = pageSize;
        updatePageFlags();
    }

    /**
     * 获取数据列表
     *
     * @return 数据列表
     */
    public List<T> getList() {
        return list;
    }

    /**
     * 设置数据列表
     *
     * @param list 数据列表
     */
    public void setList(final List<T> list) {
        this.list = list;
        this.data = list;
    }

    /**
     * 获取数据（兼容方法）
     *
     * @return 数据列表
     */
    public List<T> getData() {
        return data;
    }

    /**
     * 设置数据（兼容方法）
     *
     * @param data 数据列表
     */
    public void setData(final List<T> data) {
        this.data = data;
        this.list = data;
    }

    /**
     * 是否有上一页
     *
     * @return true-有，false-没有
     */
    public boolean isHasPrevious() {
        return hasPrevious;
    }

    /**
     * 设置是否有上一页
     *
     * @param hasPrevious 是否有上一页
     */
    public void setHasPrevious(final boolean hasPrevious) {
        this.hasPrevious = hasPrevious;
    }

    /**
     * 是否有下一页
     *
     * @return true-有，false-没有
     */
    public boolean isHasNext() {
        return hasNext;
    }

    /**
     * 设置是否有下一页
     *
     * @param hasNext 是否有下一页
     */
    public void setHasNext(final boolean hasNext) {
        this.hasNext = hasNext;
    }

    /**
     * 是否为首页
     *
     * @return true-是，false-不是
     */
    public boolean isIsFirst() {
        return isFirst;
    }

    /**
     * 设置是否为首页
     *
     * @param isFirst 是否为首页
     */
    public void setIsFirst(final boolean isFirst) {
        this.isFirst = isFirst;
    }

    /**
     * 是否为末页
     *
     * @return true-是，false-不是
     */
    public boolean isIsLast() {
        return isLast;
    }

    /**
     * 设置是否为末页
     *
     * @param isLast 是否为末页
     */
    public void setIsLast(final boolean isLast) {
        this.isLast = isLast;
    }

    /**
     * 更新分页标志位
     */
    private void updatePageFlags() {
        if (pageSize > 0) {
            this.pages = (int) Math.ceil((double) total / pageSize);
            this.hasPrevious = pageNum > 1;
            this.hasNext = pageNum < pages;
            this.isFirst = pageNum == 1;
            this.isLast = pageNum >= pages;
        }
    }

    /**
     * 获取当前页的起始行号（从1开始）
     *
     * @return 起始行号
     */
    public long getStartRow() {
        if (pageSize <= 0 || total <= 0) {
            return 0;
        }
        return (long) (pageNum - 1) * pageSize + 1;
    }

    /**
     * 获取当前页的结束行号
     *
     * @return 结束行号
     */
    public long getEndRow() {
        if (pageSize <= 0 || total <= 0) {
            return 0;
        }
        long end = (long) pageNum * pageSize;
        return Math.min(end, total);
    }

    /**
     * 判断是否为空
     *
     * @return true-为空，false-非空
     */
    public boolean isEmpty() {
        return list == null || list.isEmpty();
    }

    /**
     * 获取当前页的记录数
     *
     * @return 当前页的记录数
     */
    public int getSize() {
        return list != null ? list.size() : 0;
    }

    @Override
    public String toString() {
        return "PageResult{" +
                "total=" + total +
                ", pages=" + pages +
                ", pageNum=" + pageNum +
                ", pageSize=" + pageSize +
                ", hasPrevious=" + hasPrevious +
                ", hasNext=" + hasNext +
                ", isFirst=" + isFirst +
                ", isLast=" + isLast +
                ", size=" + getSize() +
                '}';
    }
}
