package club.model;

class BasicMembership extends Membership {

    public BasicMembership() {
        super();
        monthlyFee = 1000;
        type = "BASIC";
    }

    public BasicMembership(int months) {
        super(months);
        monthlyFee = 1000;
        type = "BASIC";
    }
}