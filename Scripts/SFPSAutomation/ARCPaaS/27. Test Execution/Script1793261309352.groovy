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

//Test Execution
WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Home/a_Message Type'))

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Home/a_Test Execution'))

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Home/a_TESTTASK_V1'))

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Test Execution/button_Breadcrumb_t-Button t-Button--noUI t_c90c1f'), FailureHandling.OPTIONAL)

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Test Execution/a_CONTROL1'))

WebUI.selectOptionByValue(findTestObject('Object Repository/ARCPaaS/Page_Control  Process Assessment/select_-YesNo'), 'Y', 
    true)

WebUI.selectOptionByValue(findTestObject('Object Repository/ARCPaaS/Page_Control  Process Assessment/select_-Designed EffectivelyNot Designed Ef_9bcdfa'), 
    'Designed Effectively', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/ARCPaaS/Page_Control  Process Assessment/select_-Operating EffectivelyNot Operating _cfc873'), 
    'Not Operating Effectively', true)

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Control  Process Assessment/button_Save'))

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Control  Process Assessment/button_Item assessment saved_t-Button t-But_9ec423'))

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Control  Process Assessment/button_Cancel'))

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Test Execution/button_Breadcrumb_t-Button t-Button--noUI t_c90c1f'), FailureHandling.OPTIONAL)

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Test Execution/button_Close'))

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Assessment Plans/a_Inbox (1)'))

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Home/button_Remove Filter'), FailureHandling.OPTIONAL)

WebUI.closeBrowser()

