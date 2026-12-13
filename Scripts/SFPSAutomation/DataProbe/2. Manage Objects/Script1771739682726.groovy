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
import java.text.SimpleDateFormat as SimpleDateFormat
import java.util.Date as Date
import java.time.LocalDate as LocalDate
import java.time.format.DateTimeFormatter as DateTimeFormatter
import com.kms.katalon.core.util.KeywordUtil as KeywordUtil

WebUI.openBrowser('')

WebUI.navigateToUrl(GlobalVariable.URL) //IQA or Prod. Profile should be selected during execution

WebUI.maximizeWindow()

WebUI.setText(findTestObject('Object Repository/Page_Login/input_Summer 2025_P101_COMPANY (1)'), 'KAT')

WebUI.setText(findTestObject('Object Repository/Page_Login/input_OR CONTINUE WITH_P101_USERNAME (6)'), 'KATADMIN')

WebUI.setEncryptedText(findTestObject('Object Repository/Page_Login/input_New_P101_PASSWORD (6)'), 'Ioqy8emDrxi5mkiNQATzxQ==')

WebUI.enhancedClick(findTestObject('Object Repository/Page_Login/button_Login (6)'))

//Manage Objects

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Home/span_MonitorPaaS_a-TreeView-toggle (4)'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Home/span_SFTP File Explorer_a-TreeView-toggle (2)'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Home/a_Manage Object (1)'))

WebUI.selectOptionByLabel(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Manage Objects/select_- Select an Environment -Coupa_Env1E_696603'),
	'EBizApp_JDBC_Env', false)

//Attribute
WebUI.selectOptionByLabel(findTestObject('Object Repository/Page_Manage Objects/select_- All -MonitorPaaSEnterprise Access _717d25'), 
    'Enterprise Access Monitor', false, FailureHandling.OPTIONAL)

WebUI.setText(findTestObject('Object Repository/Page_Manage Objects/input_Objects Report_R122864292076293001_se_c86a1e (1)'), 
    'EBiz_Attribute_JDBC')

WebUI.enhancedClick(findTestObject('Object Repository/Page_Manage Objects/button_Go (1)'))

WebUI.enhancedClick(findTestObject('Object Repository/Page_Manage Objects/a_EBiz_Attribute_JDBC'))

WebUI.delay(1)

WebUI.enhancedClick(findTestObject('Object Repository/Page_AddEdit Object Details/span_Object Items (1)'))

WebUI.delay(1)

WebUI.enhancedClick(findTestObject('Object Repository/Page_Add Object Items/a_Manage Objects'))

WebUI.enhancedClick(findTestObject('Object Repository/Page_Manage Objects/button_concat(Row text contains , , EBiz_At_3448eb'), 
    FailureHandling.OPTIONAL)

//User
//WebUI.enhancedClick(findTestObject('Object Repository/Page_Manage Objects/button_concat(Row text contains , , EBiz_JD_2458d0'))
WebUI.setText(findTestObject('Object Repository/Page_Manage Objects/input_Objects Report_R122864292076293001_se_c86a1e (2)'), 
    'EBiz_User_JDBC')

WebUI.enhancedClick(findTestObject('Object Repository/Page_Manage Objects/button_Go (2)'))

WebUI.enhancedClick(findTestObject('Object Repository/Page_Manage Objects/a_EBiz_User_JDBC'))

WebUI.verifyElementPresent(findTestObject('Object Repository/Page_AddEdit Object Details/label_JDBC (1)'), 0, FailureHandling.OPTIONAL)

WebUI.enhancedClick(findTestObject('Object Repository/Page_AddEdit Object Details/span_Object Items (2)'))

WebUI.enhancedClick(findTestObject('Object Repository/Page_Add Object Items/a_Manage Objects (1)'))

WebUI.enhancedClick(findTestObject('Object Repository/Page_Manage Objects/button_concat(Row text contains , , EBiz_JD_2458d0'), 
    FailureHandling.OPTIONAL)

//Concurrent Program, Menu, Grants, Functions, Responsibility, Roles and Request Groups
WebUI.setText(findTestObject('Object Repository/Page_Manage Objects/input_Objects Report_R122864292076293001_se_c86a1e (3)'), 
    'Concurrent_Program')

WebUI.enhancedClick(findTestObject('Object Repository/Page_Manage Objects/button_Go (3)'))

WebUI.enhancedClick(findTestObject('Object Repository/Page_Manage Objects/a_EBiz_Entry_Concurrent_Program_JDBC'))

WebUI.enhancedClick(findTestObject('Object Repository/Page_AddEdit Object Details/span_Object Items (3)'))

WebUI.enhancedClick(findTestObject('Object Repository/Page_Add Object Items/a_Manage Objects (2)'))

WebUI.enhancedClick(findTestObject('Object Repository/Page_Manage Objects/button_concat(Row text contains , , Concurr_8ac5e6'), 
    FailureHandling.OPTIONAL)

WebUI.setText(findTestObject('Object Repository/Page_Manage Objects/input_Objects Report_R122864292076293001_se_c86a1e (3)'), 
    'Form_Functions')

WebUI.enhancedClick(findTestObject('Object Repository/Page_Manage Objects/button_Go (3)'))

WebUI.enhancedClick(findTestObject('Object Repository/Page_Manage Objects/a_EBiz_Entry_Form_Functions_JDBC'))

WebUI.enhancedClick(findTestObject('Object Repository/Page_AddEdit Object Details/span_Object Items (3)'))

WebUI.enhancedClick(findTestObject('Object Repository/Page_Add Object Items/a_Manage Objects (2)'))

WebUI.enhancedClick(findTestObject('Object Repository/Page_Manage Objects/button_concat(Row text contains , , Concurr_8ac5e6'), 
    FailureHandling.OPTIONAL)

WebUI.setText(findTestObject('Object Repository/Page_Manage Objects/input_Objects Report_R122864292076293001_se_c86a1e (3)'), 
    'LocalRoles')

WebUI.enhancedClick(findTestObject('Object Repository/Page_Manage Objects/button_Go (3)'))

WebUI.enhancedClick(findTestObject('Object Repository/Page_Manage Objects/a_EBiz_Entry_LocalRoles_JDBC'))

WebUI.enhancedClick(findTestObject('Object Repository/Page_AddEdit Object Details/span_Object Items (3)'))

WebUI.enhancedClick(findTestObject('Object Repository/Page_Add Object Items/a_Manage Objects (2)'))

WebUI.enhancedClick(findTestObject('Object Repository/Page_Manage Objects/button_concat(Row text contains , , Concurr_8ac5e6'), 
    FailureHandling.OPTIONAL)

WebUI.setText(findTestObject('Object Repository/Page_Manage Objects/input_Objects Report_R122864292076293001_se_c86a1e (3)'), 
    'Grant')

WebUI.enhancedClick(findTestObject('Object Repository/Page_Manage Objects/button_Go (3)'))

WebUI.enhancedClick(findTestObject('Object Repository/Page_Manage Objects/a_EBiz_Entry_Grant_JDBC'))

WebUI.enhancedClick(findTestObject('Object Repository/Page_AddEdit Object Details/span_Object Items (3)'))

WebUI.enhancedClick(findTestObject('Object Repository/Page_Add Object Items/a_Manage Objects (2)'))

WebUI.enhancedClick(findTestObject('Object Repository/Page_Manage Objects/button_concat(Row text contains , , Concurr_8ac5e6'), 
    FailureHandling.OPTIONAL)

WebUI.setText(findTestObject('Object Repository/Page_Manage Objects/input_Objects Report_R122864292076293001_se_c86a1e (3)'), 
    'Menu_JDBC')

WebUI.enhancedClick(findTestObject('Object Repository/Page_Manage Objects/button_Go (3)'))

WebUI.enhancedClick(findTestObject('Object Repository/Page_Manage Objects/a_EBiz_Entry_Menu_JDBC'))

WebUI.enhancedClick(findTestObject('Object Repository/Page_AddEdit Object Details/span_Object Items (3)'))

WebUI.enhancedClick(findTestObject('Object Repository/Page_Add Object Items/a_Manage Objects (2)'))

WebUI.enhancedClick(findTestObject('Object Repository/Page_Manage Objects/button_concat(Row text contains , , Concurr_8ac5e6'), 
    FailureHandling.OPTIONAL)

WebUI.setText(findTestObject('Object Repository/Page_Manage Objects/input_Objects Report_R122864292076293001_se_c86a1e (3)'), 
    'Request_Group')

WebUI.enhancedClick(findTestObject('Object Repository/Page_Manage Objects/button_Go (3)'))

WebUI.enhancedClick(findTestObject('Object Repository/Page_Manage Objects/a_EBiz_Entry_Request_Group_JDBC'))

WebUI.enhancedClick(findTestObject('Object Repository/Page_AddEdit Object Details/span_Object Items (3)'))

WebUI.enhancedClick(findTestObject('Object Repository/Page_Add Object Items/a_Manage Objects (2)'))

WebUI.enhancedClick(findTestObject('Object Repository/Page_Manage Objects/button_concat(Row text contains , , Concurr_8ac5e6'), 
    FailureHandling.OPTIONAL)

WebUI.setText(findTestObject('Object Repository/Page_Manage Objects/input_Objects Report_R122864292076293001_se_c86a1e (3)'), 
    'Responsibility')

WebUI.enhancedClick(findTestObject('Object Repository/Page_Manage Objects/button_Go (3)'))

WebUI.verifyElementPresent(findTestObject('Object Repository/Page_Manage Objects/td_XXSP_ENTRY_RESP_EBSAPPL_V'), 0, FailureHandling.OPTIONAL)

WebUI.enhancedClick(findTestObject('Object Repository/Page_Manage Objects/a_EBiz_Entry_Responsibility_JDBC'))

WebUI.takeScreenshot()

WebUI.verifyElementPresent(findTestObject('Object Repository/Page_AddEdit Object Details/label_JDBC (2)'), 0, FailureHandling.OPTIONAL)

WebUI.takeScreenshot()

WebUI.delay(2)

WebUI.enhancedClick(findTestObject('Object Repository/Page_AddEdit Object Details/span_Object Items (3)'))

WebUI.enhancedClick(findTestObject('Object Repository/Page_Add Object Items/a_Manage Objects (2)'))

WebUI.enhancedClick(findTestObject('Object Repository/Page_Manage Objects/button_concat(Row text contains , , Concurr_8ac5e6'), 
    FailureHandling.OPTIONAL)

WebUI.setText(findTestObject('Object Repository/Page_Manage Objects/input_Objects Report_R122864292076293001_se_c86a1e (4)'), 
    'EntryAttribute_JDBC')

WebUI.enhancedClick(findTestObject('Object Repository/Page_Manage Objects/button_Go (4)'))

WebUI.enhancedClick(findTestObject('Object Repository/Page_Manage Objects/a_EBiz_EntryAttribute_JDBC'))

WebUI.enhancedClick(findTestObject('Object Repository/Page_AddEdit Object Details/span_Object Items (4)'))

WebUI.enhancedClick(findTestObject('Object Repository/Page_Add Object Items/a_Manage Objects (3)'))

WebUI.verifyElementPresent(findTestObject('Object Repository/Page_Manage Objects/td_XXSP_ENTRYATTRIBUTE_EBSAPPL_V'), 0, 
    FailureHandling.OPTIONAL)

WebUI.enhancedClick(findTestObject('Object Repository/Page_Manage Objects/button_concat(Row text contains , , EntryAt_e48873'), 
    FailureHandling.OPTIONAL)

WebUI.setText(findTestObject('Object Repository/Page_Manage Objects/input_Objects Report_R122864292076293001_se_c86a1e (4)'), 
    'EBiz_EntryHierarchy_JDBC')

WebUI.enhancedClick(findTestObject('Object Repository/Page_Manage Objects/button_Go (4)'))

WebUI.enhancedClick(findTestObject('Object Repository/Page_Manage Objects/a_EBiz_EntryHierarchy_JDBC'))

WebUI.enhancedClick(findTestObject('Object Repository/Page_AddEdit Object Details/span_Object Items (4)'))

WebUI.enhancedClick(findTestObject('Object Repository/Page_Add Object Items/a_Manage Objects (3)'))

WebUI.enhancedClick(findTestObject('Object Repository/Page_Manage Objects/button_concat(Row text contains , , EntryAt_e48873'), 
    FailureHandling.OPTIONAL)

WebUI.setText(findTestObject('Object Repository/Page_Manage Objects/input_Objects Report_R122864292076293001_se_c86a1e (4)'), 
    'EBiz_UserEntry_JDBC')

WebUI.enhancedClick(findTestObject('Object Repository/Page_Manage Objects/button_Go (4)'))

WebUI.enhancedClick(findTestObject('Object Repository/Page_Manage Objects/a_EBiz_UserEntry_JDBC'))

WebUI.enhancedClick(findTestObject('Object Repository/Page_AddEdit Object Details/span_Object Items (4)'))

WebUI.enhancedClick(findTestObject('Object Repository/Page_Add Object Items/a_Manage Objects (3)'))

WebUI.enhancedClick(findTestObject('Object Repository/Page_Manage Objects/button_concat(Row text contains , , EntryAt_e48873'), 
    FailureHandling.OPTIONAL)

WebUI.setText(findTestObject('Object Repository/Page_Manage Objects/input_Objects Report_R122864292076293001_se_c86a1e (4)'), 
    'EBiz_User_Entry_Attribute_JDBC')

WebUI.enhancedClick(findTestObject('Object Repository/Page_Manage Objects/button_Go (4)'))

WebUI.enhancedClick(findTestObject('Object Repository/Page_Manage Objects/a_EBiz_User_Entry_Attribute_JDBC'))

WebUI.enhancedClick(findTestObject('Object Repository/Page_AddEdit Object Details/span_Object Items (4)'))

WebUI.enhancedClick(findTestObject('Object Repository/Page_Add Object Items/a_Manage Objects (3)'))

WebUI.enhancedClick(findTestObject('Object Repository/Page_Manage Objects/button_concat(Row text contains , , EntryAt_e48873'), 
    FailureHandling.OPTIONAL)

WebUI.setText(findTestObject('Object Repository/Page_Manage Objects/input_Objects Report_R122864292076293001_se_c86a1e (4)'), 
    'EIA_ApplicationRoleGroupName')

WebUI.enhancedClick(findTestObject('Object Repository/Page_Manage Objects/button_Go (4)'))

WebUI.enhancedClick(findTestObject('Object Repository/Page_Manage Objects/a_EIA_ApplicationRoleGroupName'))

WebUI.enhancedClick(findTestObject('Object Repository/Page_AddEdit Object Details/span_Object Items (4)'))

WebUI.enhancedClick(findTestObject('Object Repository/Page_Add Object Items/a_Manage Objects (3)'))

WebUI.verifyElementPresent(findTestObject('Object Repository/Page_Manage Objects/td_FND_APPLICATION_VL'), 0)

WebUI.enhancedClick(findTestObject('Object Repository/Page_Manage Objects/button_concat(Row text contains , , EntryAt_e48873'), 
    FailureHandling.OPTIONAL)

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Manage Objects/a_Inbox (5)'))

//Path Exclusion object
WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Home/span_MonitorPaaS_a-TreeView-toggle (4)'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Home/span_SFTP File Explorer_a-TreeView-toggle (2)'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Home/a_Manage Object (1)'))

WebUI.selectOptionByLabel(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Manage Objects/select_- Select an Environment -Coupa_Env1E_696603'),
	'EBizApp_JDBC_Env', false)

WebUI.selectOptionByLabel(findTestObject('Object Repository/Page_Manage Objects/select_- All -MonitorPaaSEnterprise Access _717d25'),
	'Enterprise Access Monitor', false)

WebUI.setText(findTestObject('Object Repository/Page_Manage Objects/input_Objects Report_R122864292076293001_se_c86a1e (1)'),
	'Entry Hierarchy_PathExcl_JDBC2')

WebUI.enhancedClick(findTestObject('Object Repository/Page_Manage Objects/button_Go (1)'))
//
WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Manage Objects/a_Entry Hierarchy_PathExcl_JDBC2'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_AddEdit Object Details/span_Object Items (5)'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Add Object Items/a_Manage Objects (1)'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Manage Objects/button_Remove Filter (4)'))

WebUI.selectOptionByIndex(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Manage Objects/select_- All -MonitorPaaSEnterprise Access _ba5c00 (2)'),
	0)

WebUI.selectOptionByIndex(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Manage Objects/select_- Select an Environment -Coupa_Env1E_696603 (3)'),
	0)

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Manage Objects/a_Inbox (5)'))
WebUI.closeBrowser()
