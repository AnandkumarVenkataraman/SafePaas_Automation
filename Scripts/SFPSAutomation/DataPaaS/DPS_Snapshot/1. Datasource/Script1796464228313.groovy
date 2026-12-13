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

//Datasource
WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Home/span_MonitorPaaS_a-TreeView-toggle'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Home/span_Event Monitor_a-TreeView-toggle'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Home/a_Manage Data Source'))

WebUI.selectOptionByLabel(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Manage Data Source/select_- Select an Environment -Coupa_Env1E_96777b'), 
    'EBizApp_New', false)

WebUI.setText(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Manage Data Source/input_Create_R119140564844328612_search_field'), 
    'EBizApp_New_DS')

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Manage Data Source/button_Go'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Manage Data Source/a_EBizApp_New_DS'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Manage Data Source/button_Cancel'))

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Manage Data Source/a_Completed'), 
    'Completed', FailureHandling.OPTIONAL)

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Manage Data Source/a_Completed'))

WebUI.back()

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Manage Data Source/button_Remove Filter'))

WebUI.selectOptionByValue(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Manage Data Source/select_- Select an Environment -Coupa_Env1E_96777b'), 
    '-1', true, FailureHandling.OPTIONAL)

WebUI.closeBrowser()

