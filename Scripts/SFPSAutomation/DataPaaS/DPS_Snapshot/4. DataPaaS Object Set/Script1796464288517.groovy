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
import java.text.SimpleDateFormat as SimpleDateFormat
import java.util.Date as Date
import java.time.LocalDate as LocalDate
import java.time.format.DateTimeFormatter as DateTimeFormatter
import com.kms.katalon.core.util.KeywordUtil as KeywordUtil

WebUI.openBrowser('')

WebUI.navigateToUrl(GlobalVariable.URL) //IQA or Prod. Profile should be selected during execution

WebUI.maximizeWindow()

WebUI.setText(findTestObject('Object Repository/Page_Login/input_Summer 2025_P101_COMPANY (1)'), 'KAT')

WebUI.setText(findTestObject('Object Repository/Page_Login/input_OR CONTINUE WITH_P101_USERNAME (6)'), 'KATADMIN')

WebUI.setEncryptedText(findTestObject('Object Repository/Page_Login/input_New_P101_PASSWORD (6)'), 'Ioqy8emDrxi5mkiNQATzxQ==')

WebUI.enhancedClick(findTestObject('Object Repository/Page_Login/button_Login (6)'))

//Object set
WebUI.click(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Home/span_DataProbe_a-TreeView-toggle (3)'))

WebUI.click(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Home/span_Manage Snapshot_a-TreeView-toggle (1)'))

WebUI.click(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Home/a_Manage Object Set'))

WebUI.setText(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Manage Object Set/input_Create_R214651720348441644_search_field'), 
    'EBizApp_New_ObjSet')

WebUI.click(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Manage Object Set/button_Go'))

WebUI.click(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Manage Object Set/a_EBizApp_New_ObjSet'))

WebUI.click(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_AddEdit Objectset/td_User_DPS'))

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_AddEdit Objectset/td_User_DPS'), 
    'User_DPS')

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_AddEdit Objectset/td_Entry_Menu_DPS'), 
    'Entry_Menu_DPS')

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_AddEdit Objectset/td_Entry_Responsibility_DPS'), 
    'Entry_Responsibility_DPS')

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_AddEdit Objectset/td_Entry_FormFunctions_DPS'), 
    'Entry_FormFunctions_DPS')

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_AddEdit Objectset/td_Entry_ConcurrentProgram_DPS'), 
    'Entry_ConcurrentProgram_DPS')

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_AddEdit Objectset/td_Entry_RequestGroup_DPS'), 
    'Entry_RequestGroup_DPS')

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_AddEdit Objectset/td_Attribute_DPS'), 
    'Attribute_DPS')

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_AddEdit Objectset/td_UserEntry_DPS'), 
    'UserEntry_DPS')

WebUI.verifyElementText(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_AddEdit Objectset/td_EntryHierarchy_DPS'), 
    'EntryHierarchy_DPS')

WebUI.click(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_AddEdit Objectset/button_Cancel'))

WebUI.click(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Manage Object Set/button_Remove Filter'))

WebUI.closeBrowser()

