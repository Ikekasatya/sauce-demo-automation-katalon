package product

import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.checkpoint.Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.testcase.TestCase
import com.kms.katalon.core.testdata.TestData
import com.kms.katalon.core.testng.keyword.TestNGBuiltinKeywords as TestNGKW
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows

import internal.GlobalVariable

class productKeyword {
	 
	 private static final Map PRODUCT_MAP = [
		 backpack    : "Sauce Labs Backpack",
		 bike        : "Sauce Labs Bike Light",
		 tshirt_red  : "Test.allTheThings() T-Shirt (Red)",
		 jacket      : "Sauce Labs Fleece Jacket",
		 onesie      : "Sauce Labs Onesie",
		 tshirt_bolt : "Sauce Labs Bolt T-Shirt"
	 ]
	 
	 private static final Map PRODUCT_ACTION_MAP = [
		 backpack    : "add-to-cart-sauce-labs-backpack",
		 bike        : "add-to-cart-sauce-labs-bike-light",
		 tshirt_red  : "Test.allTheThings() T-Shirt (Red)",
		 jacket      : "add-to-cart-sauce-labs-fleece-jacket",
		 onesie      : "add-to-cart-sauce-labs-onesie",
		 tshirt_bolt : "add-to-cart-sauce-labs-bolt-t-shirt",
		 add_any : "add-to-cart",
		 remove_any : "remove"
	 ]
	 
	 
	 @Keyword
	 def viewProductList() {
		 waitProductListDisplayed()
	 }
 
	 @Keyword
	 def viewProductDetail(String product){
		 clickProductLink(product)
		 waitProductDetailDisplayed(product)
	 }

	 @Keyword
	 addProduct(String product){
		 clickAddOrRemoveProduct(product, "Add to cart")
	 }
	 @Keyword
	 removeProduct(product){
		 clickAddOrRemoveProduct(product, "Remove")
	 } 
	 @Keyword
	 sortProduct(sortType){
		 
	 }
	 @Keyword
	 backToProducts() {
		 
	 }
	 
	 /**
	  * Waits until the product list is displayed to ensure the page is fully loaded
	  * before interacting with any product items.
	  */
	 private def waitProductListDisplayed() {
	 	WebUI.waitForElementVisible(findTestObject('Procduct Catalog Page/Product List'), 10)
	 }
	 /**
	  * Clicks the specified product link to navigate to the product detail page.
	  *
	  * @param product - The name or identifier of the product to open.
	  */
	private def clickProductLink(String product) {
				
		WebUI.click(findTestObject(
			'Product Catalog Page/Product Link',
				['product': PRODUCT_MAP[product]]
    	))
	 }
	 
	 /**
	  * Waits until the product detail section is displayed to ensure the product
	  * detail page has loaded successfully.
	  */
	 private def waitProductDetailDisplayed(String product) {
		 
		 WebUI.waitForElementVisible(findTestObject(
			 'Product Catalog Page/Product Link',
				['product': PRODUCT_MAP[product]]), 5
			)
	 }
	 
	 /**
	  * Clicks the Add or Remove button for the specified product based on the
	  * provided action.
	  *
	  * @param product - The name or identifier of the product.
	  * @param action - The action to perform (e.g. 'add' or 'remove').
	  */
	 private def clickAddOrRemoveProduct(product, action) {
		 
		 
		 
		 WebUI.click(findTestObject(
			 'Procduct Catalog Page/Add and Remove Button',
			 	['product': PRODUCT_ACTION_MAP[product],
				 'action' : action
			    ]
				)
			)
	 }
	 
	 /**
	  * Waits until the Add/Remove button state is updated after the action is
	  * performed, ensuring the UI reflects the latest state.
	  */
	 private def waitAddRemoveButtonUpdated() {
	 }
	 	
	 /**
	  * Selects the specified product sorting option.
	  *
	  * @param sortType - The sorting option to apply.
	  */
	 private def selectSortType(sortType) {
		 
	 }
	 
	 /**
	  * Waits until the selected sorting option is applied and the product list
	  * is updated accordingly.
	  */
	 private def waitSortSelectionApplied() {
		 
	 }
	 
	 /**
	  * Clicks the Back to Products link to return to the product list page.
	  */
	 private def clickBackToProductLink() {
		 
	 }
}
