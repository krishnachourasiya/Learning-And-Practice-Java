public class PracticeStatement4 {
    public static void main(String[] args) {
        char foodType = 'N';
        int quantity = 2;
        int distance = 3;
        int bill;
        switch(foodType) {
            case 'V':
                if (quantity >= 1 && distance > 0) {
                    if (distance <= 3) {
                        bill = 12 * quantity;
                    } else if (distance <= 6) {
                        bill = (12 * quantity) + ((distance - 3) * 1);
                    } else {
                        bill = (12 * quantity) + 3 + ((distance - 6) * 2);
                    }
                    System.out.println(bill);
                } else {
                    System.out.println(-1);
                }   
                break;
            case 'N':
                if (quantity >= 1 && distance > 0) {
                    if (distance <= 3) {
                        bill = 15 * quantity;
                    } else if (distance <= 6) {
                        bill = (15 * quantity) + ((distance - 3) * 1);
                    } else {
                        bill = (15 * quantity) + 3 + ((distance - 6) * 2);
                    }
                    System.out.println(bill);
                } else {
                    System.out.println(-1);
                }
                break;
            default:
                System.out.println(-1);
                break;
        }
    }    
}
