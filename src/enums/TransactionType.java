package enums;

public enum TransactionType
{
    DEPOSIT("Deposit"),
    WITHDRAWAL("Withdrawal");

    private final String value;
    TransactionType(String displayName)
    {
        this.value = displayName;
    }

    public String getValue()
    {
        return value;
    }

}
