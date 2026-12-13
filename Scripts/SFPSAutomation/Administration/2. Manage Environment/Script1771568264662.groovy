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
WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Home/span_ARCPaaS_a-TreeView-toggle (2)'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Home/span_Administration_a-TreeView-toggle (2)'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Home/a_Manage Environment'))

WebUI.setText(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Manage Environment/input_Create_R258165063082313757_search_field'), 
    'EBizApp_JDBC_Env', FailureHandling.OPTIONAL)

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Manage Environment/button_Go'))

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Manage Environment/td_EBizApp_JDBC_Env'), 
    'EBizApp_JDBC_Env', FailureHandling.OPTIONAL)

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Manage Environment/td_A'), 'A', FailureHandling.OPTIONAL)

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Manage Environment/td_EBS R12.2'), 
    'EBS R12.2', FailureHandling.OPTIONAL)

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Manage Environment/td_Operations'), 
    'Operations', FailureHandling.OPTIONAL)

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Manage Environment/img_Link_apex-edit-pencil'))

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_AddEdit Environment/span_Oracle EBS'), 
    'Oracle EBS', FailureHandling.OPTIONAL)

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_AddEdit Environment/td_Enterprise iAccess'), 
    'Enterprise iAccess', FailureHandling.OPTIONAL)

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_AddEdit Environment/td_EBizApp_JDBC_Env_CreateUserEIA'), 
    'EBizApp_JDBC_Env_CreateUserEIA', FailureHandling.OPTIONAL)

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_AddEdit Environment/td_Yes'), 
    'Yes', FailureHandling.OPTIONAL)

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_AddEdit Environment/td_EBizApp_JDBC_Env_UpdateUserEIA'), 
    'EBizApp_JDBC_Env_UpdateUserEIA')

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_AddEdit Environment/td_Yes_1'), 
    'Yes')

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_AddEdit Environment/td_EBizApp_JDBC_Env_DeactivateUserEIA'), 
    'EBizApp_JDBC_Env_DeactivateUserEIA', FailureHandling.OPTIONAL)

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_AddEdit Environment/td_Yes_2'), 
    'Yes', FailureHandling.OPTIONAL)

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_AddEdit Environment/td_Immediately'), 
    'Immediately', FailureHandling.OPTIONAL)

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_AddEdit Environment/td_7'), 
    '7', FailureHandling.OPTIONAL)

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_AddEdit Environment/button_Cancel'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Manage Environment/button_Remove Filter'), FailureHandling.OPTIONAL)

WebUI.closeBrowser()

