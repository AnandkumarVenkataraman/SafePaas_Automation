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
	'ATC2ADMIN')

WebUI.setEncryptedText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Login/input_New_P101_PASSWORD (10)'),
	'h6b/pvPBUoxjNaopuz6tZw==')

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Login/button_Login (9)'))

//Issue Workflow
WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Home/span_SafeInsight_a-TreeView-toggle (1)'))

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Home/span_Company Settings_a-TreeView-toggle (1)'))

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Home/a_Manage Workflow (1)'))

WebUI.selectOptionByValue(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/select_- Please select one -ARCPaaSEnterpri_4ddf80 (1)'), 
    'ARC', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/select_- Please select one -Assessment Plan_99e288 (1)'), 
    'ISSUE', true)

WebUI.setText(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/input_Manage Workflow - Level 1_wfReport_se_6de8f3 (1)'), 
    'ISSUE_OCT31_v5')

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/button_Go (1)'))

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/i_NA_fa fa-wrench (1)'))

WebUI.selectOptionByValue(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/select_- Please select any -CancelEscalationReassignReminder (20)'), 
    'CANCEL', true)

WebUI.setText(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/textarea_(Value Required)_P35_ACTION_COMMENTS'), 
    'test')

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/button_Cancel (12)'))

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/i_NA_fa fa-wrench (1)'))

WebUI.selectOptionByValue(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/select_- Please select any -CancelEscalationReassignReminder (21)'), 
    'ESCALATION', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/select_- Please select any -Anand babu1'), 
    '130857', true)

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/button_Submit (10)'))

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/i_NA_fa fa-wrench (1)'))

WebUI.selectOptionByValue(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/select_- Please select any -CancelEscalationReassignReminder (22)'), 
    'REASSIGN', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/select_- Please select any -Approver - Anan_1c2cec'), 
    'APPROVER:130857', true)

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/button_New Approver_P35_NEW_APPROVER_lov_btn'))

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/td_ANANDBABU1'))

WebUI.setText(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/textarea_(Value Required)_P35_ACTION_COMMENTS'), 
    'test')

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/button_Cancel (13)'))

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/i_NA_fa fa-wrench (1)'))

WebUI.selectOptionByValue(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/select_- Please select any -CancelEscalationReassignReminder (23)'), 
    'REMINDER', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/select_- Please select any -Anand babu1'), 
    '130857', true)

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/button_Submit (11)'))

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/button_Remove Filter (1)'))

WebUI.selectOptionByValue(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/select_- Please select one -Assessment Plan_99e288 (1)'), 
    '- Please select one -', true, FailureHandling.OPTIONAL)

WebUI.selectOptionByValue(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/select_- Please select one -ARCPaaSEnterpri_4ddf80 (1)'), 
    '- Please select one -', true, FailureHandling.OPTIONAL)

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/button_Breadcrumbs_t-Button t-Button--noUI _fee11d'), FailureHandling.OPTIONAL)

WebUI.acceptAlert(FailureHandling.OPTIONAL)
WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/a_Inbox (1)'))

WebUI.closeBrowser()
