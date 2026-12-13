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

WebUI.navigateToUrl(GlobalVariable.URL) //IQA or Prod. Profile should be selected during execution

WebUI.maximizeWindow()

WebUI.setText(findTestObject('Object Repository/Page_Login/input_Summer 2025_P101_COMPANY (3)'), 'KAT')

WebUI.setText(findTestObject('Object Repository/Page_Login/input_OR CONTINUE WITH_P101_USERNAME (8)'), 'KATADMIN')

WebUI.setEncryptedText(findTestObject('Object Repository/Page_Login/input_New_P101_PASSWORD (8)'), 'Ioqy8emDrxi5mkiNQATzxQ==')

WebUI.enhancedClick(findTestObject('Object Repository/Page_Login/button_Reset Password_loginBtn (1)'))

//Position Mapping
WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Home/span_ARCPaaS_a-TreeView-toggle (1)'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Home/span_Administration_a-TreeView-toggle (1)'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Home/span_Manage Backup_a-TreeView-toggle'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Home/a_Manage People Positions'))

WebUI.setText(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Manage People Positions/input_Manage People Position_R9879656082735_03ea55'), 
    'IT Auditor1')

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Manage People Positions/button_Go'))

WebUI.verifyElementPresent(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Manage People Positions/td_IT Auditor1'), 
    0)

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Manage People Positions/td_IT Auditor1_1'), 
    'IT Auditor1')

WebUI.verifyElementPresent(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Manage People Positions/td_Test Entity 1'), 
    0)

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Manage People Positions/td_Manual'), 
    'Manual')

WebUI.verifyElementPresent(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Manage People Positions/td_Active'), 
    0)

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Manage People Positions/button_Remove Filter'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Manage People Positions/a_Inbox'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Home/span_ARCPaaS_a-TreeView-toggle (1)'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Home/span_Administration_a-TreeView-toggle (1)'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Home/span_Manage Environment_a-TreeView-toggle'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Home/a_Map  Link DataSources'))

WebUI.verifyElementPresent(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Enterprise IT Map/td_EBizApp_JDBC_Env'), 
    0)

WebUI.verifyElementPresent(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Enterprise IT Map/td_Operations'), 
    0)

WebUI.verifyElementPresent(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Enterprise IT Map/td_EIA-391_IDM'), 
    0)

WebUI.verifyElementPresent(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Enterprise IT Map/td_Identity Source'), 
    0)

WebUI.verifyElementPresent(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Enterprise IT Map/td_Users'), 
    0)

WebUI.verifyElementPresent(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Enterprise IT Map/td_FSOD.FSOD_USER_ALL.USER_NAME  FSOD.FSOD__6ece86'), 
    0)

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Enterprise IT Map/img_Actions_apex-edit-page'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Create  Edit Mapping/button_Cancel'))

WebUI.closeBrowser()

