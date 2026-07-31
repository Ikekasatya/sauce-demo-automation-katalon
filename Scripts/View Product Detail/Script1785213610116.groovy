import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testng.keyword.TestNGBuiltinKeywords as TestNGKW
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys
import groovy.json.JsonSlurper
import org.openqa.selenium.WebElement
import com.kms.katalon.core.webui.common.WebUiCommonHelper

WebUI.openBrowser('')

WebUI.navigateToUrl('https://saucedemo.com/')

CustomKeywords.'authentication.AuthenticationKeyword.login'(username, password)

CustomKeywords.'product.productKeyword.viewProductDetail'(product)

//verifyProductDetail(expectedProductName,expectedProductPrice,expectedProductDesc)

verifyProductDetail(productDetail)

WebUI.closeBrowser()

//void verifyProductDetail(String expectedProductName, String expectedProductPrice, String expectedProductDesc ) {
//	
//	
//	
//    WebUI.verifyElementVisible(
//        findTestObject('Product Catalog Page/Product detail all', 
//			['product' : expectedProductName, 
//			 'price' : expectedProductPrice,
//			 'description' : expectedProductDesc] )
//    )
//}

void verifyProductDetail(String productDetail) {

    Map expected = new JsonSlurper().parseText(productDetail)

    WebUI.verifyElementPresent(
        findTestObject(
            'Product Catalog Page/Product detail all',
            [
                'product'    : expected.product,
                'description': expected.description,
                'price'      : expected.price
            ]
        ),
        5
    )
}