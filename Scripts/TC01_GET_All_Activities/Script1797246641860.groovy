import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import groovy.json.JsonSlurper

def response = WS.sendRequest(findTestObject('Object Repository/Activities/GET_All_Activities'))
WS.verifyResponseStatusCode(response, 200)

def body = new JsonSlurper().parseText(response.getResponseText())
assert body instanceof List && body.size() > 0