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
	'ATC2ADMIN')

WebUI.setEncryptedText(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Login/input_New_P101_PASSWORD (10)'),
	'h6b/pvPBUoxjNaopuz6tZw==')

WebUI.enhancedClick(findTestObject('Object Repository/Anand_SFPSAutomation/Page_Login/button_Login (9)'))

//ARC-55 Workflow
WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Home/span_SafeInsight_a-TreeView-toggle'))

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Home/span_Company Settings_a-TreeView-toggle'))

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Home/a_Manage Workflow'))

WebUI.selectOptionByValue(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/select_- Please select one -ARCPaaSEnterpri_4ddf80'), 
    'ARC', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/select_- Please select one -Assessment Plan_99e288'), 
    'ASSESS', true)

WebUI.setText(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/input_Manage Workflow - Level 1_wfReport_se_6de8f3'), 
    'AP_OCT31_v5')

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/button_Go'))

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/i_NA_fa fa-wrench'))

WebUI.selectOptionByValue(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/select_- Please select any -CancelEscalationReassignReminder'), 
    'CANCEL', true)

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/button_Cancel'))

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/i_NA_fa fa-wrench'))

WebUI.selectOptionByValue(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/select_- Please select any -CancelEscalationReassignReminder (1)'), 
    'ESCALATION', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/select_- Please select any -Anand babu3'), 
    '130859', true)

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/button_Submit'))

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/button_Escalation sent successfully_t-Butto_d00ca4'))

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/i_NA_fa fa-wrench'))

WebUI.selectOptionByValue(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/select_- Please select any -CancelEscalationReassignReminder (2)'), 
    'REASSIGN', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/select_- Please select any -Owner - Anand babu3'), 
    'OWNER:130859', true)

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/button_Cancel (1)'))

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/i_NA_fa fa-wrench'))

WebUI.selectOptionByValue(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/select_- Please select any -CancelEscalationReassignReminder (3)'), 
    'REMINDER', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/select_- Please select any -Anand babu3 (1)'), 
    '130859', true)

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/button_Submit (1)'))

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/button_Remove Filter'), FailureHandling.OPTIONAL)

WebUI.selectOptionByValue(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/select_- Please select one -Assessment Plan_99e288'), 
    'CERT', true)

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/button_Manage Workflow - Level 1_wfReport_c_d1857f'))

WebUI.setText(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/input_Manage Workflow - Level 1_wfReport_se_6de8f3'), 
    'CERT_OCT30_v5')

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/button_Go'))

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/i_NA_fa fa-wrench'))

WebUI.selectOptionByValue(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/select_- Please select any -CancelEscalationReassignReminder (4)'), 
    'CANCEL', true)

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/button_Cancel (2)'))

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/i_NA_fa fa-wrench'))

WebUI.selectOptionByValue(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/select_- Please select any -CancelEscalationReassignReminder (5)'), 
    'ESCALATION', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/select_- Please select any -Anand babu2'), 
    '130858', true)

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/button_Submit (2)'))

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/i_NA_fa fa-wrench'))

WebUI.selectOptionByValue(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/select_- Please select any -CancelEscalationReassignReminder (6)'), 
    'REASSIGN', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/select_- Please select any -Approver - Anan_7ff8f7'), 
    'APPROVER:130859', true)

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/button_Cancel (3)'))

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/i_NA_fa fa-wrench'))

WebUI.selectOptionByValue(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/select_- Please select any -CancelEscalationReassignReminder (7)'), 
    'REMINDER', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/select_- Please select any -Anand babu2 (1)'), 
    '130858', true)

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/button_Submit (3)'))

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/button_Cancel (4)'), FailureHandling.OPTIONAL)

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/button_Remove Filter'), FailureHandling.OPTIONAL)

WebUI.selectOptionByValue(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/select_- Please select one -Assessment Plan_99e288'), 
    'CERTEXEC', true)

WebUI.setText(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/input_Manage Workflow - Level 1_wfReport_se_6de8f3'), 
    'CERT_OCT31_v1')

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/button_Go'))

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/i_NA_fa fa-wrench'))

WebUI.selectOptionByValue(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/select_- Please select any -CancelEscalationReassignReminder (8)'), 
    'CANCEL', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/select_- Please select any -CancelEscalationReassignReminder (8)'), 
    'CANCEL', true)

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/button_Cancel (5)'), FailureHandling.OPTIONAL)

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/button_Cancel (5)'), FailureHandling.OPTIONAL)

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/i_NA_fa fa-wrench'))

WebUI.selectOptionByValue(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/select_- Please select any -CancelEscalationReassignReminder (9)'), 
    'ESCALATION', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/select_- Please select any -CancelEscalationReassignReminder (9)'), 
    'ESCALATION', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/select_- Please select any -Anand babu3 (2)'), 
    '130859', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/select_- Please select any -Anand babu3 (2)'), 
    '130859', true)

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/button_Submit (4)'), FailureHandling.OPTIONAL)

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/button_Submit (4)'), FailureHandling.OPTIONAL)

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/i_NA_fa fa-wrench'))

WebUI.selectOptionByValue(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/select_- Please select any -CancelEscalationReassignReminder (10)'), 
    'REASSIGN', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/select_- Please select any -CancelEscalationReassignReminder (10)'), 
    'REASSIGN', true)
//Adding FailureHandling.OPTIONAL because, there are 2 lines with the same recording
WebUI.selectOptionByValue(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/select_- Please select any -Respondent - An_b9bd5b'), 
    'INITIATOR:130859', true, FailureHandling.OPTIONAL)

WebUI.selectOptionByValue(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/select_- Please select any -Respondent - An_b9bd5b'), 
    'INITIATOR:130859', true, FailureHandling.OPTIONAL)

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/button_Cancel (6)'), FailureHandling.OPTIONAL)

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/button_Cancel (6)'), FailureHandling.OPTIONAL)

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/i_NA_fa fa-wrench'))

WebUI.selectOptionByValue(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/select_- Please select any -CancelEscalationReassignReminder (11)'), 
    'REMINDER', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/select_- Please select any -CancelEscalationReassignReminder (11)'), 
    'REMINDER', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/select_- Please select any -Anand babu3 (3)'), 
    '130859', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/select_- Please select any -Anand babu3 (3)'), 
    '130859', true)

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/button_Submit (5)'), FailureHandling.OPTIONAL)

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/button_Submit (5)'), FailureHandling.OPTIONAL)

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/button_Cancel (7)'), FailureHandling.OPTIONAL)

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/button_Cancel (7)'), FailureHandling.OPTIONAL)

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/button_Remove Filter'), FailureHandling.OPTIONAL)

WebUI.selectOptionByValue(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/select_- Please select one -Assessment Plan_99e288'), 
    'CERTPLAN', true)

WebUI.setText(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/input_Manage Workflow - Level 1_wfReport_se_6de8f3'), 
    'CERTPLAN_OCT31_v1')

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/button_Go'))

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/i_NA_fa fa-wrench'))

WebUI.selectOptionByValue(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/select_- Please select any -CancelEscalationReassignReminder (12)'), 
    'CANCEL', true)

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/button_Cancel (8)'))

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/i_NA_fa fa-wrench'))

WebUI.selectOptionByValue(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/select_- Please select any -CancelEscalationReassignReminder (13)'), 
    'ESCALATION', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/select_- Please select any -Anand babu3 (4)'), 
    '130859', true)

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/button_Submit (6)'))

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/i_NA_fa fa-wrench'))

WebUI.selectOptionByValue(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/select_- Please select any -CancelEscalationReassignReminder (14)'), 
    'REASSIGN', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/select_- Please select any -Approver - Anan_a4ff74'), 
    'APPROVER:130859', true)

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/button_Cancel (9)'))

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/i_NA_fa fa-wrench'))

WebUI.selectOptionByValue(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/select_- Please select any -CancelEscalationReassignReminder (15)'), 
    'REMINDER', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/select_- Please select any -Anand babu3 (5)'), 
    '130859', true)

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/button_Submit (7)'), FailureHandling.OPTIONAL)

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/button_Remove Filter'), FailureHandling.OPTIONAL)

WebUI.selectOptionByValue(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/select_- Please select one -Assessment Plan_99e288'), 
    'ISSUE', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/select_- Please select one -Assessment Plan_99e288'), 
    'TESTEXEC', true)

WebUI.setText(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/input_Manage Workflow - Level 1_wfReport_se_6de8f3'), 
    'testtask_v1')

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/button_Go'))

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/i_NA_fa fa-wrench'))

WebUI.selectOptionByValue(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/select_- Please select any -CancelEscalationReassignReminder (16)'), 
    'CANCEL', true)

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/button_Cancel (10)'))

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/i_NA_fa fa-wrench'))

WebUI.selectOptionByValue(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/select_- Please select any -CancelEscalationReassignReminder (17)'), 
    'ESCALATION', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/select_- Please select any -Anand babu3 (6)'), 
    '130859', true)

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/button_Submit (8)'))

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/i_NA_fa fa-wrench'))

WebUI.selectOptionByValue(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/select_- Please select any -CancelEscalationReassignReminder (18)'), 
    'REASSIGN', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/select_- Please select any -Tester - Anand babu3'), 
    'INITIATOR:130859', true)

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/button_Cancel (11)'), FailureHandling.OPTIONAL)

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/i_NA_fa fa-wrench'))

WebUI.selectOptionByValue(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/select_- Please select any -CancelEscalationReassignReminder (19)'), 
    'REMINDER', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/select_- Please select any -Anand babu3 (7)'), 
    '130859', true)

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/button_Submit (9)'))

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/button_Remove Filter'), FailureHandling.OPTIONAL)

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/button_Escalation sent successfully_t-Butto_d00ca4'))

WebUI.selectOptionByValue(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/select_- Please select one -Assessment Plan_99e288'), 
    '- Please select one -', true, FailureHandling.OPTIONAL)

WebUI.selectOptionByValue(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/select_- Please select one -ARCPaaSEnterpri_4ddf80'), 
    '- Please select one -', true, FailureHandling.OPTIONAL)

WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/button_Escalation sent successfully_t-Butto_d00ca4'), FailureHandling.OPTIONAL)

WebUI.acceptAlert(FailureHandling.OPTIONAL)
WebUI.enhancedClick(findTestObject('Object Repository/ARCPaaS/Page_Manage Workflow/a_Inbox'))

WebUI.closeBrowser()

