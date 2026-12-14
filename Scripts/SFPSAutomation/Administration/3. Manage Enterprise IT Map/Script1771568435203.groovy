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
import com.kms.katalon.core.util.KeywordUtil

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
WebUI.enhancedClick(findTestObject('Object Repository/Page_Home/span_ARCPaaS_a-TreeView-toggle'))

WebUI.enhancedClick(findTestObject('Object Repository/Page_Home/span_Administration_a-TreeView-toggle (8)'))

WebUI.enhancedClick(findTestObject('Object Repository/Page_Home/span_Manage Environment_a-TreeView-toggle'))

WebUI.enhancedClick(findTestObject('Object Repository/Page_Home/a_Map  Link DataSources'))

WebUI.navigateToUrl('https://us21n.safepaas.com/monitor/f?p=1001:44:12760728018545:::44::&cs=38UAbu1uImqQVgcPFYi1gNMXk4mjFVUkX1CNoY6_cRWMTtc7Hq5MrKmCvlCkrUZxO4uAQUSoPfLKwsT_1vZBTCw')

WebUI.verifyElementText(findTestObject('Object Repository/Page_Enterprise IT Map/td_EBizApp_JDBC_Env'), 'EBizApp_JDBC_Env')

WebUI.verifyElementText(findTestObject('Object Repository/Page_Enterprise IT Map/td_Operations'), 'Operations')

WebUI.verifyElementText(findTestObject('Object Repository/Page_Enterprise IT Map/td_Z_DPS112_IDS'), 'Z_DPS112_IDS')

WebUI.verifyElementText(findTestObject('Object Repository/Page_Enterprise IT Map/td_Identity Source'), 'Identity Source')

WebUI.verifyElementText(findTestObject('Object Repository/Page_Enterprise IT Map/td_Users'), 'Users')

WebUI.verifyElementText(findTestObject('Object Repository/Page_Enterprise IT Map/td_FSOD.FSOD_USER_ALL.USER_NAME  FSOD.FSOD__6ece86'),
	'FSOD.FSOD_USER_ALL.USER_NAME = FSOD.FSOD_NETWORK_USERS.IDENTITY_ID')

WebUI.verifyElementText(findTestObject('Object Repository/Page_Enterprise IT Map/td_EBizApp_JDBC_Env_1'), 'EBizApp_JDBC_Env')

WebUI.verifyElementText(findTestObject('Object Repository/Page_Enterprise IT Map/td_Operations_1'), 'Operations')

WebUI.verifyElementText(findTestObject('Object Repository/Page_Enterprise IT Map/td_SAP_S4HANA'), 'SAP_S4HANA')

WebUI.verifyElementText(findTestObject('Object Repository/Page_Enterprise IT Map/td_Operations_2'), 'Operations')

WebUI.verifyElementText(findTestObject('Object Repository/Page_Enterprise IT Map/td_Users_1'), 'Users')

WebUI.verifyElementText(findTestObject('Object Repository/Page_Enterprise IT Map/td_FSOD.FSOD_USER_ALL.USER_NAME  FSOD.FSOD__e2754c'),
	'FSOD.FSOD_USER_ALL.USER_NAME = FSOD.FSOD_USER_ALL.USER_NAME')

WebUI.enhancedClick(findTestObject('Object Repository/Page_Enterprise IT Map/button_Link Additional DataSources'))

WebUI.verifyElementText(findTestObject('Object Repository/Page_Link Additional DataSources/td_EBizApp_JDBC_Env'), 'EBizApp_JDBC_Env')

WebUI.verifyElementText(findTestObject('Object Repository/Page_Link Additional DataSources/td_EBS R12.2'), 'EBS R12.2')

WebUI.verifyElementText(findTestObject('Object Repository/Page_Link Additional DataSources/td_Enterprise iAccess'), 'Enterprise iAccess')

WebUI.verifyElementText(findTestObject('Object Repository/Page_Link Additional DataSources/td_EBS_Local'), 'EBS_Local')

WebUI.verifyElementText(findTestObject('Object Repository/Page_Link Additional DataSources/td_Y'), 'Y')

WebUI.enhancedClick(findTestObject('Object Repository/Page_Link Additional DataSources/a_Detail'))

WebUI.enhancedClick(findTestObject('Object Repository/Page_Link Additional DataSources/span_Mapping History_ui-button-icon ui-icon_e8cccc'))

WebUI.enhancedClick(findTestObject('Object Repository/Page_Link Additional DataSources/button_Back'))

WebUI.enhancedClick(findTestObject('Object Repository/Page_Enterprise IT Map/a_DataSource Explorer'))

WebUI.enhancedClick(findTestObject('Object Repository/Page_DataSource Explorer/span_'))

WebUI.enhancedClick(findTestObject('Object Repository/Page_DataSource Explorer/span__1'))

WebUI.enhancedClick(findTestObject('Object Repository/Page_DataSource Explorer/span__1'))

WebUI.enhancedClick(findTestObject('Object Repository/Page_DataSource Explorer/span_'))

WebUI.closeBrowser()
