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

WebUI.openBrowser('')

WebUI.navigateToUrl('https://test-login.bvbank.net.vn/auth/realms/master/protocol/openid-connect/auth?response_type=code&client_id=test-document&scope=openid%20profile%20roles%20realm_roles%20client_roles&state=WEsfk0OWq3HSNGzvCn7sCNwAYNY89v2cH974AkNSC4E%3D&redirect_uri=http://172.27.5.5:30272/login/oauth2/code/keycloak&nonce=PN8VupEcyVL0tgZ1o1N6YK5qBXIhdZ0mShVT7ekKT2U')

WebUI.setText(findTestObject('Object Repository/Page_Log in to App Portal/input_Username or email_username'), 'usertest5')

WebUI.setEncryptedText(findTestObject('Object Repository/Page_Log in to App Portal/input_Password_password'), 'RmqTaKFj1ybSDuxzgO+v1g==')

WebUI.click(findTestObject('Object Repository/Page_Log in to App Portal/input_Password_login'))

