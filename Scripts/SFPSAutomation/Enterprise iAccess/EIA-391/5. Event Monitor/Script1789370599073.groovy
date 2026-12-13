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

//Event Monitor
WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Home/span_MonitorPaaS_a-TreeView-toggle (1)'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Home/a_Event Monitor'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Event Monitor/button_Environment_P49_ENVIRONMENT_lov_btn'))

WebUI.setText(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Event Monitor/input_Close_a-PopupLOV-search apex-item-text'), 
    'EIA-391_IDM')

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Event Monitor/span_EIA-391_IDM'))

WebUI.selectOptionByValue(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Event Monitor/select_Select any oneReceivedTriggeredDebou_2ec6f9'), 
    'RECEIVED', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Event Monitor/select_Select any oneReceivedTriggeredDebou_2ec6f9'), 
    'TRIGGERED', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Event Monitor/select_Select any oneReceivedTriggeredDebou_2ec6f9'), 
    'DEBOUNCED', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Event Monitor/select_Select any oneReceivedTriggeredDebou_2ec6f9'), 
    'FAILED', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Event Monitor/select_Select any oneReceivedTriggeredDebou_2ec6f9'), 
    'REJECTED', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Event Monitor/select_Select any oneReceivedTriggeredDebou_2ec6f9'), 
    'VALIDATED', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Event Monitor/select_Select any oneReceivedTriggeredDebou_2ec6f9'), 
    'EXTRACTED', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Event Monitor/select_Select any oneReceivedTriggeredDebou_2ec6f9'), 
    'ROUTED', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Event Monitor/select_Select any oneReceivedTriggeredDebou_2ec6f9'), 
    'COMPLETED', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Event Monitor/select_Select any oneReceivedTriggeredDebou_2ec6f9'), 
    'PARTIALLY_COMPLETED', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Event Monitor/select_Select any oneGenericOracle OICSucce_b8f2fd'), 
    'GENERIC', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Event Monitor/select_Select any oneGenericOracle OICSucce_b8f2fd'), 
    'ORACLE_OIC', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Event Monitor/select_Select any oneGenericOracle OICSucce_b8f2fd'), 
    'SUCCESSFACTORS', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Event Monitor/select_Select any oneGenericOracle OICSucce_b8f2fd'), 
    'WORKDAY', true)

WebUI.selectOptionByIndex(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Event Monitor/select_Select any oneGenericOracle OICSucce_b8f2fd'), 
    0)

WebUI.selectOptionByValue(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Event Monitor/select_Select any oneHireJob ChangeManager _8a9283'), 
    'HIRE', true)

WebUI.selectOptionByIndex(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Event Monitor/select_Select any oneReceivedTriggeredDebou_2ec6f9'), 
    0)

WebUI.selectOptionByValue(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Event Monitor/select_Select any oneHireJob ChangeManager _8a9283'), 
    'JOB_CHANGE', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Event Monitor/select_Select any oneHireJob ChangeManager _8a9283'), 
    'MANAGER_CHANGE', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Event Monitor/select_Select any oneHireJob ChangeManager _8a9283'), 
    'POSITION_CHANGE', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Event Monitor/select_Select any oneHireJob ChangeManager _8a9283'), 
    'TERMINATION', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Event Monitor/select_Select any oneHireJob ChangeManager _8a9283'), 
    'TRANSFER', true)

WebUI.selectOptionByIndex(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Event Monitor/select_Select any oneHireJob ChangeManager _8a9283'), 
    0)

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Event Monitor/button_Environment_P49_ENVIRONMENT_lov_btn'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Event Monitor/button_Select any one'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Event Monitor/span_Routing Log'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Routing Monitor Console/span_Routing Rules'))

WebUI.closeBrowser()
