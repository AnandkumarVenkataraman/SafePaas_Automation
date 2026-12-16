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
WebUI.click(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Home/span_AccessPaaS_a-TreeView-toggle (27)'))

WebUI.click(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Home/span_MonitorPaaS_a-TreeView-toggle (17)'))

WebUI.click(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Home/a_Change Tracker Report (2)'))

WebUI.navigateToUrl('https://us21n.safepaas.com/monitor/f?p=1110:84:15564186657034:::84::')

WebUI.click(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Change Tracker Report/span_Filters DPS (1)'))

WebUI.selectOptionByValue(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Change Tracker Report/select_- Select any one -CloudERP_Env1Coupa_f70507 (1)'), 
    '5888', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Change Tracker Report/select_- Select any one -559_ObjectSet - 55_ab5198'), 
    '362354', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Change Tracker Report/select_- Select any one -CT_DEC4_V3_2026120_ce4a72'), 
    '378859', true)

WebUI.click(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Change Tracker Report/button_Run (3)'))

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Change Tracker Report/td_AP Employee Signing Limits V3'), 
    'AP Employee Signing Limits V3')

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Change Tracker Report/td_CT_DEC4_V3_202612040809_1048'), 
    'CT_DEC4_V3_202612040809_1048')

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Change Tracker Report/td_Signing Limit'), 
    'Signing Limit')

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Change Tracker Report/td_Name A Patankar - Operating Unit Vision _7ca993'), 
    'Name: A Patankar - Operating Unit: Vision Operations')

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Change Tracker Report/td_Update'), 'Update')

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Change Tracker Report/td_50000'), '50000')

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Change Tracker Report/td_50124'), '50124')

WebUI.closeBrowser()

