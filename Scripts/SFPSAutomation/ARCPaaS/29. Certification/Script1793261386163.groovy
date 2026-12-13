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

WebUI.setText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Login/input_Spring 2025_P101_COMPANY (10)'), 'ATC2')

WebUI.setText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Login/input_OR CONTINUE WITH_P101_USERNAME (10)'),
	'ANANDBABU1')

WebUI.setEncryptedText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Login/input_New_P101_PASSWORD (10)'),
	'Ioqy8emDrxi5mkiNQATzxQ==')

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Login/button_Login (9)'))

//Certification
WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Home/span_Help_a-TreeView-toggle (9)'))

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Home/span_Audit Manager_a-TreeView-toggle (10)'))

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Home/span_Issues_a-TreeView-toggle (1)'))

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Home/a_Manage Certification'))

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Certification/img_Actions_apex-edit-pencil'))

//Adding failure handling; if in case, the Certification is in Draft status
WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Certification - General/span_Certification Items'), FailureHandling.OPTIONAL)

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Certification - Certification Items/span_Respondents'), FailureHandling.OPTIONAL)

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Certification - Respondents/span_Scheduling'), FailureHandling.OPTIONAL)

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Certification - Scheduling/span_Ownership'), FailureHandling.OPTIONAL)

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Certification - Ownership/span_Reminders'), FailureHandling.OPTIONAL)

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Certification - Reminders/button_Cancel'), FailureHandling.OPTIONAL)

WebUI.closeBrowser()
