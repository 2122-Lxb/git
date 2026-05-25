package Bank;

import java.util.Scanner;

/*
 * 银行业务处理类
 * 负责处理网上银行的登录、存款、取款和显示余额等所有业务逻辑
 */
public class Bank {

    /* 当前登录的用户 */
    private User currentUser;

    /* 键盘输入扫描器 */
    private Scanner scanner;

    /*
     * 构造方法，初始化 Scanner
     */
    public Bank() {
        scanner = new Scanner(System.in);
    }

    /*
     * 启动银行系统
     */
    public void start() {
        System.out.println("========== 欢迎使用模拟银行系统 ==========");
        System.out.println();

        if (login()) {
            operate();
        }
    }

    /*
     * 用户登录方法
     * 验证用户输入的银行卡号和密码是否正确
     *
     * @return 登录成功返回 true，否则返回 false
     */
    private boolean login() {
        while (true) {
            System.out.println("请输入银行卡号：");
            String cardId = scanner.nextLine();

            System.out.println("请输入银行卡密码：");
            String cardPwd = scanner.nextLine();

            // 从数据库中查找账户
            User user = DBUtil.getUser(cardId);

            // 验证卡号是否存在及密码是否正确
            if (user != null && user.getCardPwd().equals(cardPwd)) {
                currentUser = user;
                System.out.println();
                System.out.println("登录成功！当前登录的账户名：" + currentUser.getUserName());
                System.out.println();
                return true;
            } else {
                System.out.println();
                System.out.println("卡号或密码错误，请重新输入！");
                System.out.println();
            }
        }
    }

    /*
     * 操作选择与执行方法
     * 提供存款、取款、余额查询和退出功能
     */
    private void operate() {
        while (true) {
            // 显示操作菜单
            System.out.println("========== 请选择操作类型 ==========");
            System.out.println("        存款：1");
            System.out.println("        取款：2");
            System.out.println("        余额：3");
            System.out.println("        退出：0");
            System.out.println("==================================");
            System.out.println();

            System.out.println("请输入操作类型编号：");
            String choice = scanner.nextLine();
            System.out.println();

            switch (choice) {
                case "1":
                    deposit();
                    break;
                case "2":
                    withdraw();
                    break;
                case "3":
                    showBalance();
                    break;
                case "0":
                    exit();
                    return;
                default:
                    System.out.println("输入有误，请重新输入正确的操作类型编号！");
                    System.out.println();
                    break;
            }

            System.out.println("按回车键继续...");
            scanner.nextLine();
        }
    }

    /*
     * 存款方法
     * 用户输入存款金额，校验金额合理性后执行存款操作
     */
    private void deposit() {
        System.out.println("请输入存款金额：");
        double amount = 0;

        try {
            amount = Double.parseDouble(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("输入金额格式有误，请重新选择操作！");
            System.out.println();
            return;
        }

        // 判断金额是否合理（必须大于0）
        if (amount <= 0) {
            System.out.println("存款金额必须大于0，请重新选择操作！");
            System.out.println();
            return;
        }

        // 执行存款：余额增加
        currentUser.setAccount(currentUser.getAccount() + amount);
        System.out.println("存款成功！当前账户余额：" + currentUser.getAccount() + " 元");
        System.out.println();
    }

    /*
     * 取款方法
     * 用户输入取款金额，校验金额合理性及余额是否充足后执行取款操作
     */
    private void withdraw() {
        System.out.println("请输入取款金额：");
        double amount = 0;

        try {
            amount = Double.parseDouble(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("输入金额格式有误，请重新选择操作！");
            System.out.println();
            return;
        }

        // 判断金额是否合理（必须大于0）
        if (amount <= 0) {
            System.out.println("取款金额必须大于0，请重新选择操作！");
            System.out.println();
            return;
        }

        // 判断余额是否充足
        if (amount > currentUser.getAccount()) {
            System.out.println("余额不足，取款失败！");
            System.out.println();
            return;
        }

        // 执行取款：余额减少
        currentUser.setAccount(currentUser.getAccount() - amount);
        System.out.println("取款成功！当前账户余额：" + currentUser.getAccount() + " 元");
        System.out.println();
    }

    /*
     * 显示当前账户余额
     */
    private void showBalance() {
        System.out.println("当前账户余额：" + currentUser.getAccount() + " 元");
        System.out.println();
    }

    /*
     * 退出系统
     */
    private void exit() {
        System.out.println("感谢使用模拟银行系统，再见！");
        scanner.close();
    }
}