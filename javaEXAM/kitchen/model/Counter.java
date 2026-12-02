package kitchen.model;
public abstract class Counter implements Runnable{
    private String name;
    private String[] items;
    private DaySales sales;
    public Counter(String name,String[] items,DaySales sales){
        this.name=name;
        this.items=items;
        this.sales=sales;
    }
    private int bills=0;
    private int rejected=0;
    private int amount=0;
    public abstract int extraCharge();
    public void run(){
        for(String item:items){
            try{
                int price=Menu.price(item)+extraCharge();
                try{
                    Thread.sleep(50);
                } catch(InterruptedException e){
                    Thread.currentThread().interrupt();
                    return;
                }
                int billNo=sales.issueBill(price);
                bills++;
                amount+=price;
                System.out.println(String.format("B%02d", billNo)+" "+name+" "+item+" Rs. "+price);
            } catch(ItemUnavailableException e){
                rejected++;
                System.out.println(name+" rejected: "+e.getMessage());
            }
        }
    }
    public String getName(){
        return name;
    }
    public int getBills(){
        return bills;
    }
    public int getRejected(){
        return rejected;
    }
    public int getAmount(){
        return amount;
    }
}

