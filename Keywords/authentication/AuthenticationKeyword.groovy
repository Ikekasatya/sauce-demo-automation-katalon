package authentication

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

class AuthenticationKeyword {
	@Keyword
	def logout(){
	
		clickLogoutButton()
	}
		
	@Keyword
	def login(String username,String password) {
	
		fillCredential(username,password)
	
		clickLoginButton()	
	
		waitAuthenticationCompleted()
	
	}
	
	private def fillCredential(String username,String password) {
		WebUI.setText(findTestObject('Login Page/username_input_field'), username)
		WebUI.setText(findTestObject('Login Page/password_input_field'), password)		
		
	}
	
	private def clickLoginButton() {
		WebUI.click(findTestObject('Login Page/login_button'))
	}
	
	private def waitAuthenticationCompleted() {		
		
				
		if (WebUI.waitForElementVisible(findTestObject('Procduct Catalog Page/Product Page Tittle'),5)) {
					}
		else 
			WebUI.waitForElementVisible(findTestObject('Login Page/error login alert'),5)			
	} 
	
	private def clickLogoutButton() {
		WebUI.click(findTestObject('Procduct Catalog Page/Menu Button'))
		WebUI.click(findTestObject('Procduct Catalog Page/logout link'))
		WebUI.waitForElementVisible(findTestObject('Login Page/App Tittle'), 20)
	}
	
	
}
