public class OrderService {


    public int calculateDiscount(boolean isVip, int amount, boolean hasPromo) {

        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be greater than 0");
        }

        if (isVip) {
            return 15;
        }
        if (amount >= 5000 && hasPromo) {
            return 10;
        }
        if (amount >= 5000) {
            return 5;
        }
        return 0;
    }

    public boolean canBeCancelled(OrderStatus status) {
        return status == OrderStatus.NEW || status == OrderStatus.PAID;
    }

    public boolean canPlaceOrder(double amount, boolean isUserBlocked, int itemsCount) {
        if (isUserBlocked) {
            return false;
        }
        if (amount <= 0 || amount <500) {
            return false;
        }
        if (itemsCount <= 0) {
            return false;
        }
        return true;
    }

    }


