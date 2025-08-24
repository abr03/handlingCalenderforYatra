package com.yatraCalender;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * 
 */
public class yatraCalender {
	public static void main(String[] args) {
		 ChromeOptions opt = new ChromeOptions();
	     opt.addArguments("--disable-notifications");
	         WebDriver driver = new ChromeDriver(opt);
	         driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	         driver.manage().window().maximize();
	         driver.get("https://www.yatra.com");

	         WebDriverWait wait= new WebDriverWait(driver,Duration.ofSeconds(10));
	         By dismissIcon=  By.xpath("(//img[@alt='cross'])[1]");
	         By DepartureDate= By.xpath("//div[@role='button' and @aria-label='Departure Date inputbox']");
	         closePopUp(driver, dismissIcon);

	         WebElement selectDeparture= wait.until(ExpectedConditions.elementToBeClickable(DepartureDate));
	         selectDeparture.click();

	       WebElement currentMonth=  selectTheMonthFromCalender(wait,0);
	       WebElement NextMonth=      selectTheMonthFromCalender(wait,1);

	      //   Thread.sleep(2000);


	       String LowsestFareCurrentMonth =  getMeLowestPrice(currentMonth);
	       String LowestFareNextMonth=  getMeLowestPrice(NextMonth);
	         System.out.println("Lowset Fare for currentMonth:"+ LowsestFareCurrentMonth);
	         System.out.println("Lowset Fare for NextMonth:"+LowestFareNextMonth);


	         compareTwoMonthPrices(LowsestFareCurrentMonth,LowestFareNextMonth);

	         if(driver!=null){
	             System.out.println("Execution is completed: Closing session");
	             driver.quit();
	         }


	     }

	

	
     public static void closePopUp(WebDriver driver, By dismissIcon) {
         try{
           if(  !(driver.findElements(dismissIcon).isEmpty())){

               System.out.println("Pop is visible ");
               driver.findElement(dismissIcon).click();
             }
         }catch (Exception e){
             System.out.println("Pop was not visible "+e.getMessage());
         }
     }


     public static String getMeLowestPrice(WebElement monthElement) {
         By dateLocator=By.xpath(".//span[contains(@class,\'custom-day-content\')]");


         List<WebElement>AugPriceList=  monthElement.findElements(dateLocator);
         int lowestPrice= Integer.MAX_VALUE;

         WebElement dates=null;
         for(WebElement price : AugPriceList){
             // System.out.println(price.getText());
             String datePrice= price.getText().replace("₹","").replace(",","").trim();
             //  System.out.println(datePrice);
             //if(!datePrice.isEmpty() && datePrice.matches("\\d+"))
             if(datePrice.length()>0)
             {
                 int monthFares=  Integer.parseInt(datePrice);
                 if(monthFares<lowestPrice){
                     lowestPrice =monthFares;
                     dates=price;

                 }

             }
         }
        // System.out.println(lowestPrice);
         //  WebElement dateElement=  dates.findElement(By.xpath("//span[contains(@class,'custom-day-content')]/ancestor::*[@role='option']"));
         WebElement dateElement=  dates.findElement(By.xpath(".//../.."));
        String result= dateElement.getAttribute("aria-label")+"---Price is Rs "+ lowestPrice;
        return result;
     }

     public static WebElement selectTheMonthFromCalender(WebDriverWait wait, int index) {
        By MonthList= By.xpath("//div[@class='react-datepicker__month-container']");
         List<WebElement>listOfMonths= wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(MonthList));
         List<WebElement>calenderMonths=wait.until(ExpectedConditions.visibilityOfAllElements(listOfMonths));
         WebElement monthCalender=calenderMonths.get(index);
         return monthCalender;

     }

   /*  public static int compareTwoMonthPrices(WebElement element){
        String month= getMeLowestPrice(element);
        String monthsfare=month.substring(month.length()-4);
         return Integer.parseInt(monthsfare);
     }
*/
     public static void compareTwoMonthPrices(String currentMonth, String nextMonth){
         int currentMonthRs=currentMonth.indexOf("Rs");
         int NextMonthRs=nextMonth.indexOf("Rs");
         String currentMonthPrice= currentMonth.substring(currentMonthRs+3);
         String NextMonthPrice= nextMonth.substring(NextMonthRs+3);

         int currentFare=  Integer.parseInt(currentMonthPrice);
         int NextMonthFare=  Integer.parseInt(NextMonthPrice);

          if(currentFare<NextMonthFare){
              System.out.println("current price is less:"+currentFare);
          } else if (currentFare==NextMonthFare) {
              System.out.println("both are same Choose whatever u want !:");

          } else {
              System.out.println("Next Month Fare is less");
          }

     }

}
