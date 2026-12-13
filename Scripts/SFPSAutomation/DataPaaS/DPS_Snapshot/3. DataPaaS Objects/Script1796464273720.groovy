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

//DPS Objects
WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Home/span_DataProbe_a-TreeView-toggle (4)'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Home/span_Manage Snapshot_a-TreeView-toggle (2)'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Home/a_Manage Object (1)'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Manage Objects/button_Environment_P0_ENVIRONMENT_lov_btn'))

WebUI.setText(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Manage Objects/input_Close_a-PopupLOV-search apex-item-text'), 
    'EBizApp_New')

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Manage Objects/span_EBizApp_New'))

WebUI.selectOptionByValue(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Manage Objects/select_- All -MonitorPaaSEntreprise Access _26767a'), 
    'EAM', true)

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Manage Objects/a_Attribute_DPS'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_AddEdit Object Details/span_Object Items (1)'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Object Items/button_Continue'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Apply Transformation Rule/button_Continue'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Column Selection/button_Save and Continue'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_View Sample/button_Continue'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Map to Target/button_Cancel'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_AddEdit Object Details/button_Cancel'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Manage Objects/a_EntryAttribute_DPS'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_AddEdit Object Details/span_Object Items (1)'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Object Items/button_Continue'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Apply Transformation Rule/button_Continue'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Column Selection/button_Save and Continue'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_View Sample/button_Continue'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Map to Target/button_Cancel'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_AddEdit Object Details/button_Cancel'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Manage Objects/a_EntryHierarchyAttribute_DPS'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_AddEdit Object Details/span_Object Items (1)'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Object Items/button_Continue'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Apply Transformation Rule/button_Continue'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Column Selection/button_Save and Continue'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_View Sample/button_Continue'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Map to Target/button_Cancel'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_AddEdit Object Details/button_Cancel'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Manage Objects/a_EntryHierarchy_DPS'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_AddEdit Object Details/span_Object Items (1)'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Object Items/button_Continue'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Apply Transformation Rule/button_Continue'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Column Selection/button_Save and Continue'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_View Sample/button_Continue'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Map to Target/button_Cancel'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_AddEdit Object Details/button_Cancel'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Manage Objects/a_Entry_ConcurrentProgram_DPS'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_AddEdit Object Details/span_Object Items (1)'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Object Items/button_Continue'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Apply Transformation Rule/button_Continue'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Column Selection/button_Save and Continue'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_View Sample/button_Continue'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Map to Target/button_Cancel'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_AddEdit Object Details/button_Cancel'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Manage Objects/a_Entry_FormFunctions_DPS'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_AddEdit Object Details/span_Object Items (1)'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Object Items/button_Continue'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Apply Transformation Rule/button_Continue'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Column Selection/button_Save and Continue'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_View Sample/button_Continue'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Map to Target/button_Cancel'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_AddEdit Object Details/button_Cancel'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Manage Objects/a_Entry_Grants_DPS'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_AddEdit Object Details/span_Object Items (1)'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Object Items/button_Continue'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Apply Transformation Rule/button_Continue'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Column Selection/button_Save and Continue'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_View Sample/button_Continue'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Map to Target/button_Cancel'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_AddEdit Object Details/button_Cancel'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Manage Objects/a_Entry_LocalRoles_DPS'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_AddEdit Object Details/span_Object Items (1)'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Object Items/button_Continue'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Apply Transformation Rule/button_Continue'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Column Selection/button_Save and Continue'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_View Sample/button_Continue'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Map to Target/button_Cancel'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_AddEdit Object Details/button_Cancel'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Manage Objects/a_Entry_Menu_DPS'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_AddEdit Object Details/span_Object Items (1)'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Object Items/button_Continue'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Apply Transformation Rule/button_Continue'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Column Selection/button_Save and Continue'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_View Sample/button_Continue'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Map to Target/button_Cancel'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_AddEdit Object Details/button_Cancel'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Manage Objects/a_Entry_RequestGroup_DPS'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_AddEdit Object Details/span_Object Items (1)'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Object Items/button_Continue'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Apply Transformation Rule/button_Continue'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Column Selection/button_Save and Continue'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_View Sample/button_Continue'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Map to Target/button_Cancel'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_AddEdit Object Details/button_Cancel'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Manage Objects/a_Entry_Responsibility_DPS'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_AddEdit Object Details/span_Object Items (1)'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Object Items/button_Continue'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Apply Transformation Rule/button_Continue'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Column Selection/button_Save and Continue'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_View Sample/button_Continue'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Map to Target/button_Cancel'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_AddEdit Object Details/button_Cancel'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Manage Objects/a_UserEntryAttribute_DPS'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_AddEdit Object Details/span_Object Items (1)'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Object Items/button_Continue'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Apply Transformation Rule/button_Continue'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Column Selection/button_Save and Continue'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_View Sample/button_Continue'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Map to Target/button_Cancel'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_AddEdit Object Details/button_Cancel'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Manage Objects/a_UserEntry_DPS'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_AddEdit Object Details/span_Object Items (1)'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Object Items/button_Continue'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Apply Transformation Rule/button_Continue'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Column Selection/button_Save and Continue'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_View Sample/button_Continue'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_AddEdit Object Details/button_Cancel'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Manage Objects/a_User_DPS'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_AddEdit Object Details/span_Object Items (1)'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Object Items/button_Continue'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Apply Transformation Rule/button_Continue'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Column Selection/button_Save and Continue'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_View Sample/button_Continue'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_Map to Target/button_Cancel'))

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/DPS-112/Page_AddEdit Object Details/button_Cancel'))

WebUI.closeBrowser()
