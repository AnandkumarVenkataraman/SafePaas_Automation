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
	'ANANDBABU3')

WebUI.setEncryptedText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Login/input_New_P101_PASSWORD (10)'),
	'Ioqy8emDrxi5mkiNQATzxQ==')

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Login/button_Login (9)'))

//Security
WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Home/span_Help_a-TreeView-toggle (14)'))

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Home/span_Audit Manager_a-TreeView-toggle (16)'))

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Home/span_Analytics_a-TreeView-toggle (6)'))

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Home/a_Manage Assessments (2)'))
WebUI.takeScreenshot()
WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Assessment Plans/a_Inbox (2)'))

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Home/span_Help_a-TreeView-toggle (14)'))

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Home/span_Audit Manager_a-TreeView-toggle (16)'))

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Home/span_Assessments_a-TreeView-toggle (3)'))
WebUI.takeScreenshot()
WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Home/a_Manage Issues (3)'))

WebUI.selectOptionByValue(findTestObject('Object Repository/ARCPaaS/Page_Manage Issues/select_YesNo (1)'), 'Y', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/ARCPaaS/Page_Manage Issues/select_YesNo (1)'), 'N', true)
WebUI.takeScreenshot()
WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Manage Issues/a_Inbox'))

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Home/span_Help_a-TreeView-toggle (14)'))

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Home/span_Audit Manager_a-TreeView-toggle (16)'))

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Home/span_Issues_a-TreeView-toggle (3)'))

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Home/a_Manage Questionnaire (1)'))
WebUI.takeScreenshot()
WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Questionnaires/a_Manage Certification'))
WebUI.takeScreenshot()
WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Certification/a_Manage Certification Plans'))
WebUI.takeScreenshot()
WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Certification Plans/a_My Certifications'))
WebUI.takeScreenshot()
WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_My Certifications/a_Inbox (1)'))

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Home/span_Help_a-TreeView-toggle (14)'))

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Home/span_Audit Manager_a-TreeView-toggle (16)'))

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Home/span_Certifications_a-TreeView-toggle (2)'))

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Home/a_Manage Process'))
WebUI.takeScreenshot()
WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Process Management/a_Manage Risk'))
WebUI.takeScreenshot()
WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Risk Management/a_Manage Control'))
WebUI.takeScreenshot()
WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Control Management/a_Manage Assets'))
WebUI.takeScreenshot()
WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Assets/a_Manage Test Procedures'))
WebUI.takeScreenshot()
WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Test Procedures/a_Inbox (1)'))

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Home/span_Help_a-TreeView-toggle (14)'))

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Home/span_Audit Manager_a-TreeView-toggle (16)'))

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Home/span_GRC Libraries_a-TreeView-toggle (4)'))

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Home/a_Regulation (1)'))
WebUI.takeScreenshot()
WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Regulations/a_Bulk Upload'))
WebUI.takeScreenshot()
WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Bulk Upload/a_Manage Roles'))
WebUI.takeScreenshot()
WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Manage Roles/a_Assign Roles (1)'))
WebUI.takeScreenshot()
WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Assign Roles/a_Inbox'))

WebUI.closeBrowser()
