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

WebUI.navigateToUrl(GlobalVariable.URL //IQA or Prod. Profile should be selected during execution
    )

WebUI.maximizeWindow()

WebUI.setText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Login/input_Spring 2025_P101_COMPANY (10)'), 'KAT')

WebUI.setText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Login/input_OR CONTINUE WITH_P101_USERNAME (10)'), 
    'KATADMIN')

WebUI.setEncryptedText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Login/input_New_P101_PASSWORD (10)'), 
    'Ioqy8emDrxi5mkiNQATzxQ==')

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Login/button_Login (9)'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Home/span_DataProbe_a-TreeView-toggle (7)'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Home/span_Manage Snapshot_a-TreeView-toggle (4)'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Home/a_Guided Onboarding'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Files Onboarded/button_(Value Required)_P29_ENVIRONMENT_lov_btn'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Files Onboarded/li_Z_DPS112_Env3a'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Files Onboarded/button_Create'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Guided Onboarding Wizard/span_Choose File'))

WebUI.uploadFile(findTestObject('Anand_SFPSAutomation/Page_Guided Onboarding Wizard/span_Choose File'), 'C:\\Users\\Anandkumar Venkatara\\Downloads\\Book4_EBSRoles.csv')

WebUI.delay(20)

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Guided Onboarding Wizard/button_Start a new onboarding'), FailureHandling.OPTIONAL)

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Guided Onboarding Wizard/button_Mapping Profile_P24_PROFILE_ID_lov_btn'))

WebUI.setText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Guided Onboarding Wizard/input_Search_a-PopupLOV-search apex-item-text'),
	'EBS_Entry')

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Guided Onboarding Wizard/button_Search_a-Button a-PopupLOV-doSearch'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Guided Onboarding Wizard/span_EBS_Entry'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Guided Onboarding Wizard/button_Adapt Profile'), FailureHandling.OPTIONAL)

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Guided Onboarding Wizard/button_Next'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Transformation Rule/button_Create'))

WebUI.selectOptionByValue(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Transformation Rule/select_- Select any one -AppendFilterReplace (direct)Replace (lookup)SplitText Field'),
	'RPLCD', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Transformation Rule/select_- Select any one -AppendFilterReplace (direct)Replace (lookup)SplitText Field'),
	'RPLCD', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Transformation Rule/select_- Select any one -AppendFilterReplace (direct)Replace (lookup)SplitText Field'),
	'RPLCD', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Transformation Rule/select_- Select any one -AppendFilterReplace (direct)Replace (lookup)SplitText Field'),
	'RPLCD', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Transformation Rule/select_- Select any one -NAMEDISPLAY_NAMEDE_6a3233'),
	'1466', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Transformation Rule/select_- Select any one -NAMEDISPLAY_NAMEDE_6a3233'),
	'1466', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Transformation Rule/select_- Select any one -NAMEDISPLAY_NAMEDE_6a3233'),
	'1466', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Transformation Rule/select_- Select any one -NAMEDISPLAY_NAMEDE_6a3233'),
	'1466', true)

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Transformation Rule/input_New Transformation Item_P23_NEW_ITEM'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Transformation Rule/input_New Transformation Item_P23_NEW_ITEM'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Transformation Rule/input_New Transformation Item_P23_NEW_ITEM'))

WebUI.setText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Transformation Rule/input_New Transformation Item_P23_NEW_ITEM'),
	'newEntryTypeID')

WebUI.selectOptionByValue(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Transformation Rule/select_- Select any one -VARCHAR2'),
	'VARCHAR2', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Transformation Rule/select_- Select any one -VARCHAR2'),
	'VARCHAR2', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Transformation Rule/select_- Select any one -VARCHAR2'),
	'VARCHAR2', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Transformation Rule/select_- Select any one -VARCHAR2'),
	'VARCHAR2', true)

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Transformation Rule/input_Old Value_P23_OLD_VALUE'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Transformation Rule/input_Old Value_P23_OLD_VALUE'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Transformation Rule/input_Old Value_P23_OLD_VALUE'))

WebUI.setText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Transformation Rule/input_Old Value_P23_OLD_VALUE'),
	'EBSRole')

WebUI.setText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Transformation Rule/input_New Value_P23_NEW_VALUE'),
	'')

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Transformation Rule/input_New Value_P23_NEW_VALUE'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Transformation Rule/input_New Value_P23_NEW_VALUE'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Transformation Rule/input_New Value_P23_NEW_VALUE'))

WebUI.setText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Transformation Rule/input_New Value_P23_NEW_VALUE'),
	'Role')

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Transformation Rule/button_Create (1)'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Transformation Rule/button_Create (1)'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Transformation Rule/button_Create (1)'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Transformation Rule/button_Create (1)'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Transformation Rule/button_Continue'))

WebUI.doubleClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Map Columns/td_NAME'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Map Columns/input_newEntryTypeID_C19855724678657308'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Map Columns/button_newEntryTypeID_C19855724678657308_lov_btn'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Map Columns/h1_Search'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Map Columns/button_Show More'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Map Columns/li_ENTRY_TYPE_ID'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Map Columns/input_newEntryTypeID_C19855724678657308'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Map Columns/button_newEntryTypeID_C19855724678657308_lov_btn'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Map Columns/li_SOURCE_KEY'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Map Columns/td_Effective_Date_a-GV-cell u-tS is-focused'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Map Columns/button_newEntryTypeID_C19855724678657308_lov_btn'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Map Columns/li_EFFECTIVE_DATE'))

WebUI.setText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Map Columns/textarea_Floating overflow cell content_C19_5c3127'),
	'YYYY-MM-DD')

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Map Columns/button_Continue'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Review  Validate/button_Run Validation'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Review  Validate/button_Continue'))

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Execute Import/h2_Validation Pending'),
	'Validation Pending')

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Execute Import/div_Validation has not been executed yet. P_951a71'),
	'Validation has not been executed yet. Please run the validation process to check your data before proceeding.')

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Execute Import/button_Go Back'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Review  Validate/button_Go Back'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Map Columns/button_Cancel'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Guided Onboarding Wizard/button_Cancel'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Files Onboarded/button_(Value Required)_P29_ENVIRONMENT_lov_btn (1)'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Files Onboarded/li_Z_DPS112_Env3a (1)'))

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Files Onboarded/td_IN PROGRESS'), 'IN PROGRESS')

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Files Onboarded/button_(Value Required)_P29_ENVIRONMENT_lov_btn (1)'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Files Onboarded/span_Search_ui-button-icon ui-icon ui-icon-_f5db52'))

//DPS-194
WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Home/span_DataProbe_a-TreeView-toggle'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Home/span_Manage Snapshot_a-TreeView-toggle'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Home/a_Guided Onboarding'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Files Onboarded/button_(Value Required)_P29_ENVIRONMENT_lov_btn (1)'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Files Onboarded/li_Z_DPS112_IDS'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Files Onboarded/span_Actions_fa fa-eye (1)'))

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Summary  History/td_WIZ_NETWORKUSERS_BOOK1_461707_381791_202_078418'),
	'WIZ_NETWORKUSERS_BOOK1_461707_381791_202610120009_279', FailureHandling.OPTIONAL)

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Summary  History/td_(DTP)WIZ_NETWORKUSERS_BOOK1_461707_381791'),
	'(DTP)WIZ_NETWORKUSERS_BOOK1_461707_381791', FailureHandling.OPTIONAL)

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Summary  History/td_Z_DPS112_IDS_LF'),
	'Z_DPS112_IDS_LF', FailureHandling.OPTIONAL)

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Summary  History/h2_Step 6 - Summary  History'),
	'Step 6 - Summary & History', FailureHandling.OPTIONAL)

//ENd DPS-194
WebUI.closeBrowser()
