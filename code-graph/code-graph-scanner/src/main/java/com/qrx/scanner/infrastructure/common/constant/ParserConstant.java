package com.qrx.scanner.infrastructure.common.constant;

/**
 * 解析器常量定义
 *
 * @author yourcompany
 * @since 0.1.0
 */
public final class ParserConstant {

    private ParserConstant() {
        throw new UnsupportedOperationException("Constant class cannot be instantiated");
    }

    /**
     * HTTP方法常量
     */
    public static final class HttpMethod {
        public static final String GET = "GET";
        public static final String POST = "POST";
        public static final String PUT = "PUT";
        public static final String DELETE = "DELETE";

        private HttpMethod() {
        }
    }

    /**
     * 文件后缀常量
     */
    public static final class FileSuffix {
        public static final String JAVA = ".java";
        public static final String TEST = "Test";
        public static final String TESTS = "Tests";

        private FileSuffix() {
        }
    }

    /**
     * 注解常量
     */
    public static final class Annotation {
        public static final String REST_CONTROLLER = "RestController";
        public static final String CONTROLLER = "Controller";
        public static final String SERVICE = "Service";
        public static final String MAPPER = "Mapper";
        public static final String REPOSITORY = "Repository";
        public static final String ENTITY = "Entity";
        public static final String TABLE = "Table";
        public static final String TRANSACTIONAL = "Transactional";
        public static final String REQUEST_MAPPING = "RequestMapping";
        public static final String GET_MAPPING = "GetMapping";
        public static final String POST_MAPPING = "PostMapping";
        public static final String PUT_MAPPING = "PutMapping";
        public static final String DELETE_MAPPING = "DeleteMapping";
        public static final String COLUMN = "Column";
        public static final String ID = "Id";

        private Annotation() {
        }
    }

    /**
     * 类名后缀常量
     */
    public static final class ClassSuffix {
        public static final String SERVICE_SUFFIX = "service";
        public static final String SERVICE_IMPL_SUFFIX = "serviceimpl";
        public static final String MAPPER_SUFFIX = "mapper";
        public static final String DAO_SUFFIX = "dao";
        public static final String REPOSITORY_SUFFIX = "repository";

        private ClassSuffix() {
        }
    }
}