class DeliveryCharges {

  
    public void calculateCost(double distance) {
        double cost = distance * 10;
        System.out.println("Basic Delivery:");
        System.out.println("Distance: " + distance + " km");
        System.out.println("Delivery Cost = ₹" + cost);
        System.out.println("-------------------------");
    }

    
    public void calculateCost(double distance, double priorityFee) {
        double cost = (distance * 10) + priorityFee;
        System.out.println("Premium Delivery:");
        System.out.println("Distance: " + distance + " km, Priority Fee: ₹" + priorityFee);
        System.out.println("Delivery Cost = ₹" + cost);
        System.out.println("-------------------------");
    }

   
    public void calculateCost(double distance, int numberOfOrders) {
        double baseCost = distance * 10;
        double discount = numberOfOrders * 5; 
        double finalCost = baseCost - discount;
        if (finalCost < 0) finalCost = 0;
        System.out.println("Group Delivery:");
        System.out.println("Distance: " + distance + " km, Orders: " + numberOfOrders);
        System.out.println("Base Cost = ₹" + baseCost + ", Discount = ₹" + discount);
        System.out.println("Final Delivery Cost = ₹" + finalCost);
        System.out.println("-------------------------");
    }

  
    public void calculateCost(double distance, double discountPercent, double freeThreshold) {
        double baseCost = distance * 10;
        if (baseCost >= freeThreshold) {
            System.out.println("Festival Special Delivery:");
            System.out.println("Base Cost = ₹" + baseCost);
            System.out.println("Congratulations! Free delivery (Order above ₹" + freeThreshold + ")");
            System.out.println("Final Delivery Cost = ₹0");
        } else {
            double discount = (baseCost * discountPercent) / 100;
            double finalCost = baseCost - discount;
            System.out.println("Festival Special Delivery:");
            System.out.println("Base Cost = ₹" + baseCost + ", Discount = " + discountPercent + "% = ₹" + discount);
            System.out.println("Final Delivery Cost = ₹" + finalCost);
        }
        System.out.println("-------------------------");
    }
}



public class FoodDeliveryApp {
    public static void main(String[] args) {
        DeliveryCharges delivery = new DeliveryCharges();

        delivery.calculateCost(5);                      
        delivery.calculateCost(5, 50.0);                 
        delivery.calculateCost(10, 3);                  
        delivery.calculateCost(8, 20.0, 100.0);          
    }
}