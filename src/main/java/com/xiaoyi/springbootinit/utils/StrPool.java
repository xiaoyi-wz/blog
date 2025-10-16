package com.xiaoyi.springbootinit.utils;

/**
 * 常用字符串常量池
 * <p>
 * 命名规范：
 * - SYMBOL_XXX：符号类
 * - ENCODING_XXX：字符编码
 * - ENV_XXX：环境标识
 * - TYPE_NAME_XXX：Java 类型全限定名
 * - MIME_XXX：MIME 类型
 * - HTTP_METHOD_XXX：HTTP 方法
 * - PATH_XXX：路径相关
 * - OTHER：其他通用常量
 *
 * @author xiaoyi
 */
public interface StrPool {

    // ==================== 符号类 ====================
    String SYMBOL_AMPERSAND = "&";
    String SYMBOL_AND = "and";
    String SYMBOL_AT = "@";
    String SYMBOL_ASTERISK = "*"; // 统一用 ASTERISK，移除 STAR
    String SYMBOL_BACK_SLASH = "\\";
    String SYMBOL_COLON = ":";
    String SYMBOL_COMMA = ",";
    String SYMBOL_DASH = "-";
    String SYMBOL_DOLLAR = "$";
    String SYMBOL_DOT = ".";
    String SYMBOL_DOTDOT = "..";
    String SYMBOL_EMPTY = "";
    String SYMBOL_EQUALS = "=";
    String SYMBOL_EXCLAMATION_MARK = "!";
    String SYMBOL_HASH = "#";
    String SYMBOL_HAT = "^";
    String SYMBOL_LEFT_BRACE = "{";
    String SYMBOL_BRACE = "{}";
    String SYMBOL_LEFT_BRACKET = "(";
    String SYMBOL_LEFT_CHEV = "<";
    String SYMBOL_NEWLINE = "\n";
    String SYMBOL_PIPE = "|";
    String SYMBOL_PLUS = "+";
    String SYMBOL_QUESTION_MARK = "?";
    String SYMBOL_QUOTE = "\"";
    String SYMBOL_RETURN = "\r";
    String SYMBOL_TAB = "\t";
    String SYMBOL_RIGHT_BRACE = "}";
    String SYMBOL_RIGHT_BRACKET = ")";
    String SYMBOL_RIGHT_CHEV = ">";
    String SYMBOL_SEMICOLON = ";";
    String SYMBOL_SINGLE_QUOTE = "'";
    String SYMBOL_BACKTICK = "`";
    String SYMBOL_SPACE = " ";
    String SYMBOL_TILDA = "~";
    String SYMBOL_LEFT_SQ_BRACKET = "[";
    String SYMBOL_RIGHT_SQ_BRACKET = "]";
    String SYMBOL_UNDERSCORE = "_";
    String SYMBOL_CRLF = "\r\n";

    // ==================== 文件扩展名 ====================
    String EXT_CLASS = ".class";
    String EXT_JAVA = ".java";
    String EXT_XML = ".xml";
    String EXT_JSON = ".json";
    String EXT_YAML = ".yaml";
    String EXT_YML = ".yml";
    String EXT_PROPERTIES = ".properties";

    // ==================== 字符编码 ====================
    String ENCODING_UTF_8 = "UTF-8";
    String ENCODING_GBK = "GBK";
    String ENCODING_US_ASCII = "US-ASCII";
    String ENCODING_ISO_8859_1 = "ISO-8859-1";

    // ==================== 环境标识 ====================
    String ENV_TEST = "test";
    String ENV_PROD = "prod";
    String ENV_DEV = "dev";
    String ENV_LOCAL = "local";

    // ==================== 布尔/数字字符串 ====================
    String BOOL_TRUE = "true";
    String BOOL_FALSE = "false";
    String NUM_ONE = "1";
    String NUM_ZERO = "0";
    String CHAR_Y = "y";
    String CHAR_N = "n";
    String WORD_YES = "yes";
    String WORD_NO = "no";

    // ==================== 状态/通用词 ====================
    String STATUS_OK = "ok";
    String STATUS_ON = "on";
    String STATUS_OFF = "off";
    String VALUE_NULL = "null";
    String VALUE_UNKNOWN = "unknown";

    // ==================== 模板/占位符 ====================
    String PLACEHOLDER_DOLLAR_BRACE = "${";
    String PLACEHOLDER_HASH_BRACE = "#{";

    // ==================== HTML 转义 ====================
    String HTML_NBSP = "&nbsp;";
    String HTML_AMP = "&amp;";
    String HTML_QUOTE = "&quot;";
    String HTML_LT = "&lt;";
    String HTML_GT = "&gt;";

    // ==================== Java 类型全限定名 ====================
    String TYPE_NAME_STRING = "java.lang.String";
    String TYPE_NAME_LONG = "java.lang.Long";
    String TYPE_NAME_INTEGER = "java.lang.Integer";
    String TYPE_NAME_SHORT = "java.lang.Short";
    String TYPE_NAME_DOUBLE = "java.lang.Double";
    String TYPE_NAME_FLOAT = "java.lang.Float";
    String TYPE_NAME_BOOLEAN = "java.lang.Boolean";
    String TYPE_NAME_SET = "java.util.Set";
    String TYPE_NAME_LIST = "java.util.List";
    String TYPE_NAME_COLLECTION = "java.util.Collection";
    String TYPE_NAME_DATE = "java.util.Date";
    String TYPE_NAME_LOCAL_DATE_TIME = "java.time.LocalDateTime";
    String TYPE_NAME_LOCAL_DATE = "java.time.LocalDate";
    String TYPE_NAME_LOCAL_TIME = "java.time.LocalTime";

    // ==================== MIME 类型 ====================
    String MIME_APPLICATION_JSON = "application/json";
    String MIME_APPLICATION_JSON_UTF8 = "application/json; charset=utf-8";
    String MIME_TEXT_PLAIN = "text/plain";
    String MIME_TEXT_HTML = "text/html";
    String MIME_APPLICATION_XML = "application/xml";
    String MIME_MULTIPART_FORM_DATA = "multipart/form-data";

    // ==================== HTTP 方法 ====================
    String HTTP_METHOD_GET = "GET";
    String HTTP_METHOD_POST = "POST";
    String HTTP_METHOD_PUT = "PUT";
    String HTTP_METHOD_DELETE = "DELETE";
    String HTTP_METHOD_PATCH = "PATCH";
    String HTTP_METHOD_HEAD = "HEAD";
    String HTTP_METHOD_OPTIONS = "OPTIONS";

    // ==================== 路径/分隔符 ====================
    String PATH_SEPARATOR_UNIX = "/"; // Unix 风格路径分隔符
    String PATH_SEPARATOR_WINDOWS = "\\"; // Windows 风格（注意转义）
    String PATH_SEPARATOR = "/"; // 默认使用 Unix 风格（Java 内部统一处理）
    String PATH_DOT = ".";
    String PATH_DOTDOT = "..";
    String PATH_ROOT = "/";

    // ==================== 树形结构默认值 ====================
    String TREE_DEFAULT_ROOT_PATH = SYMBOL_COMMA; // 逗号分隔的路径，如 ",1,2,3,"
    Long TREE_DEFAULT_PARENT_ID = 0L;

    // ==================== 其他 ====================
    String DEFAULT_CONTENT_TYPE = MIME_APPLICATION_JSON_UTF8;
}