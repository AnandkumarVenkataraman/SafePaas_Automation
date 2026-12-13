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

WebUI.navigateToUrl(GlobalVariable.URL) //IQA or Prod. Profile should be selected during execution

WebUI.maximizeWindow()

WebUI.setText(findTestObject('Object Repository/Page_Login/input_Summer 2025_P101_COMPANY (3)'), 'KAT')

WebUI.setText(findTestObject('Object Repository/Page_Login/input_OR CONTINUE WITH_P101_USERNAME (8)'), 'KATADMIN')

WebUI.setEncryptedText(findTestObject('Object Repository/Page_Login/input_New_P101_PASSWORD (8)'), 'Ioqy8emDrxi5mkiNQATzxQ==')

WebUI.enhancedClick(findTestObject('Object Repository/Page_Login/button_Reset Password_loginBtn (1)'))

//Request Status Without Approval
WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Home/span_ARCPaaS_a-TreeView-toggle (2)'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Home/span_MonitorPaaS_a-TreeView-toggle (2)'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Home/a_Event Monitor (1)'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Event Monitor/span_Routing Log (1)'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Routing Monitor Console/a_9306'), FailureHandling.OPTIONAL)

WebUI.back(FailureHandling.OPTIONAL)

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Routing Monitor Console/a_Inbox'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Home/span_Help_a-TreeView-toggle (1)'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Home/span_Enterprise Access Certification_a-Tree_1e8bd7'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Home/span_Dashboard_a-TreeView-toggle'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Home/a_Request Status Without Approval'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Request Status Without Approval/button_Remove Filter'))

WebUI.verifyElementPresent(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Request Status Without Approval/td_9307'), 
    0)

WebUI.verifyElementPresent(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Request Status Without Approval/td_EB145657'), 
    0, FailureHandling.OPTIONAL)

WebUI.verifyElementPresent(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Request Status Without Approval/td_COMPLETED'), 
    0, FailureHandling.OPTIONAL)

WebUI.verifyElementPresent(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Request Status Without Approval/td_11-SEP-26 0917AM'), 
    0, FailureHandling.OPTIONAL)

WebUI.verifyElementPresent(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Request Status Without Approval/td_ICX_PURCHASING'), 
    0, FailureHandling.OPTIONAL)

WebUI.verifyElementPresent(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Request Status Without Approval/td_RECEIVABLE_ROLE_FR'), 
    0, FailureHandling.OPTIONAL)

WebUI.verifyElementPresent(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Request Status Without Approval/td_admingroup'), 
    0, FailureHandling.OPTIONAL)

WebUI.verifyElementPresent(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Request Status Without Approval/td_employeegroup'), 
    0, FailureHandling.OPTIONAL)

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Request Status Without Approval/td_11-SEP-26'), 
    '11-SEP-26', FailureHandling.OPTIONAL)

WebUI.verifyElementPresent(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Request Status Without Approval/td_Error Synchronizing'), 
    0, FailureHandling.OPTIONAL)

WebUI.verifyElementPresent(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Request Status Without Approval/td_UPDATE'), 
    0, FailureHandling.OPTIONAL)

WebUI.verifyElementPresent(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Request Status Without Approval/td_Not Provisioned'), 
    0, FailureHandling.OPTIONAL)

WebUI.verifyElementPresent(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Request Status Without Approval/td_Not Provisioned_1'), 
    0, FailureHandling.OPTIONAL)

WebUI.verifyElementPresent(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Request Status Without Approval/td_CREATE'), 
    0)

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Request Status Without Approval/span_BR1'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Request Status Without Approval/span_Entitlements BR1_ui-button-icon ui-ico_96d9c4'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Request Status Without Approval/a_Inbox'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Home/span_Help_a-TreeView-toggle (1)'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Home/span_Enterprise Access Certification_a-Tree_1e8bd7'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Home/a_Manage My Access'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Manage My Access/button_User Name_P114_USER_LIST_lov_btn'))

WebUI.setText(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Manage My Access/input_Search_a-PopupLOV-search apex-item-text'), 
    'EA426300')

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Manage My Access/li_EA426300 - Julianna Perry'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Manage My Access/button_Go'))

WebUI.verifyElementPresent(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Manage My Access/td_EBizApp_JDBC_Env'), 
    0, FailureHandling.OPTIONAL)

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Manage My Access/td_ICX_PURCHASING'), 
    'ICX_PURCHASING', FailureHandling.OPTIONAL)

WebUI.verifyElementPresent(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Manage My Access/td_Responsibility'), 
    0, FailureHandling.OPTIONAL)

WebUI.verifyElementPresent(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Manage My Access/td_RECEIVABLE_ROLE_FR'), 
    0, FailureHandling.OPTIONAL)

WebUI.verifyElementPresent(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Manage My Access/td_Receivable Role France'), 
    0, FailureHandling.OPTIONAL)

WebUI.verifyElementPresent(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Manage My Access/td_Test_Environment3_Hybris'), 
    0, FailureHandling.OPTIONAL)

WebUI.verifyElementPresent(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Manage My Access/td_admingroup'), 
    0, FailureHandling.OPTIONAL)

WebUI.verifyElementPresent(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Manage My Access/td_USERGROUP'), 
    0, FailureHandling.OPTIONAL)

WebUI.verifyElementPresent(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Manage My Access/td_employeegroup'), 
    0, FailureHandling.OPTIONAL)

WebUI.verifyElementPresent(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Manage My Access/td_USERGROUP_1'), 
    0, FailureHandling.OPTIONAL)

WebUI.verifyElementPresent(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Manage My Access/td_11-SEP-26'), 
    0, FailureHandling.OPTIONAL)

WebUI.verifyElementPresent(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Manage My Access/td_Auto-Approved'), 
    0, FailureHandling.OPTIONAL)

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Manage My Access/span_BR1'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Manage My Access/span_Entitlements BR1_ui-button-icon ui-ico_96d9c4'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Manage My Access/span_BR1_1'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Manage My Access/span_Entitlements BR1_ui-button-icon ui-ico_96d9c4'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Manage My Access/button_Create User'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Manage My Access/button_OK'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Manage My Access/a_Inbox'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Home/span_MonitorPaaS_a-TreeView-toggle (2)'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Home/a_SFTP File Explorer'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_File Explorer/span_data (6)'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_File Explorer/span_katdataadm_a-TreeView-toggle'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_File Explorer/span_usp (5)'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_File Explorer/span_sod (3)_a-TreeView-toggle'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_File Explorer/span_EBizApp_JDBC_Env (44)'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_File Explorer/span_usp (5)_a-TreeView-toggle'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_File Explorer/a_Last Modified'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_File Explorer/button_concat(Actions for , , Last Modified_a3fd9d'))

WebUI.closeBrowser()

