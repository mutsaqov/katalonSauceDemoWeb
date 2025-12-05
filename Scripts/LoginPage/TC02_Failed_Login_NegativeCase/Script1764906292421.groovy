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

WebUI.openBrowser('')
WebUI.maximizeWindow()
WebUI.navigateToUrl(GlobalVariable.BaseUrl)
WebUI.waitForPageLoad(10)

//SCENARIO 1: FOR LOCKED USER
WebUI.setText(findTestObject('Object Repository/Page_Login_Obj/input_username'), GlobalVariable.Credential_Negative_User_Locked)
WebUI.setText(findTestObject('Object Repository/Page_Login_Obj/input_password'), GlobalVariable.Credential_General_Pass)
WebUI.click(findTestObject('Object Repository/Page_Login_Obj/btn_Login'))

//Error message Verfication
WebUI.waitForElementPresent(findTestObject('Object Repository/Page_Login_Obj/txt_ErrorMessage'),5)
String actualError = WebUI.getText(findTestObject('Object Repository/Page_Login_Obj/txt_ErrorMessage'))
WebUI.verifyMatch(actualError, GlobalVariable.Credential_ErrorMsg_Locked, false)

WebUI.refresh()
WebUI.waitForPageLoad(5)

//SCENARIO 2: FOR INVALID USERNAME
WebUI.setText(findTestObject('Object Repository/Page_Login_Obj/input_username'), GlobalVariable.Credential_Negative_User_Invalid)
WebUI.setText(findTestObject('Object Repository/Page_Login_Obj/input_password'), GlobalVariable.Credential_General_Pass)
WebUI.click(findTestObject('Object Repository/Page_Login_Obj/btn_Login'))

//Error message Verfication
WebUI.waitForElementPresent(findTestObject('Object Repository/Page_Login_Obj/txt_ErrorMessage'),5)
String actualError1 = WebUI.getText(findTestObject('Object Repository/Page_Login_Obj/txt_ErrorMessage'))
WebUI.verifyMatch(actualError1, GlobalVariable.Credential_ErrorMsg_Invalid, false)

WebUI.refresh()
WebUI.waitForPageLoad(5)

//SCENARIO 2: EMPTY PASSWORD FIELD AND HIT LOGIN BUTTON
WebUI.setText(findTestObject('Object Repository/Page_Login_Obj/input_username'), GlobalVariable.Credential_Positive_User)
WebUI.setText(findTestObject('Object Repository/Page_Login_Obj/input_password'), '')
WebUI.click(findTestObject('Object Repository/Page_Login_Obj/btn_Login'))

WebUI.waitForElementPresent(findTestObject('Object Repository/Page_Login_Obj/txt_ErrorMessage'),5)
String actualError2 = WebUI.getText(findTestObject('Object Repository/Page_Login_Obj/txt_ErrorMessage'))
WebUI.verifyMatch(actualError2, GlobalVariable.Credential_ErrorMsg_Empty, false)

WebUI.closeBrowser()