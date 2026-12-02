class PremiumMembership extends Membership {

    private static final double MONTHLY_FEE = 2500;

    public PremiumMembership(int months) {
        super(months);
    }

    @Override
    public String getType() {
        return "PREMIUM";
    }

    @Override
    public double totalFee() {
        double total = super.totalFee();

        if (months >= 6) {
            total = total - (total * 0.10);
        }

        return total;
    }
}
