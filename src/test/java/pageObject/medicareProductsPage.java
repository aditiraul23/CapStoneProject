package pageObject;

	import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;

	public class medicareProductsPage {
	    WebDriver driver;

	    // Locators
	    private By productList = By.id("productList"); // replace locator

	    public medicareProductsPage(WebDriver driver) {
	        this.driver = driver;
	    }

	    // Methods
	    public void openProductListingPage() {
	        driver.get("http://localhost:8081/medicare/show/all/products"); // replace URL
	    }

	    public boolean isProductPresent(String productName) {
	        return driver.findElement(productList).getText().contains(productName);
	    }
	    
	    //product insertion
	    public void insertProductIntoDB() {
	        Connection conn = null;
	        PreparedStatement pstmt = null;

	        try {
	            // Load driver (optional for newer JDBC versions)
	            Class.forName("com.mysql.cj.jdbc.Driver");

	            // Connect to your medicare database
	            conn = DriverManager.getConnection(
	                "jdbc:mysql://localhost:8081/medicare/home", // DB URL
	                "root",                                // username
	                "Testing@123"                             // password
	            );

	            // SQL query for product insertion (taken from your script)
	            String sql = "INSERT INTO Product " +
	                         "(code, name, brand, description, unit_price, quantity, is_active, category_id, supplier_id, purchases, views) " +
	                         "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

	            pstmt = conn.prepareStatement(sql);

	            // Set values (example: Paracetamol product)
	            pstmt.setString(1, "PRDXYZ123TEST");              // code
	            pstmt.setString(2, "ParacetamolTest");                // name
	            pstmt.setString(3, "Cipla");                      // brand
	            pstmt.setString(4, "An antipyretic medicine.");   // description
	            pstmt.setBigDecimal(5, new BigDecimal("8.00"));  // unit_price
	            pstmt.setInt(6, 50);                              // quantity
	            pstmt.setBoolean(7, true);                        // is_active
	            pstmt.setInt(8, 1);                               // category_id (Antipyretics)
	            pstmt.setInt(9, 2);                               // supplier_id (Ravindra Jadeja)
	            pstmt.setInt(10, 0);                              // purchases
	            pstmt.setInt(11, 0);                              // views

	            int rows = pstmt.executeUpdate();

	            if (rows > 0) {
	                System.out.println("✅ Product inserted into DB successfully");
	            } else {
	                System.out.println("❌ Product insertion failed");
	            }

	        } catch (Exception e) {
	            e.printStackTrace();
	        } finally {
	            try {
	                if (pstmt != null) pstmt.close();
	                if (conn != null) conn.close();
	            } catch (Exception ex) {
	                ex.printStackTrace();
	            }
	        }
	    }

	}

