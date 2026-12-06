package com.findly.soap; import jakarta.xml.ws.WebFault; @WebFault(name="MatchingFault") public class MatchingFault extends Exception {public MatchingFault(String m){super(m);} }
