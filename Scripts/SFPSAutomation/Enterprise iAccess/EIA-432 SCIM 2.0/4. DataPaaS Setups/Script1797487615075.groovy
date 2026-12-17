import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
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

WebUI.setText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Login/input_Spring 2025_P101_COMPANY (10)'), 'KAT')

WebUI.setText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Login/input_OR CONTINUE WITH_P101_USERNAME (10)'),
	'KATADMIN')

WebUI.setEncryptedText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Login/input_New_P101_PASSWORD (10)'),
	'Ioqy8emDrxi5mkiNQATzxQ==')

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Login/button_Login (9)'))

//
WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Home/span_DataProbe_a-TreeView-toggle (8)'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Home/span_Manage Snapshot_a-TreeView-toggle (5)'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Home/a_Manage Object (6)'))

WebUI.navigateToUrl('https://us21n.safepaas.com/monitor/f?p=1700:2:25874600269944:::2::')

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Manage Objects/button_Environment_P0_ENVIRONMENT_lov_btn (3)'))

WebUI.setText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Manage Objects/input_Close_a-PopupLOV-search apex-item-text (3)'), 
    'CloudERP_Env1')

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Manage Objects/span_CloudERP_Env1'))

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Manage Objects/td_OCI_SCIM_DATPS_OBJSET'), 
    'OCI_SCIM_DATPS_OBJSET')

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Manage Objects/a_OCI_SCIM_DATPS_ROLE'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_AddEdit Object Details/span_Object Items (7)'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Object Items/button_Continue (2)'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Apply Transformation Rule/button_Continue (2)'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Column Selection/button_Save and Continue (2)'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_View Sample/button_Continue'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Map to Target/button_Cancel'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_AddEdit Object Details/a_Manage Object (2)'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Manage Objects/a_OCI_SCIM_DATPS_USER'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_AddEdit Object Details/span_Object Items (7)'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Object Items/button_Continue (2)'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Apply Transformation Rule/button_Continue (2)'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Column Selection/button_Save and Continue (2)'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_View Sample/button_Continue'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Map to Target/button_Cancel'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_AddEdit Object Details/a_Manage Object (2)'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Manage Objects/a_OCI_SCIM_DATPS_USERROLE'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_AddEdit Object Details/span_Object Items (7)'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Object Items/button_Continue (2)'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Apply Transformation Rule/button_Continue (2)'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Column Selection/button_Save and Continue (2)'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_View Sample/button_Continue'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Map to Target/button_Cancel'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_AddEdit Object Details/a_Manage Object (2)'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Manage Objects/button_Environment_P0_ENVIRONMENT_lov_btn (3)'))

WebUI.setText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Manage Objects/input_Close_a-PopupLOV-search apex-item-text (3)'), 
    'SCIM_API_3')

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Manage Objects/span_SCIM_API_3'))

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Manage Objects/td_SCIM_DATPS_OBJSET3'), 
    'SCIM_DATPS_OBJSET3')

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Manage Objects/a_SCIM_DATPS_ROLE_3'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_AddEdit Object Details/span_Object Items (7)'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Object Items/button_Continue (2)'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Apply Transformation Rule/button_Continue (2)'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Column Selection/button_Save and Continue (2)'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_View Sample/button_Continue'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Map to Target/button_Cancel'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_AddEdit Object Details/a_Manage Object (2)'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Manage Objects/a_SCIM_DATPS_USER3'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_AddEdit Object Details/span_Object Items (7)'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Object Items/button_Continue (2)'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Apply Transformation Rule/button_Continue (2)'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Column Selection/button_Save and Continue (2)'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_View Sample/button_Continue'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Map to Target/button_Cancel'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_AddEdit Object Details/a_Manage Object (2)'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Manage Objects/a_SCIM_DATPS_USERROLE3'))

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_AddEdit Object Details/div_Enterprise Access Monitor (1)'), 
    'Enterprise Access Monitor')

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_AddEdit Object Details/div_Security (1)'), 
    'Security')

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_AddEdit Object Details/label_Transformation'), 
    'Transformation')

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_AddEdit Object Details/span_Object Items (7)'))

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Object Items/span_Cloud'), 'Cloud')

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Object Items/li_SCIM_DATPRB_USERROLE3'), 
    'SCIM_DATPRB_USERROLE3')

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Object Items/button_Continue (2)'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Apply Transformation Rule/button_Continue (2)'))

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Column Selection/td_SCIM_DATPRB_USERROLE3'), 
    'SCIM_DATPRB_USERROLE3')

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Column Selection/td_userId'), 'userId')

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Column Selection/td_SCIM_DATPRB_USERROLE3_1'), 
    'SCIM_DATPRB_USERROLE3')

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Column Selection/td_roleId'), 'roleId')

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Column Selection/button_Save and Continue (2)'))

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_View Sample/b_Note This report only applies the transfo_3f1615'), 
    'Note: This report only applies the transformation to a very limited subset of data just for representation purposes only.')

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_View Sample/button_Continue'))

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Map to Target/td_SCIM_DATPRB_USERROLE3'), 
    'SCIM_DATPRB_USERROLE3')

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Map to Target/td_userId'), 'userId')

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Map to Target/td_Default item'), 'Default item')

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Map to Target/td_FSOD_USER_ENTRY_ALL'), 
    'FSOD_USER_ENTRY_ALL')

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Map to Target/td_USER_ID'), 'USER_ID')

WebUI.verifyElementPresent(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Map to Target/td_Checked'), 0)

WebUI.verifyElementPresent(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Map to Target/td_SCIM_DATPRB_USERROLE3_1'), 
    0)

WebUI.verifyElementPresent(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Map to Target/td_roleId'), 0)

WebUI.verifyElementPresent(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Map to Target/td_Default item_1'), 
    0)

WebUI.verifyElementPresent(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Map to Target/td_FSOD_USER_ENTRY_ALL_1'), 
    0)

WebUI.verifyElementPresent(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Map to Target/td_ENTRY_ID'), 0)

WebUI.verifyElementPresent(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Map to Target/td_Checked_1'), 0)

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Map to Target/button_Cancel'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_AddEdit Object Details/a_Manage Object (2)'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Manage Objects/button_Environment_P0_ENVIRONMENT_lov_btn (3)'))

WebUI.setText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Manage Objects/input_Close_a-PopupLOV-search apex-item-text (3)'), 
    'SFDC_Env2')

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Manage Objects/span_SFDC_Env2'))

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Manage Objects/td_SFDC_SCIM_DATPS_OBJSET'), 
    'SFDC_SCIM_DATPS_OBJSET')

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Manage Objects/a_SFDC_SCIM_DATPS_ROLE'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_AddEdit Object Details/span_Object Items (7)'))

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Object Items/li_SFDC_SCIM_DATPRB_ROLE'), 
    'SFDC_SCIM_DATPRB_ROLE')

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Object Items/span_Cloud'), 'Cloud')

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Object Items/button_Continue (2)'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Apply Transformation Rule/button_Continue (2)'))

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Column Selection/td_ID'), 'ID')

WebUI.verifyElementPresent(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Column Selection/td_NAME'), 0)

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Column Selection/td_DISPLAY_NAME'), 
    'DISPLAY_NAME')

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Column Selection/td_SFDC_SCIM_DATPRB_ROLE'), 
    'SFDC_SCIM_DATPRB_ROLE')

WebUI.verifyElementPresent(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Column Selection/td_SFDC_SCIM_DATPRB_ROLE_1'), 
    0)

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Column Selection/td_SFDC_SCIM_DATPRB_ROLE_2'), 
    'SFDC_SCIM_DATPRB_ROLE')

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Column Selection/button_Save and Continue (2)'))

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_View Sample/p_Note This report only applies the transfo_431ace'), 
    'Note: This report only applies the transformation to a very limited subset of data just for representation purposes only.')

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_View Sample/button_Continue'))

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Map to Target/td_FSOD_ENTRY_ALL'), 'FSOD_ENTRY_ALL')

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Map to Target/td_FSOD_ENTRY_ALL_1'), 
    'FSOD_ENTRY_ALL')

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Map to Target/td_FSOD_ENTRY_ALL_2'), 
    'FSOD_ENTRY_ALL')

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Map to Target/td_SOURCE_KEY'), 'SOURCE_KEY')

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Map to Target/td_NAME'), 'NAME')

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Map to Target/td_DISPLAY_NAME'), 'DISPLAY_NAME')

WebUI.verifyElementPresent(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Map to Target/td_Checked'), 0)

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Map to Target/button_Cancel'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_AddEdit Object Details/a_Manage Object (2)'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Manage Objects/a_SFDC_SCIM_DATPS_USER'))

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_AddEdit Object Details/div_Enterprise Access Monitor (1)'), 
    'Enterprise Access Monitor')

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_AddEdit Object Details/div_Security (1)'), 
    'Security')

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_AddEdit Object Details/label_Transformation'), 
    'Transformation')

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_AddEdit Object Details/span_Object Items (7)'))

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Object Items/span_Cloud'), 'Cloud')

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Object Items/li_SFDC_SCIM_DATPRB_USER'), 
    'SFDC_SCIM_DATPRB_USER')

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Object Items/button_Continue (2)'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Apply Transformation Rule/button_Continue (2)'))

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Column Selection/td_Id (1)'), 'Id')

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Column Selection/td_displayName'), 'displayName')

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Column Selection/td_email'), 'email')

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Column Selection/td_username'), 'username')

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Column Selection/td_lastName'), 'lastName')

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Column Selection/td_firstName'), 'firstName')

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Column Selection/td_active'), 'active')

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Column Selection/button_Save and Continue (2)'))

WebUI.verifyElementPresent(findTestObject('Object Repository/Anand_SFPSAutomation/Page_View Sample/b_Note This report only applies the transfo_3f1615'), 
    0)

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_View Sample/button_Continue'))

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Map to Target/td_FSOD_USER_ALL'), 'FSOD_USER_ALL')

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Map to Target/td_FSOD_USER_ALL_1'), 
    'FSOD_USER_ALL')

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Map to Target/td_FSOD_USER_ALL_2'), 
    'FSOD_USER_ALL')

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Map to Target/td_FSOD_USER_ALL_3'), 
    'FSOD_USER_ALL')

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Map to Target/td_FSOD_USER_ALL_4'), 
    'FSOD_USER_ALL')

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Map to Target/td_FSOD_USER_ALL_5'), 
    'FSOD_USER_ALL')

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Map to Target/td_FSOD_USER_ALL_6'), 
    'FSOD_USER_ALL')

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Map to Target/td_ORIG_ID'), 'ORIG_ID')

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Map to Target/td_DISPLAY_NAME_1'), 'DISPLAY_NAME')

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Map to Target/td_EMAIL_ADDRESS'), 'EMAIL_ADDRESS')

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Map to Target/td_USER_NAME'), 'USER_NAME')

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Map to Target/td_LAST_NAME'), 'LAST_NAME')

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Map to Target/td_FIRST_NAME'), 'FIRST_NAME')

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Map to Target/td_ACTIVE'), 'ACTIVE')

WebUI.verifyElementPresent(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Map to Target/td_Checked'), 0)

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Map to Target/button_Cancel'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_AddEdit Object Details/a_Manage Object (2)'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Manage Objects/a_SFDC_SCIM_DATPS_USERROLE'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_AddEdit Object Details/span_Object Items (7)'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Object Items/button_Continue (2)'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Apply Transformation Rule/button_Continue (2)'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Column Selection/button_Save and Continue (2)'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_View Sample/button_Continue'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Map to Target/button_Cancel'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_AddEdit Object Details/a_Manage Object (2)'))

WebUI.closeBrowser()

