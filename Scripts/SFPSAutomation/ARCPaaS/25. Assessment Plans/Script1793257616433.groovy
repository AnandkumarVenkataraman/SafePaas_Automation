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
	'ANANDBABU1')

WebUI.setEncryptedText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Login/input_New_P101_PASSWORD (10)'),
	'Ioqy8emDrxi5mkiNQATzxQ==')

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Login/button_Login (9)'))

//Assessment Plans
WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Home/span_Help_a-TreeView-toggle (5)'))

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Home/span_Audit Manager_a-TreeView-toggle (6)'))

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Home/span_Analytics_a-TreeView-toggle (4)'))

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Home/a_Manage Assessments'))

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Assessment Plans/button_Create Task_R2026072327200010_column_2baf28'))

WebUI.setText(findTestObject('Object Repository/ARCPaaS/Page_Assessment Plans/input_Create Task_R2026072327200010_search_field'), 
    'AP3')

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Assessment Plans/button_Go'))
WebUI.delay(2)
WebUI.setText(findTestObject('Object Repository/ARCPaaS/Page_Assessment Plans/input_Create Task_R2026072327200010_search_field'), 
    'Draft')
WebUI.delay(2)
WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Assessment Plans/button_Go'))
WebUI.delay(2)
WebUI.takeScreenshot()
WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Assessment Plans/img_AP3, Draft_apex-edit-pencil'))
WebUI.delay(2)
WebUI.takeScreenshot()
WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Assessment Plan - General/span_Scope'))
WebUI.delay(2)
WebUI.takeScreenshot()
WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Assessment Plan - Scope/span_Scheduling'))
WebUI.delay(2)
WebUI.takeScreenshot()
WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Assessment Plan - Scheduling/span_Tasks'))
WebUI.delay(2)
WebUI.takeScreenshot()
WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Assessment Plan - Tasks/span_Additional Details'))
WebUI.delay(2)
WebUI.takeScreenshot()
WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Assessment Plan - Additional Details/span_Ownership'))
WebUI.delay(2)
WebUI.takeScreenshot()
WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Assessment Plan - Ownership/button_Cancel'))
WebUI.delay(2)
WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Assessment Plans/button_Remove Filter'), FailureHandling.OPTIONAL)
WebUI.delay(2)
WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Assessment Plans/button_Remove Filter'), FailureHandling.OPTIONAL)
WebUI.delay(2)
WebUI.takeScreenshot()
WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Assessment Plans/a_Inbox'))
WebUI.delay(2)
WebUI.closeBrowser()
