package club.app;

public class Main {
    public static void main(String[] args) {

        Membership[] memberships = new Membership[4];

        memberships[0] = new Basic("Asha", 3);
        memberships[1] = new Basic("Ravi");
        memberships[2] = new Premium("Meera", 6);
        memberships[3] = new Premium("Karan", 12);

      
        for (Membership member : memberships) {
            System.out.println("Created: " + member.getReceipt());
        }
        try {
            Basic tina = new Basic("Tina", 0);
        } catch (FreezeLimitException e) {
            System.out.println("Rejected: " + e.getMessage());
        }

        String[] names = {"Meera", "Meera", "Karan", "Asha"};
        int[] days = {20, 15, 30, 10};

        for (int i = 0; i < names.length; i++) {

            for (Membership member : memberships) {

                if (member.getName().equals(names[i])) {

                    if (member instanceof Freezable) {

                        try {
                            ((Freezable) member).freeze(days[i]);

                            System.out.println(
                                member.getName() + ": frozen "
                                + days[i] + " day(s)."
                            );

                        } catch (FreezeLimitException e) {
                            System.out.println(
                                member.getName() + ": " + e.getMessage()
                            );
                        }

                    } else {
                        System.out.println(
                            member.getName()
                            + ": freezing not available for "
                            + member.getClass().getSimpleName()
                        );
                    }

                    break;
                }
            }
        }

        double total = 0;

        for (Membership member : memberships) {
            total += member.totalFee();
        }

        System.out.println(
            "Memberships created: " + Membership.getCreated()
            + " and Total fees: Rs. " + total
        );
    }
}
