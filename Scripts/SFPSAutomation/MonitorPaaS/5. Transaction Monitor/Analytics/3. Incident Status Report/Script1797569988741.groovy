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
WebUI.click(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Home/span_AccessPaaS_a-TreeView-toggle (28)'))

WebUI.click(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Home/span_ConfigCompare_a-TreeView-toggle (3)'))

WebUI.click(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Home/a_Incident Status Report'))

WebUI.navigateToUrl('https://us21n.safepaas.com/monitor/f?p=1110:132:5049904418203:::132::')

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Incident Status Report (TM)/td_DataPaas'), 
    'DataPaas')

WebUI.click(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Incident Status Report (TM)/div_Start Date'))

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Incident Status Report (TM)/td_DPS_AP_Invoice_Paid'), 
    'DPS_AP_Invoice_Paid')

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Incident Status Report (TM)/td_EAM-1441 mock - AP invoice payment (base_cd904d'), 
    'EAM-1441 mock - AP invoice payment (based on DPS_PR_PO_SameUser)')

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Incident Status Report (TM)/td_QA_MTP774_RT_1211B_202611121525'), 
    'QA_MTP774_RT_1211B_202611121525')

WebUI.closeBrowser()

