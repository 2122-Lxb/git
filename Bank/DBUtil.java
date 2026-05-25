package Bank;

import java.util.HashMap;
import java.util.Map;

/*
 * 数据库工具类
 * 使用 Map 集合模拟银行系统中的账户信息，相当于数据库功能
 * 提供获取单个账户和获取所有账户的方法
 */
public class DBUtil {

    /* 使用 HashMap 存储账户信息，key 为银行卡号，value 为账户对象 */
    private static Map<String, User> userMap = new HashMap<>();

    /*
     * 静态初始化块：在类加载时初始化预设的账户数据
     */
    static {
        // 预设账户1
        User user1 = new User("6222021234567890", "123456", "张三", "13800138001", 50000.0);
        // 预设账户2
        User user2 = new User("6222029876543210", "654321", "李四", "13800138002", 30000.0);
        // 预设账户3
        User user3 = new User("6222021111222333", "111111", "王五", "13800138003", 10000.0);

        userMap.put(user1.getCardId(), user1);
        userMap.put(user2.getCardId(), user2);
        userMap.put(user3.getCardId(), user3);
    }

    /*
     * 根据银行卡号获取单个账户信息
     *
     * @param cardId 银行卡号
     * @return 对应的 User 对象，如果不存在则返回 null
     */
    public static User getUser(String cardId) {
        return userMap.get(cardId);
    }

    /*
     * 获取所有账户信息
     *
     * @return 包含所有账户信息的 Map 集合
     */
    public static Map<String, User> getAllUsers() {
        return userMap;
    }
}