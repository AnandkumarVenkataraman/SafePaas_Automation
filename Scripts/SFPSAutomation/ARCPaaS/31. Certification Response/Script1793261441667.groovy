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
import com.kms.katalon.core.util.KeywordUtil as KeywordUtil

WebUI.openBrowser('')
WebUI.delay(1)
WebUI.navigateToUrl(GlobalVariable.URL) //IQA or Prod. Profile should be selected during execution

WebUI.maximizeWindow()

WebUI.setText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Login/input_Spring 2025_P101_COMPANY (10)'), 'ATC2')

WebUI.setText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Login/input_OR CONTINUE WITH_P101_USERNAME (10)'),
	'ANANDBABU3')

WebUI.setEncryptedText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Login/input_New_P101_PASSWORD (10)'),
	'Ioqy8emDrxi5mkiNQATzxQ==')

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Login/button_Login (9)'))

//Certification Response
WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Home/a_Message Type (1)'))

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Home/a_Certification Response'))

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Home/a_CERT1 - AST1'))

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Certification Execution/span_Sign-off'))

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Certification Declaration/span_Reports'))

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Certification Reports/button_Back to Certification'))

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Certification Execution/button_Back'))

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_My Certifications/a_Inbox'))

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Home/button_Remove Filter (1)'), FailureHandling.OPTIONAL)

WebUI.closeBrowser()
