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

WebUI.setText(findTestObject('Object Repository/Page_Login/input_Summer 2025_P101_COMPANY (3)'), 'KAT')

WebUI.setText(findTestObject('Object Repository/Page_Login/input_OR CONTINUE WITH_P101_USERNAME (8)'), 'KATADMIN')

WebUI.setEncryptedText(findTestObject('Object Repository/Page_Login/input_New_P101_PASSWORD (8)'), 'Ioqy8emDrxi5mkiNQATzxQ==')

WebUI.enhancedClick(findTestObject('Object Repository/Page_Login/button_Reset Password_loginBtn (1)'))

//Role Mapping
WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Home/span_ARCPaaS_a-TreeView-toggle (1)'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Home/span_Administration_a-TreeView-toggle (1)'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Home/span_Manage Backup_a-TreeView-toggle'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Home/a_Manage People Positions'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Manage People Positions/span_Role Mapping'))

WebUI.setText(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_People Role Mapping/input_People Role IG_R55478793514907110_ig__8899a0'),
	'BR1')

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_People Role Mapping/button_Go'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_People Role Mapping/td_BR1'))

WebUI.verifyElementPresent(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_People Role Mapping/td_BR1'),
	0)

WebUI.verifyElementPresent(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_People Role Mapping/td_IT Auditor1'),
	0)

WebUI.verifyElementPresent(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_People Role Mapping/td_IT Auditor1_1'),
	0)

WebUI.verifyElementPresent(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_People Role Mapping/td_Test Entity 1'),
	0)

WebUI.verifyElementPresent(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_People Role Mapping/td_27-AUG-26'),
	0)

WebUI.verifyElementPresent(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_People Role Mapping/td_KATADMIN'),
	0)

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_People Role Mapping/button_concat(Search for , , BR1, , )_a-But_c6b3ad'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_People Role Mapping/a_Inbox'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Home/span_Help_a-TreeView-toggle'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Home/span_Access Monitor_a-TreeView-toggle'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Home/span_Mitigate Violations_a-TreeView-toggle'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Home/a_Manage Role'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Entry Simulation Details/span_Manage People Role'))

WebUI.setText(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Manage People Role/input_Create People Role_R34954339404166111_c16244'),
	'BR1')

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Manage People Role/button_Go'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Manage People Role/img_MARIAB1_BR1'))

WebUI.verifyElementPresent(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Manage People Role/td_Oracle EBS'),
	0)

WebUI.verifyElementPresent(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Manage People Role/td_ICX_PURCHASING'),
	0)

WebUI.verifyElementPresent(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Manage People Role/td_Purchasing'),
	0)

WebUI.verifyElementPresent(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Manage People Role/td_Oracle EBS_1'),
	0)

WebUI.verifyElementPresent(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Manage People Role/td_RECEIVABLE_ROLE_FR'),
	0)

WebUI.verifyElementPresent(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Manage People Role/td_Workflow Receivable Role France'),
	0)

WebUI.verifyElementPresent(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Manage People Role/td_Hybris'),
	0)

WebUI.verifyElementPresent(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Manage People Role/td_admingroup'),
	0)

WebUI.verifyElementPresent(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Manage People Role/td_admingroup_1'),
	0)

WebUI.verifyElementPresent(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Manage People Role/td_Hybris_1'),
	0)

WebUI.verifyElementPresent(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Manage People Role/td_employeegroup'),
	0)

WebUI.verifyElementPresent(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Manage People Role/td_employeegroup_1'),
	0)

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Manage People Role/span_Entitlement details for BR1_ui-button-_951959'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/EIA-391/Page_Manage People Role/button_Remove Filter'))

WebUI.closeBrowser()
