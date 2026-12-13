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

//Bulk Upload
WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Home/span_Help_a-TreeView-toggle (4)'))

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Home/span_Audit Manager_a-TreeView-toggle (5)'))

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Home/span_GRC Libraries_a-TreeView-toggle (2)'))

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Home/a_Bulk Upload'))

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Bulk Upload/button_Previous Uploads_R86352826001050_col_a606ac'))

WebUI.setText(findTestObject('Object Repository/ARCPaaS/Page_Bulk Upload/input_Previous Uploads_R86352826001050_sear_4c757e'), 
    'ASSET')

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Bulk Upload/button_Go'))
WebUI.delay(5)
WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Bulk Upload/img_Completed_view-details'))
WebUI.delay(5)
WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Bulk Upload/span_Uploaded Records_ui-button-icon ui-ico_29703e'))
WebUI.delay(5)
WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Bulk Upload/button_Remove Filter'), FailureHandling.OPTIONAL)
WebUI.delay(5)
WebUI.setText(findTestObject('Object Repository/ARCPaaS/Page_Bulk Upload/input_Previous Uploads_R86352826001050_sear_4c757e'), 
    'TEST_PROC')
WebUI.delay(5)
WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Bulk Upload/button_Go'))
WebUI.delay(5)
WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Bulk Upload/img_Completed_view-details'))
WebUI.delay(5)
WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Bulk Upload/span_Uploaded Records_ui-button-icon ui-ico_29703e'))
WebUI.delay(5)
WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Bulk Upload/button_Remove Filter'), FailureHandling.OPTIONAL)
WebUI.delay(5)
WebUI.setText(findTestObject('Object Repository/ARCPaaS/Page_Bulk Upload/input_Previous Uploads_R86352826001050_sear_4c757e'), 
    'REGULATION')
WebUI.delay(5)
WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Bulk Upload/button_Go'))
WebUI.delay(5)
WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Bulk Upload/img_Completed_view-details'))
WebUI.delay(5)
WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Bulk Upload/span_Uploaded Records_ui-button-icon ui-ico_29703e'))
WebUI.delay(5)
WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Bulk Upload/button_Remove Filter'), FailureHandling.OPTIONAL)
WebUI.delay(5)
WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Bulk Upload/a_Inbox'))

WebUI.closeBrowser()
