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

//Ad Hoc Task
WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Home/span_Help_a-TreeView-toggle (7)'))

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Home/span_Audit Manager_a-TreeView-toggle (8)'))

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Home/span_Analytics_a-TreeView-toggle (5)'))

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Home/a_Manage Assessments (1)'))

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Assessment Plans/button_Create Task'))

WebUI.selectOptionByValue(findTestObject('Object Repository/ARCPaaS/Page_Create Task/select_- Select Plan -AP1_OCT31AP2AP3AP4AP__9f9d4a'), 
    '10', true)

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Create Task/button_Create Task'))

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Assessment Plans/button_Task created successfully_t-Button t_6712bf'))

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Assessment Plans/button_Create Task'))

WebUI.selectOptionByValue(findTestObject('Object Repository/ARCPaaS/Page_Create Task/select_- Select Plan -AP1_OCT31AP2AP3AP4AP__9f9d4a'), 
    '10', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/ARCPaaS/Page_Create Task/select_-YesNo'), 'N', true)

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Create Task/span_Scope'))

WebUI.selectOptionByValue(findTestObject('Object Repository/ARCPaaS/Page_Create Task/select_- Select -AssetControlProcessRegulation'), 
    'Asset', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/ARCPaaS/Page_Create Task/select_- Select -ControlProcessRegulation'), 
    'Control', true)

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Create Task/button_Add Scope'))

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Create Task/li_(Value Required)_apex-item-multi-item'))

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Create Task/li_AM7'))

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Create Task/button_Add Scope (1)'))

WebUI.doubleClick(findTestObject('Object Repository/ARCPaaS/Page_Create Task/td_-'))

WebUI.setText(findTestObject('Object Repository/ARCPaaS/Page_Create Task/input_CONTROL1_C2026081400284406'), '1')

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Create Task/button_Save Scope'))

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Create Task/button_Test Procedures_P284_TEST_PROCEDURE__751497'))

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Create Task/li_Is the Financial application re-certified'))

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Create Task/button_Add Test Procedures'))

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Create Task/span_Tasks'))

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Create Task/button_Add Task'))

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Create Task/button_(Value Required)_P285_TASK_SCOPE_lov_btn'))

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Create Task/li_AM7  CONTROL1'))

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Create Task/button_Organizations_P285_ORGANIZATIONS_lov_btn'))

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Create Task/li_Test Entity 1_ATC2'))

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Create Task/button_(Value Required)_P285_OWNER_ID_lov_btn'))

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Create Task/li_ANANDBABU3'))

WebUI.setText(findTestObject('Object Repository/ARCPaaS/Page_Create Task/input_(Value Required)_P285_TASK_NAME'), 'TESTTASK_V1')

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Create Task/button_Add Task (1)'))

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Create Task/button_Create Task'))

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Assessment Plans/button_Task created successfully_t-Button t_6712bf'))

WebUI.closeBrowser()

