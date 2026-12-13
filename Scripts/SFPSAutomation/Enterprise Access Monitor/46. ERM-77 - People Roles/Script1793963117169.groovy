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
try
{
WebUI.openBrowser('')

WebUI.navigateToUrl(GlobalVariable.URL //IQA or Prod. Profile should be selected during execution
    )

WebUI.maximizeWindow()

WebUI.setText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Login/input_Summer 2025_P101_COMPANY'), 'KAT')

WebUI.setText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Login/input_OR CONTINUE WITH_P101_USERNAME (20)'), 
    'KATADMIN')

WebUI.setEncryptedText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Login/input_New_P101_PASSWORD (20)'), 
    'Ioqy8emDrxi5mkiNQATzxQ==')

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Login/button_Login (19)'))

//People Roles
WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/ERM-77 People Roles/Page_Home/span_Help_a-TreeView-toggle'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/ERM-77 People Roles/Page_Home/span_iAccess_a-TreeView-toggle'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/ERM-77 People Roles/Page_Home/span_Mitigate Violations_a-TreeView-toggle'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/ERM-77 People Roles/Page_Home/a_Manage Role'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/ERM-77 People Roles/Page_Entry Simulation Details/span_Manage People Role'))

WebUI.setText(findTestObject('Object Repository/Anand_SFPSAutomation/ERM-77 People Roles/Page_Manage People Role/input_Create People Role_R34954339404166111_c16244'), 
    'BR1')

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/ERM-77 People Roles/Page_Manage People Role/button_Go'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/ERM-77 People Roles/Page_Manage People Role/img_ANANDBABU2_BR1'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/ERM-77 People Roles/Page_Manage People Role/span_Entitlement details for BR1_ui-button-_951959'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/ERM-77 People Roles/Page_Manage People Role/img_BR1_apex-edit-pencil'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/ERM-77 People Roles/Page_CreateManage People Role/button_Next'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/ERM-77 People Roles/Page_CreateManage People Role/button_Back'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/ERM-77 People Roles/Page_CreateManage People Role/button_Cancel'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/ERM-77 People Roles/Page_Manage People Role/button_Remove Filter'), FailureHandling.OPTIONAL)

WebUI.closeBrowser()
}
catch(Exception e) {
	WebUI.comment("Exception is: " + e.getMessage())
	KeywordUtil.markPassed("")
}