package com.qrx.scanner.infrastructure.parser.engine;


import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.stereotype.Component;
import org.w3c.dom.*;
import javax.xml.parsers.*;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;
import java.util.stream.Collectors;

/**
 * MyBatis XML Mapper 解析器
 *
 * @author yourcompany
 * @since 0.1.0
 */
@Component
public class MyBatisXmlParserEngine {
    private static final Logger logger = LogManager.getLogger(MyBatisXmlParserEngine.class);

    /**
     * 解析 MyBatis XML 文件，提取 SQL 操作信息
     *
     * @param xmlPath XML 文件路径
     * @return SQL 操作信息 Map（方法名 -> 操作的表列表）
     */
    public Map<String, List<String>> parseXmlFile(Path xmlPath) {
        Map<String, List<String>> result = new HashMap<>();

        try (InputStream is = Files.newInputStream(xmlPath)) {
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            factory.setNamespaceAware(false);
            factory.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);

            DocumentBuilder builder = factory.newDocumentBuilder();
            Document doc = builder.parse(is);

            Element root = doc.getDocumentElement();
            NodeList children = root.getChildNodes();

            for (int i = 0; i < children.getLength(); i++) {
                Node node = children.item(i);
                if (node.getNodeType() == Node.ELEMENT_NODE) {
                    Element elem = (Element) node;
                    String tagName = elem.getTagName();

                    // 处理各种 SQL 标签
                    if (isSqlTag(tagName)) {
                        String methodId = elem.getAttribute("id");
                        if (methodId != null && !methodId.isEmpty()) {
                            String sqlContent = elem.getTextContent();
                            List<String> tables = extractTableNames(tagName, sqlContent);
                            result.put(methodId, tables);
                        }
                    }
                }
            }

        } catch (Exception e) {
            logger.debug("Failed to parse MyBatis XML: {} - {}", xmlPath, e.getMessage());
        }

        return result;
    }

    /**
     * 判断是否为 SQL 标签
     */
    private boolean isSqlTag(String tagName) {
        return "select".equals(tagName)
                || "insert".equals(tagName)
                || "update".equals(tagName)
                || "delete".equals(tagName);
    }

    /**
     * 从 SQL 内容中提取表名
     */
    private List<String> extractTableNames(String sqlType, String sql) {
        List<String> tables = new ArrayList<>();

        // 简化的表名提取逻辑
        String upperSql = sql.toUpperCase();

        if ("insert".equals(sqlType)) {
            // INSERT INTO table_name
            int intoIdx = upperSql.indexOf("INTO ");
            if (intoIdx >= 0) {
                String afterInto = upperSql.substring(intoIdx + 5).trim();
                int spaceIdx = afterInto.indexOf(' ');
                int parenIdx = afterInto.indexOf('(');
                int endIdx = Math.min(
                        spaceIdx >= 0 ? spaceIdx : Integer.MAX_VALUE,
                        parenIdx >= 0 ? parenIdx : Integer.MAX_VALUE
                );
                if (endIdx < Integer.MAX_VALUE) {
                    tables.add(afterInto.substring(0, endIdx).trim());
                }
            }
        } else if ("update".equals(sqlType)) {
            // UPDATE table_name SET
            int updateIdx = upperSql.indexOf("UPDATE ");
            if (updateIdx >= 0) {
                String afterUpdate = upperSql.substring(updateIdx + 7).trim();
                int spaceIdx = afterUpdate.indexOf(' ');
                int setIdx = afterUpdate.indexOf(" SET");
                int endIdx = Math.min(
                        spaceIdx >= 0 ? spaceIdx : Integer.MAX_VALUE,
                        setIdx >= 0 ? setIdx : Integer.MAX_VALUE
                );
                if (endIdx < Integer.MAX_VALUE) {
                    tables.add(afterUpdate.substring(0, endIdx).trim());
                }
            }
        } else if ("delete".equals(sqlType)) {
            // DELETE FROM table_name
            int fromIdx = upperSql.indexOf("FROM ");
            if (fromIdx >= 0) {
                String afterFrom = upperSql.substring(fromIdx + 5).trim();
                int spaceIdx = afterFrom.indexOf(' ');
                int whereIdx = afterFrom.indexOf(" WHERE");
                int endIdx = Math.min(
                        spaceIdx >= 0 ? spaceIdx : Integer.MAX_VALUE,
                        whereIdx >= 0 ? whereIdx : Integer.MAX_VALUE
                );
                if (endIdx < Integer.MAX_VALUE) {
                    tables.add(afterFrom.substring(0, endIdx).trim());
                }
            }
        } else if ("select".equals(sqlType)) {
            // SELECT ... FROM table1, table2 JOIN table3
            extractFromTables(upperSql, tables);
        }

        return tables.stream()
                .map(t -> t.replace("`", "").replace("\"", "").replace("'", ""))
                .filter(t -> !t.isEmpty())
                .collect(Collectors.toList());
    }

    /**
     * 提取 SELECT 语句中的表名
     */
    private void extractFromTables(String upperSql, List<String> tables) {
        int fromIdx = upperSql.indexOf("FROM ");
        if (fromIdx < 0) {
            return;
        }

        String afterFrom = upperSql.substring(fromIdx + 5);

        // 找到 WHERE/JOIN/ORDER/GROUP/LIMIT 之前的表名部分
        int whereIdx = afterFrom.indexOf(" WHERE");
        int joinIdx = afterFrom.indexOf(" JOIN");
        int leftJoinIdx = afterFrom.indexOf(" LEFT JOIN");
        int rightJoinIdx = afterFrom.indexOf(" RIGHT JOIN");
        int innerJoinIdx = afterFrom.indexOf(" INNER JOIN");
        int orderIdx = afterFrom.indexOf(" ORDER BY");
        int groupIdx = afterFrom.indexOf(" GROUP BY");
        int limitIdx = afterFrom.indexOf(" LIMIT");

        int endIdx = afterFrom.length();
        endIdx = Math.min(endIdx, whereIdx >= 0 ? whereIdx : Integer.MAX_VALUE);
        endIdx = Math.min(endIdx, joinIdx >= 0 ? joinIdx : Integer.MAX_VALUE);
        endIdx = Math.min(endIdx, leftJoinIdx >= 0 ? leftJoinIdx : Integer.MAX_VALUE);
        endIdx = Math.min(endIdx, rightJoinIdx >= 0 ? rightJoinIdx : Integer.MAX_VALUE);
        endIdx = Math.min(endIdx, innerJoinIdx >= 0 ? innerJoinIdx : Integer.MAX_VALUE);
        endIdx = Math.min(endIdx, orderIdx >= 0 ? orderIdx : Integer.MAX_VALUE);
        endIdx = Math.min(endIdx, groupIdx >= 0 ? groupIdx : Integer.MAX_VALUE);
        endIdx = Math.min(endIdx, limitIdx >= 0 ? limitIdx : Integer.MAX_VALUE);

        String tablePart = afterFrom.substring(0, endIdx);

        // 处理逗号分隔的多表
        for (String part : tablePart.split(",")) {
            String table = part.trim().split(" ")[0].split("\\(")[0];
            if (!table.isEmpty() && !isSqlKeyword(table)) {
                tables.add(table);
            }
        }
    }

    /**
     * 判断是否为 SQL 关键字
     */
    private boolean isSqlKeyword(String word) {
        Set<String> keywords = Set.of(
                "SELECT", "INSERT", "UPDATE", "DELETE", "FROM", "WHERE",
                "JOIN", "LEFT", "RIGHT", "INNER", "OUTER", "ON", "AS",
                "ORDER", "GROUP", "HAVING", "LIMIT", "OFFSET", "UNION"
        );
        return keywords.contains(word.toUpperCase());
    }
}