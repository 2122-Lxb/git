package Bank;

/*
 * 银行账户实体类
 * 封装账户的银行卡号、密码、用户名、手机号和存款余额
 */
public class User {

    /* 银行卡号 */  
    private String cardId;

    /* 银行卡密码 */
    private String cardPwd;

    /* 账户名 */
    private String userName;

    /* 手机号码 */
    private String call;

    /* 存款余额 */
    private double account;

    /*
     * 无参构造方法
     */
    public User() {
    }

    /*
     * 全参构造方法
     *
     * @param cardId   银行卡号
     * @param cardPwd  银行卡密码
     * @param userName 账户名
     * @param call     手机号码
     * @param account  存款余额
     */
    public User(String cardId, String cardPwd, String userName, String call, double account) {
        this.cardId = cardId;
        this.cardPwd = cardPwd;
        this.userName = userName;
        this.call = call;
        this.account = account;
    }

    /*
     * 获取银行卡号
     *
     * @return 银行卡号
     */
    public String getCardId() {
        return cardId;
    }

    /*
     * 设置银行卡号
     *
     * @param cardId 银行卡号
     */
    public void setCardId(String cardId) {
        this.cardId = cardId;
    }

    /*
     * 获取银行卡密码
     *
     * @return 银行卡密码
     */
    public String getCardPwd() {
        return cardPwd;
    }

    /*
     * 设置银行卡密码
     *
     * @param cardPwd 银行卡密码
     */
    public void setCardPwd(String cardPwd) {
        this.cardPwd = cardPwd;
    }

    /*
     * 获取账户名
     *
     * @return 账户名
     */
    public String getUserName() {
        return userName;
    }

    /*
     * 设置账户名
     *
     * @param userName 账户名
     */
    public void setUserName(String userName) {
        this.userName = userName;
    }

    /*
     * 获取手机号码
     *
     * @return 手机号码
     */
    public String getCall() {
        return call;
    }

    /*
     * 设置手机号码
     *
     * @param call 手机号码
     */
    public void setCall(String call) {
        this.call = call;
    }

    /*
     * 获取存款余额
     *
     * @return 存款余额
     */
    public double getAccount() {
        return account;
    }

    /*
     * 设置存款余额
     *
     * @param account 存款余额
     */
    public void setAccount(double account) {
        this.account = account;
    }
}