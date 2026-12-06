# SOAP testing

After Tomcat starts, import `http://localhost:8080/findly/soap/matching?wsdl` into SoapUI. A `generateMatchReport` request is:

```xml
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"><soapenv:Body><generateMatchReport><lost><name>Black Wallet</name><description>Nike wallet</description><category>ACCESSORIES</category><brand>Nike</brand><color>Black</color><location>University Library</location><date>2026-12-01</date></lost><found><name>Nike Wallet</name><description>Wallet</description><category>ACCESSORIES</category><brand>Nike</brand><color>Black</color><location>University Library</location><date>2026-12-02</date></found></generateMatchReport></soapenv:Body></soapenv:Envelope>
```

The response includes `score`, reasons, differences and compatibility. Missing object payloads produce a `MatchingFault` SOAP Fault. JAXB annotations on `ItemDescription` and `MatchReport` define XML serialization.
