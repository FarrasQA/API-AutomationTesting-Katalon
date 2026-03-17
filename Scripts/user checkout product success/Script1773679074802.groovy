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

WebUI.openBrowser(GlobalVariable.baseUrl)

WebUI.sendKeys(findTestObject('saucedemo-login-page/field-username'), GlobalVariable.username)

WebUI.sendKeys(findTestObject('saucedemo-login-page/field-password'), GlobalVariable.password)

WebUI.click(findTestObject('saucedemo-login-page/btn-login'))

String alertText = WebUI.getAlertText()

WebUI.verifyMatch(alert, 'Change your password', false)

WebUI.acceptAlert()

WebUI.click(findTestObject('saucedemo-checkout/btn-add-to-cart'))

WebUI.click(findTestObject('saucedemo-checkout/btn-cart'))

WebUI.verifyTextPresent('Your Cart', false)

WebUI.click(findTestObject('saucedemo-checkout/btn-checkout'))

WebUI.verifyTextPresent('Checkout: Your Information', false)

WebUI.sendKeys(findTestObject('saucedemo-checkout/field-first-name'), GlobalVariable.firstname)

WebUI.sendKeys(findTestObject('saucedemo-checkout/field-last-name'), GlobalVariable.lastname)

WebUI.sendKeys(findTestObject('saucedemo-checkout/field-postal-code'), GlobalVariable.postalCode)

WebUI.click(findTestObject('saucedemo-checkout/btn-continue'))

WebUI.verifyTextPresent('Checkout: Overview', false)

WebUI.click(findTestObject('saucedemo-checkout/btn-finish'))

WebUI.verifyTextPresent('Thank you for your order!', false)

WebUI.closeBrowser()

