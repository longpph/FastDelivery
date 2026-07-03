class Order {
    String id;
    public Order(String id) { this.id = id; }

    public double calculateFee() { 
        return 15000;
    }
}

class ExpressOrder extends Order {
    public ExpressOrder(String id) { 
        super(id); 
    }

    @Override
    public double calculateFee() { 
        return 30000;
    }
}

class FeeCalculator {
    public double calculate(Order o) { 
        return o.calculateFee(); 
    }
}

public class FastDelivery {
    public static void main(String[] args) {
        FeeCalculator calc = new FeeCalculator();
        ExpressOrder o1 = new ExpressOrder("EXP_01");
        System.out.println("Test 1 - Đơn hỏa tốc: " + calc.calculate(o1));

        Order o2 = new ExpressOrder("EXP_02"); 
        
        System.out.println("Test 2 - Đơn hỏa tốc (Đã sửa lỗi): " + calc.calculate(o2));

        Order o3 = new Order("EXP_03");
        System.out.println("Test 3 - Đơn thường: " + calc.calculate(o3));

    }
}