package Bank;

/*
 * 模拟银行存取款业务 - 程序入口
 * 创建 Bank 对象并启动银行系统
 */
public class Main {
    /**
     * 程序入口方法
     * 创建 Bank 对象并调用 start 方法启动银行系统
     * @param args 命令行参数（未使用）
     */
    public static void main(String[] args) {
        Bank bank = new Bank();
        bank.start();
    }
}