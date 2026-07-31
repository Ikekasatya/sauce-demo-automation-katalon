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
import com.kms.katalon.core.webui.keyword.internal.WebUIAbstractKeyword
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows

import internal.GlobalVariable

class productKeyword {
	 
	 public static final Map PRODUCT_MAP = [
		 backpack    : "Sauce Labs Backpack",
		 bike        : "Sauce Labs Bike Light",
		 tshirt_red  : "Test.allTheThings() T-Shirt (Red)",
		 jacket      : "Sauce Labs Fleece Jacket",
		 onesie      : "Sauce Labs Onesie",
		 tshirt_bolt : "Sauce Labs Bolt T-Shirt"
	]
	 
	 private static final Map PRODUCT_ACTION_MAP = [
		 backpack    : "sauce-labs-backpack",
		 bike        : "sauce-labs-bike-light",
		 tshirt_red  : "test.allthethings()-t-shirt-(red)",
		 jacket      : "sauce-labs-fleece-jacket",
		 onesie      : "sauce-labs-onesie",
		 tshirt_bolt : "sauce-labs-bolt-t-shirt",
	 ]
	 
	 private static final Map ACTION_MAP = [
		 Add : "add-to-cart",
		 Remove : "remove",
	 ]
	 
	 private static final String ADD = "Add"
	 private static final String REMOVE = "Remove"
	 
	 
	 @Keyword
	 def viewProductList() {
		 waitProductListDisplayed()
	 }
 
	 @Keyword
	 def viewProductDetail(String product){
		 clickProductLink(product)
		 waitProductDetailDisplayed()
	 }

	 @Keyword
	 def addProduct(String product){
		 clickAddOrRemoveProduct(product, ADD)
		 waitAddRemoveButtonUpdated(product,ADD)
	 }
	 @Keyword
	 def removeProduct(String product){
		 clickAddOrRemoveProduct(product, REMOVE)
		 waitAddRemoveButtonUpdated(product,REMOVE)
	 } 
	 @Keyword
	 def sortProduct(String sortType){
		 selectSortType(sortType)
		 waitSortSelectionApplied(sortType)
		 
	 }
	 @Keyword
	 def backToProducts() {
		 clickBackToProductLink()
		 waitProductListDisplayed()
		 
	 }
	 
	 /**
	  * Waits until the product list is displayed to ensure the page is fully loaded
	  * before interacting with any product items.
	  */
	 private void waitProductListDisplayed() {
	 	WebUI.waitForElementVisible(findTestObject('Product Catalog Page/Product List'), 10)
	 }
	 
	 /**
	  * Clicks the specified product link to navigate to the product detail page.
	  *
	  * @param product - The name or identifier of the product to open.
	  */	 
	private void clickProductLink(String product) {
		WebUI.click(findTestObject(
			'Product Catalog Page/Product Link',
				['product': PRODUCT_MAP[product]]
    	 )
		)
	 }
	 
	 /**
	  * Waits until the product detail section is displayed to ensure the product
	  * detail page has loaded successfully.
	  */
	 private void waitProductDetailDisplayed() {
		 
		 WebUI.waitForElementVisible(findTestObject('Product Catalog Page/Product detail container'), 5)
	 }
	 
	 
	 private TestObject resolveProductActionButton(String product, String action) {
		 if (WebUI.waitForElementPresent(findTestObject('Product Catalog Page/Product List'),1)) {
			  return findTestObject('Product Catalog Page/Add and Remove Button',
				  ['product': PRODUCT_ACTION_MAP[product], 'action' : ACTION_MAP[action] ]
				  )
		 }
		 else
			  return findTestObject('Product Catalog Page/Add Remove Button Detail Page',
				  ['action' : action]
				  ) 
	 }
	 
	 /**
	  * Clicks the Add or Remove button for the specified product based on the
	  * provided action.
	  *
	  * @param product - The name or identifier of the product.
	  * @param action - The action to perform (e.g. 'add' or 'remove').
	  */	 
	 private void clickAddOrRemoveProduct(String product, String action) {
	 
		 WebUI.click(resolveProductActionButton(product, action))    	 
	}
	
	
	
	 /**
	  * Waits until the Add/Remove button state is updated after the action is
	  * performed, ensuring the UI reflects the latest state.
	  */
	 private def waitAddRemoveButtonUpdated(product, action) {
		 
		 if (action == ADD) {
			 WebUI.waitForElementVisible(resolveProductActionButton(product, REMOVE), 2)
		 }
		 else 
			 WebUI.waitForElementVisible(resolveProductActionButton(product, ADD), 2)
	  }
	 	

	 /**
	  * Selects the specified product sorting option.
	  *
	  * @param sortType - The sorting option to apply.
	  */
	 private def selectSortType(sortType) {
		 WebUI.click(findTestObject('Product Catalog Page/Sorting Container'))
		 WebUI.click(findTestObject('Product Catalog Page/Sorting Option',
			 ['sortType' : sortType]
			 )
		)
		 
	 }
	 
	 /**
	  * Waits until the selected sorting option is applied and the product list
	  * is updated accordingly.
	  */
	 private def waitSortSelectionApplied(sortType) {
		 WebUI.waitForElementVisible(findTestObject('Product Catalog Page/Active Sorting Option',
			 ['sortType' : sortType]), 1
		 )
	 }
	 
	 /**
	  * Clicks the Back to Products link to return to the product list page.
	  */
	 private def clickBackToProductLink() {
		 WebUI.click(findTestObject('Product Catalog Page/Back To Product Link'))
	 }
	 
}
