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

WebUI.callTestCase(findTestCase('Positive Case/Login'), [:], FailureHandling.STOP_ON_FAILURE)

itemName = WebUI.getText(findTestObject('Object Repository/data-test', [('data-test') : 'inventory-item-name']))

itemPrice = WebUI.getText(findTestObject('Object Repository/data-test', [('data-test') : 'inventory-item-price']))

WebUI.comment("Item Name : " + itemName)

WebUI.comment("Item Price : " + itemPrice)

WebUI.click(findTestObject('Object Repository/ID', [('id') : 'add-to-cart-sauce-labs-backpack']))

WebUI.verifyElementVisible(findTestObject('Object Repository/ID', [('id') : 'remove-sauce-labs-backpack']))

WebUI.verifyElementText(findTestObject('Object Repository/data-test', [('data-test') : 'shopping-cart-badge']), '1')

WebUI.click(findTestObject('Object Repository/data-test', [('data-test') : 'shopping-cart-badge']))

WebUI.verifyTextPresent('Your Cart', false)

itemNameCart = WebUI.getText(findTestObject('Object Repository/data-test', [('data-test') : 'inventory-item-name']))

itemPriceCart = WebUI.getText(findTestObject('Object Repository/data-test', [('data-test') : 'inventory-item-price']))

assert itemName == itemNameCart

assert itemPrice == itemPriceCart

WebUI.click(findTestObject('Object Repository/ID', [('id') : 'checkout']))

WebUI.verifyTextPresent('Checkout: Your Information', false)

firstName = "Fetty"

lastName = "Maula"

zipCode = "15425"

WebUI.setText(findTestObject('Object Repository/ID', [('id') : 'first-name']), firstName)

WebUI.setText(findTestObject('Object Repository/ID', [('id') : 'last-name']), lastName)

WebUI.setText(findTestObject('Object Repository/ID', [('id') : 'postal-code']), zipCode)

WebUI.click(findTestObject('Object Repository/ID', [('id') : 'continue']))

WebUI.verifyTextPresent('Checkout: Overview', false)

itemNameOverview = WebUI.getText(findTestObject('Object Repository/data-test', [('data-test') : 'inventory-item-name']))

itemPriceOverview = WebUI.getText(findTestObject('Object Repository/data-test', [('data-test') : 'inventory-item-price']))

assert itemName == itemNameOverview

assert itemPrice == itemPriceOverview

subtotalLabel = WebUI.getText(findTestObject('Object Repository/data-test', [('data-test') : 'subtotal-label']))

subtotalStr = subtotalLabel.substring(subtotalLabel.indexOf('$') + 1)

double subTotal =  Double.parseDouble(subtotalStr)

WebUI.comment("Subtotal : " + subTotal)

taxLabel = WebUI.getText(findTestObject('Object Repository/data-test', [('data-test') : 'tax-label']))

taxStr= taxLabel.substring(taxLabel.indexOf('$') + 1)

double tax =  Double.parseDouble(taxStr)

WebUI.comment("Tax : " + tax)

totalLabel = WebUI.getText(findTestObject('Object Repository/data-test', [('data-test') : 'total-label']))

totalStr = totalLabel.substring(totalLabel.indexOf('$') + 1)

double total =  Double.parseDouble(totalStr)

WebUI.comment("Total : " + total)

assert total == subTotal + tax

WebUI.click(findTestObject('Object Repository/ID', [('id') : 'finish']))

WebUI.verifyTextPresent('Thank you for your order!', false)













