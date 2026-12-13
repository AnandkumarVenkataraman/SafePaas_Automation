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

//DataPaaS snapshot extract
WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Home/span_DataProbe_a-TreeView-toggle (2)'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Home/a_Manage Snapshot (1)'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Manage Snapshot/button_Object Set_P0_OBJECT_SET_lov_btn (1)'))

WebUI.setText(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Manage Snapshot/input_Search_a-PopupLOV-search apex-item-text (1)'),
	'EBizApp_New_ObjSet')

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Manage Snapshot/button_Search_a-Button a-PopupLOV-doSearch (1)'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Manage Snapshot/span_EBizApp_New_ObjSet (1)'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Manage Snapshot/button_Extract Data'))

WebUI.selectOptionByValue(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Job Detail/select_-- Select any one ---- Local File --_88074c'),
	'0', true)

WebUI.selectOptionByLabel(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Job Detail/select_EBS_JDBC_DSEBS_XRef1_LocalEBizApp_Ne_424572'),
	'EBizApp_New_DS', false)

//get the current date time & seconds
//and set this as the snapshot extract's job name

def dateFormat = new SimpleDateFormat('ddMMyyyyHHmmss')

def currentDateTime = dateFormat.format(new Date())

def dpsEBSJob1 = 'DPESBS_' + currentDateTime

//end of getting the current date time & seconds

WebUI.setText(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Job Detail/input_(Value Required)_P30_SCHEDULER_JOB_NAME'),
	dpsEBSJob1)

WebUI.setText(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Job Detail/textarea_Comments_P30_SCHEDULER_JOB_COMMENTS'),
	'This DPS Snapshot extract is triggered by QA Automation')

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Job Detail/button_Create'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Manage Snapshot/button_Job initiated BABU123123_V1_t-Button_cbdd5b'))

WebUI.setText(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Manage Snapshot/input_Extract Data_mngSnap_search_field'),
	dpsEBSJob1)

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Manage Snapshot/button_Go'))

WebUI.delay(3000)

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Manage Snapshot/a_Error'), FailureHandling.OPTIONAL)

WebUI.closeBrowser()
