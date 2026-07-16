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
try
{
WebUI.openBrowser('')

WebUI.navigateToUrl(GlobalVariable.URL) //IQA or Prod. Profile should be selected during execution

WebUI.maximizeWindow()

WebUI.setText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Login/input_Spring 2025_P101_COMPANY (10)'), 'KAT')

WebUI.setText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Login/input_OR CONTINUE WITH_P101_USERNAME (10)'),
	'ANANDBABU1')

WebUI.setEncryptedText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Login/input_New_P101_PASSWORD (10)'),
	'Ioqy8emDrxi5mkiNQATzxQ==')

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Login/button_Login (9)'))

//Audit Manager - Control
WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Home/span_ProcessPaaS_a-TreeView-toggle (4)'))

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Home/span_ARCPaaS_a-TreeView-toggle (4)'))

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Home/span_Audit Engagement_a-TreeView-toggle (1)'))

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Home/a_Control Management (1)'))

WebUI.setText(findTestObject('Object Repository/ARCPaaS/Page_Control Management/input_Create_R30311191639084016_search_field'), 
    '401k Control')

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Control Management/button_Go (1)'))

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Control Management/img (1)'))

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Control/span_Related Process (1)'))

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Control/span_Attachments (1)'))

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Control/span_Related Risks (1)'))

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Control/span_Control (1)'))

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Control/button_Cancel (1)'))

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Control Management/button_Remove Filter (1)'), FailureHandling.OPTIONAL)

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Manage Hierarchy/a_Inbox'))

WebUI.closeBrowser()
