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
WebUI.delay(1)
WebUI.navigateToUrl(GlobalVariable.URL) //IQA or Prod. Profile should be selected during execution

WebUI.maximizeWindow()

WebUI.setText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Login/input_Spring 2025_P101_COMPANY (10)'), 'KAT')

WebUI.setText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Login/input_OR CONTINUE WITH_P101_USERNAME (10)'),
	'KATADMIN')

WebUI.setEncryptedText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Login/input_New_P101_PASSWORD (10)'),
	'Ioqy8emDrxi5mkiNQATzxQ==')

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Login/button_Login (9)'))

//POLM-626 - All Stories
WebUI.enhancedClick(findTestObject('Object Repository/POLM/Page_Home/span_Help_a-TreeView-toggle'))

WebUI.enhancedClick(findTestObject('Object Repository/POLM/Page_Home/span_AccessPaaS_a-TreeView-toggle'))

WebUI.enhancedClick(findTestObject('Object Repository/POLM/Page_Home/span_Analytics_a-TreeView-toggle'))

WebUI.enhancedClick(findTestObject('Object Repository/POLM/Page_Home/a_Manage Rules'))

WebUI.selectOptionByValue(findTestObject('Object Repository/POLM/Page_Manage Rules/select_Select any oneQAQA2'), '494', 
    true)

WebUI.selectOptionByValue(findTestObject('Object Repository/POLM/Page_Manage Rules/select_Select any oneQAQA2'), '500', 
    true)

WebUI.selectOptionByValue(findTestObject('Object Repository/POLM/Page_Manage Rules/select_Select any oneQAQA2'), '0', true)

WebUI.enhancedClick(findTestObject('Object Repository/POLM/Page_Manage Rules/a_Inbox'))

WebUI.enhancedClick(findTestObject('Object Repository/POLM/Page_Home/span_Help_a-TreeView-toggle'))

WebUI.enhancedClick(findTestObject('Object Repository/POLM/Page_Home/span_AccessPaaS_a-TreeView-toggle'))

WebUI.enhancedClick(findTestObject('Object Repository/POLM/Page_Home/span_Define Scope_a-TreeView-toggle'))

WebUI.enhancedClick(findTestObject('Object Repository/POLM/Page_Home/a_Manage Exceptions'))

WebUI.selectOptionByValue(findTestObject('Object Repository/POLM/Page_All Exceptions/select_Select any oneQAQA2'), '494', 
    true)

WebUI.selectOptionByValue(findTestObject('Object Repository/POLM/Page_All Exceptions/select_Select any oneQAQA2'), '500', 
    true)

WebUI.enhancedClick(findTestObject('Object Repository/POLM/Page_All Exceptions/a_Inbox'))

WebUI.enhancedClick(findTestObject('Object Repository/POLM/Page_Home/span_Help_a-TreeView-toggle'))

WebUI.enhancedClick(findTestObject('Object Repository/POLM/Page_Home/span_AccessPaaS_a-TreeView-toggle'))

WebUI.enhancedClick(findTestObject('Object Repository/POLM/Page_Home/span_Detect Violations_a-TreeView-toggle'))

WebUI.enhancedClick(findTestObject('Object Repository/POLM/Page_Home/a_Manage Corrective Action'))

WebUI.selectOptionByValue(findTestObject('Object Repository/POLM/Page_Manage Corrective Action/select_Select any oneQAQA2'), 
    '494', true)

WebUI.enhancedClick(findTestObject('Object Repository/POLM/Page_Manage Corrective Action/a_Actions'))

WebUI.selectOptionByValue(findTestObject('Object Repository/POLM/Page_Corrective Action/select_Select any OneTes558T2Test558T2Test558'), 
    '88208', true)

WebUI.enhancedClick(findTestObject('Object Repository/POLM/Page_Corrective Action/a_Inbox'))

WebUI.enhancedClick(findTestObject('Object Repository/POLM/Page_Home/span_Help_a-TreeView-toggle'))

WebUI.enhancedClick(findTestObject('Object Repository/POLM/Page_Home/span_AccessPaaS_a-TreeView-toggle'))

WebUI.enhancedClick(findTestObject('Object Repository/POLM/Page_Home/span_Dashboard_a-TreeView-toggle'))

WebUI.enhancedClick(findTestObject('Object Repository/POLM/Page_Home/a_Auto-Approval Email Report'))

WebUI.selectOptionByValue(findTestObject('Object Repository/POLM/Page_Auto-Approval Email Report/select_Select any oneQAQA2'), 
    '500', true)

WebUI.enhancedClick(findTestObject('Object Repository/POLM/Page_Auto-Approval Email Report/a_Inbox'))

WebUI.closeBrowser()
