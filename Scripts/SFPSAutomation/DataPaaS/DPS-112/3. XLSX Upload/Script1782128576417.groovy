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

//try
//{
WebUI.openBrowser('')

WebUI.navigateToUrl('https://prod.safepaas.com/monitor/f?p=1000:101::::::')

WebUI.click(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Guided Onboarding Wizard/button_Next'))

WebUI.click(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Transformation Rule/button_Continue'))

WebUI.click(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Map Columns/button_Target Object Type_P22_TARGET_OBJECT_90edd6'))

WebUI.setText(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Map Columns/input_Search_a-PopupLOV-search apex-item-text'), 
    'user')

WebUI.click(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Map Columns/button_Search_a-Button a-PopupLOV-doSearch'))

WebUI.click(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Map Columns/span_USER'))

WebUI.doubleClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Map Columns/td_LAST_NAME_a-GV-cell u-tS'))

WebUI.click(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Map Columns/button_LAST_NAME_C19855724678657308_lov_btn'))

WebUI.click(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Map Columns/li_LAST_NAME'))

WebUI.click(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Map Columns/td_DISPLAY_NAME_a-GV-cell u-tS is-focused'))

WebUI.click(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Map Columns/button_LAST_NAME_C19855724678657308_lov_btn'))

WebUI.click(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Map Columns/li_DISPLAY_NAME'))

WebUI.click(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Map Columns/input_EMAIL_ADDRESS_C19855724678657308'))

WebUI.click(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Map Columns/button_LAST_NAME_C19855724678657308_lov_btn'))

WebUI.click(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Map Columns/li_EMAIL_ADDRESS'))

WebUI.click(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Map Columns/input_EMAIL_ADDRESS_C19855724678657308'))

WebUI.click(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Map Columns/button_LAST_NAME_C19855724678657308_lov_btn'))

WebUI.click(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Map Columns/li_FIRST_NAME'))

WebUI.click(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Map Columns/input_EMAIL_ADDRESS_C19855724678657308'))

WebUI.click(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Map Columns/button_LAST_NAME_C19855724678657308_lov_btn'))

WebUI.click(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Map Columns/li_ACTIVE'))

WebUI.click(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Map Columns/input_EMAIL_ADDRESS_C19855724678657308'))

WebUI.click(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Map Columns/button_LAST_NAME_C19855724678657308_lov_btn'))

WebUI.click(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Map Columns/li_USER_NAME'))

WebUI.click(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Map Columns/input_EMAIL_ADDRESS_C19855724678657308'))

WebUI.click(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Map Columns/button_LAST_NAME_C19855724678657308_lov_btn'))

WebUI.click(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Map Columns/li_ORIG_ID'))

WebUI.click(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Map Columns/button_Continue'))

WebUI.click(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Review  Validate/button_Run Validation'))

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Review  Validate/td_You can proceed to Run Import'), 
    'You can proceed to Run Import')

WebUI.click(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Review  Validate/button_Continue'))

WebUI.click(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Execute Import/button_Run Import'))

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Execute Import/td_Completed correctly'), 
    'Completed correctly')

WebUI.click(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Execute Import/button_Continue'))

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Summary  History/td_0'), '0')

WebUI.click(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Summary  History/button_View Snapshot'))

WebUI.click(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Snapshot Details/button_Back'))

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Summary  History/span_Book4_EBSUsers.xlsx'), 
    'Book4_EBSUsers.xlsx')

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Summary  History/span_USER'), 
    'USER')

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Summary  History/span_14'), 
    '14')

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Summary  History/span_14_1'), 
    '14')

WebUI.click(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Summary  History/button_Close'))

WebUI.click(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Guided Onboarding Wizard/button_Cancel'))

WebUI.click(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Files Onboarded/button_(Value Required)_P29_ENVIRONMENT_lov_btn'))

WebUI.click(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Files Onboarded/li_Z_DPS112_Env3a'))

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Files Onboarded/td_COMPLETED'), 
    'COMPLETED')

WebUI.click(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Files Onboarded/span_Actions_fa fa-eye'))

WebUI.click(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Summary  History/button_Close'))

WebUI.click(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Files Onboarded/a_Inbox'))

WebUI.closeBrowser()

