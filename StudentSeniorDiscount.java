 class StudentSeniorDiscount implements Discountable {
    private static final double RATE = 0.20;

     
      @Override
       public double applyDiscount(double amt) {
         return amt * RATE;
         
    }



   
}
