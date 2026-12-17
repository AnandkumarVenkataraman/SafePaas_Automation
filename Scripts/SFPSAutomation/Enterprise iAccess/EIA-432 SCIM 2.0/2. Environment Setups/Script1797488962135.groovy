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
WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Home/span_ARCPaaS_a-TreeView-toggle (4)'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Home/span_Administration_a-TreeView-toggle (33)'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Home/a_Manage Environment (3)'))

WebUI.navigateToUrl('https://us21n.safepaas.com/monitor/f?p=1001:12:5523605089015:::12::')

WebUI.setText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Manage Environment/input_Create_R258165063082313757_search_field (7)'), 
    'CloudERP_Env1')

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Manage Environment/button_Go (7)'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Manage Environment/img_Link_apex-edit-pencil (4)'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_AddEdit Environment/img_Link_apex-edit-pencil (1)'))

WebUI.verifyElementPresent(findTestObject('Object Repository/Anand_SFPSAutomation/Page_AddEdit Environment/div_YesNo'), 
    0)

WebUI.verifyElementPresent(findTestObject('Object Repository/Anand_SFPSAutomation/Page_AddEdit Environment/div_YesNo_1'), 
    0)

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_AddEdit Environment/select_- Select a Value -SCIM_PKG_Create_Gr_ee003b'), 
    '- Select a Value -\nSCIM_PKG_Create_Group\nSCIM_PKG_Create_User')

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_AddEdit Environment/select_- Select a Value -SCIM_PKG_Revoke_Me_dc2f4c'), 
    '- Select a Value -\nSCIM_PKG_Revoke_Members\nSCIM_PKG_Update_User\nSCIM_PKG_Deactivate_User\nSCIM_PKG_Assign_Members')

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_AddEdit Environment/select_- Select a Value -SCIM_PKG_Revoke_Me_33432c'), 
    '- Select a Value -\nSCIM_PKG_Revoke_Members\nSCIM_PKG_Create_Group\nSCIM_PKG_Deactivate_User\nSCIM_PKG_Create_User\nSCIM_PKG_Assign_Members')

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_AddEdit Environment/select_- Select a Value -SCIM_PKG_Assign_Me_26260e'), 
    '- Select a Value -\nSCIM_PKG_Assign_Members\nSCIM_PKG_Create_Group\nSCIM_PKG_Create_User\nSCIM_PKG_Deactivate_User\nSCIM_PKG_Get_User\nSCIM_PKG_List_Groups\nSCIM_PKG_List_Users\nSCIM_PKG_Probe\nSCIM_PKG_Proxy_Groups\nSCIM_PKG_Proxy_Users\nSCIM_PKG_Revoke_Members\nSCIM_PKG_Search_Group\nSCIM_PKG_Search_User\nSCIM_PKG_Update_User')

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_AddEdit Environment/select_- Select a Value -SCIM_PKG_Assign_Me_26260e_1'), 
    '- Select a Value -\nSCIM_PKG_Assign_Members\nSCIM_PKG_Create_Group\nSCIM_PKG_Create_User\nSCIM_PKG_Deactivate_User\nSCIM_PKG_Get_User\nSCIM_PKG_List_Groups\nSCIM_PKG_List_Users\nSCIM_PKG_Probe\nSCIM_PKG_Proxy_Groups\nSCIM_PKG_Proxy_Users\nSCIM_PKG_Revoke_Members\nSCIM_PKG_Search_Group\nSCIM_PKG_Search_User\nSCIM_PKG_Update_User')

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_AddEdit Environment/h2_SCIM Provisioning'), 
    'SCIM Provisioning')

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_AddEdit Environment/label_SCIM Target'), 
    'SCIM Target')

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_AddEdit Environment/p_Choose a SCIM target to provision roles f_02350f'), 
    'Choose a SCIM target to provision roles for this environment through SCIM. Leave the target on "Legacy API (no SCIM)" to keep using the Create / Update / Deactivate objects above.')

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_AddEdit Environment/select_Legacy API (no SCIM)OCISAP Directory_d82c55'), 
    'Legacy API (no SCIM)\nOCI\nSAP Directory\nSAP IPS Proxy\nSalesforce')

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_AddEdit Environment/label_SCIM Datasource'), 
    'SCIM Datasource')

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_AddEdit Environment/select_- Select a Datasource -CloudERP_DS O_3836ba'), 
    '- Select a Datasource -\nCloudERP_DS [OAuth 2.0]')

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_AddEdit Environment/label_SCIM Base URI'), 
    'SCIM Base URI')

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_AddEdit Environment/input_SCIM Base URI_P42_SCIM_BASE_URI'), 
    '')

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_AddEdit Environment/button_Cancel (3)'))

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_AddEdit Environment/td_OCI'), 'OCI')

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_AddEdit Environment/a_SCIM Target'), 
    'SCIM Target')

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_AddEdit Environment/button_Cancel (4)'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Manage Environment/button_Remove Filter (4)'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Manage Environment/a_Environment Name'))

WebUI.setText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Manage Environment/input_Search_R258165063082313757_sort_widge_49344e (1)'), 
    'SCIM_API_3')

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Manage Environment/a_SAP_SCIM_API_3'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Manage Environment/img_Link_apex-edit-pencil (4)'))

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_AddEdit Environment/select_Select any oneManual ProvisioningAut_6c8926 (1)'), 
    'Select any one\nManual Provisioning\nAuto Provisioning')

WebUI.verifyElementPresent(findTestObject('Object Repository/Anand_SFPSAutomation/Page_AddEdit Environment/label_API Enabled_u-checkbox (1)'), 
    0)

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_AddEdit Environment/td_SCIM_PKG_Create_User'), 
    'SCIM_PKG_Create_User')

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_AddEdit Environment/td_Yes'), 'Yes')

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_AddEdit Environment/td_SCIM_PKG_Update_User'), 
    'SCIM_PKG_Update_User')

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_AddEdit Environment/td_Yes_1'), 'Yes')

WebUI.verifyElementPresent(findTestObject('Object Repository/Anand_SFPSAutomation/Page_AddEdit Environment/td_SCIM_PKG_Deactivate_User'), 
    0)

WebUI.verifyElementPresent(findTestObject('Object Repository/Anand_SFPSAutomation/Page_AddEdit Environment/td_Yes_2'), 0)

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_AddEdit Environment/td_Immediately (1)'), 
    'Immediately')

WebUI.verifyElementPresent(findTestObject('Object Repository/Anand_SFPSAutomation/Page_AddEdit Environment/td_1 (1)'), 0)

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_AddEdit Environment/td_SAP Directory'), 
    'SAP Directory')

WebUI.verifyElementPresent(findTestObject('Object Repository/Anand_SFPSAutomation/Page_AddEdit Environment/td_Yes_3'), 0)

WebUI.verifyElementPresent(findTestObject('Object Repository/Anand_SFPSAutomation/Page_AddEdit Environment/td_Yes_4'), 0)

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_AddEdit Environment/img_Link_apex-edit-pencil (1)'))

WebUI.verifyElementPresent(findTestObject('Object Repository/Anand_SFPSAutomation/Page_AddEdit Environment/div_YesNo (1)'), 
    0)

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_AddEdit Environment/div_YesNo_1 (1)'), 
    'Yes No')

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_AddEdit Environment/select_- Select a Value -SCIM_PKG_Assign_Me_26260e (1)'), 
    '- Select a Value -\nSCIM_PKG_Assign_Members\nSCIM_PKG_Create_Group\nSCIM_PKG_Create_User\nSCIM_PKG_Deactivate_User\nSCIM_PKG_Get_User\nSCIM_PKG_List_Groups\nSCIM_PKG_List_Users\nSCIM_PKG_Probe\nSCIM_PKG_Proxy_Groups\nSCIM_PKG_Proxy_Users\nSCIM_PKG_Revoke_Members\nSCIM_PKG_Search_Group\nSCIM_PKG_Search_User\nSCIM_PKG_Update_User')

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_AddEdit Environment/select_- Select a Value -SCIM_PKG_Assign_Me_26260e_1 (1)'), 
    '- Select a Value -\nSCIM_PKG_Assign_Members\nSCIM_PKG_Create_Group\nSCIM_PKG_Create_User\nSCIM_PKG_Deactivate_User\nSCIM_PKG_Get_User\nSCIM_PKG_List_Groups\nSCIM_PKG_List_Users\nSCIM_PKG_Probe\nSCIM_PKG_Proxy_Groups\nSCIM_PKG_Proxy_Users\nSCIM_PKG_Revoke_Members\nSCIM_PKG_Search_Group\nSCIM_PKG_Search_User\nSCIM_PKG_Update_User')

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_AddEdit Environment/h2_SCIM Provisioning (1)'), 
    'SCIM Provisioning')

WebUI.verifyElementPresent(findTestObject('Object Repository/Anand_SFPSAutomation/Page_AddEdit Environment/p_Choose a SCIM target to provision roles f_02350f (1)'), 
    0)

WebUI.verifyElementPresent(findTestObject('Object Repository/Anand_SFPSAutomation/Page_AddEdit Environment/select_Legacy API (no SCIM)OCISAP Directory_d82c55 (1)'), 
    0)

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_AddEdit Environment/select_- Select a Datasource -SAP_SCIM_API__115db9'), 
    '- Select a Datasource -\nSAP_SCIM_API_DS_3 [OAuth 2.0]')

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_AddEdit Environment/input_SCIM Base URI_P42_SCIM_BASE_URI (1)'), 
    '')

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_AddEdit Environment/button_Cancel (5)'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_AddEdit Environment/button_Cancel (4)'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Manage Environment/button_Remove Filter_1'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Manage Environment/a_Environment Name'))

WebUI.setText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Manage Environment/input_Search_R258165063082313757_sort_widge_49344e (1)'), 
    'SFDC_Env2')

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Manage Environment/a_SFDC_Env2'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Manage Environment/img_Link_apex-edit-pencil (4)'))

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_AddEdit Environment/select_Select any oneManual ProvisioningAut_6c8926 (1)'), 
    'Select any one\nManual Provisioning\nAuto Provisioning')

WebUI.verifyElementPresent(findTestObject('Object Repository/Anand_SFPSAutomation/Page_AddEdit Environment/label_API Enabled_u-checkbox (1)'), 
    0)

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_AddEdit Environment/td_SCIM_PKG_Create_User'), 
    'SCIM_PKG_Create_User')

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_AddEdit Environment/td_Yes'), 'Yes')

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_AddEdit Environment/td_SCIM_PKG_Update_User'), 
    'SCIM_PKG_Update_User')

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_AddEdit Environment/td_Yes_1'), 'Yes')

WebUI.verifyElementPresent(findTestObject('Object Repository/Anand_SFPSAutomation/Page_AddEdit Environment/td_SCIM_PKG_Deactivate_User'), 
    0)

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_AddEdit Environment/td_Yes_2'), 'Yes')

WebUI.verifyElementPresent(findTestObject('Object Repository/Anand_SFPSAutomation/Page_AddEdit Environment/td_Immediately (1)'), 
    0)

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_AddEdit Environment/td_1 (1)'), '1')

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_AddEdit Environment/td_Salesforce'), 
    'Salesforce')

WebUI.verifyElementPresent(findTestObject('Object Repository/Anand_SFPSAutomation/Page_AddEdit Environment/td_Yes_3'), 0)

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_AddEdit Environment/td_Yes_4'), 'Yes')

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_AddEdit Environment/img_Link_apex-edit-pencil (1)'))

WebUI.verifyElementPresent(findTestObject('Object Repository/Anand_SFPSAutomation/Page_AddEdit Environment/div_YesNo (2)'), 
    0)

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_AddEdit Environment/select_- Select a Value -SCIM_PKG_Assign_Me_26260e (2)'), 
    '- Select a Value -\nSCIM_PKG_Assign_Members\nSCIM_PKG_Create_Group\nSCIM_PKG_Create_User\nSCIM_PKG_Deactivate_User\nSCIM_PKG_Get_User\nSCIM_PKG_List_Groups\nSCIM_PKG_List_Users\nSCIM_PKG_Probe\nSCIM_PKG_Proxy_Groups\nSCIM_PKG_Proxy_Users\nSCIM_PKG_Revoke_Members\nSCIM_PKG_Search_Group\nSCIM_PKG_Search_User\nSCIM_PKG_Update_User')

WebUI.verifyElementPresent(findTestObject('Object Repository/Anand_SFPSAutomation/Page_AddEdit Environment/select_- Select a Value -SCIM_PKG_Assign_Me_26260e_1 (2)'), 
    0)

WebUI.verifyElementPresent(findTestObject('Object Repository/Anand_SFPSAutomation/Page_AddEdit Environment/div_YesNo_1 (2)'), 
    0)

WebUI.verifyElementPresent(findTestObject('Object Repository/Anand_SFPSAutomation/Page_AddEdit Environment/h2_SCIM Provisioning (2)'), 
    0)

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_AddEdit Environment/p_Choose a SCIM target to provision roles f_02350f (2)'), 
    'Choose a SCIM target to provision roles for this environment through SCIM. Leave the target on "Legacy API (no SCIM)" to keep using the Create / Update / Deactivate objects above.')

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_AddEdit Environment/select_Legacy API (no SCIM)OCISAP Directory_d82c55 (2)'), 
    'Legacy API (no SCIM)\nOCI\nSAP Directory\nSAP IPS Proxy\nSalesforce')

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_AddEdit Environment/select_- Select a Datasource -SFDC_DS OAuth 2.0'), 
    '- Select a Datasource -\nSFDC_DS [OAuth 2.0]')

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_AddEdit Environment/input_SCIM Base URI_P42_SCIM_BASE_URI (2)'), 
    '')

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_AddEdit Environment/button_Cancel (6)'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_AddEdit Environment/button_Cancel (4)'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Manage Environment/button_Remove Filter_1'))

WebUI.closeBrowser()

