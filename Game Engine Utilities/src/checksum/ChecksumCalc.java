package checksum;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.nio.charset.StandardCharsets;
//
//import geUtilities.xml.XMLDocument;

public class ChecksumCalc {
	public static final boolean STRIP_WHITESPACE = true;
	public static final boolean DONT_STRIP_WHITESPACE = false;

	private String algorithm;

	public ChecksumCalc () {
		this ("MD5");
	}

	public ChecksumCalc (String aAlgorithm) {
		setAlgorithm (aAlgorithm);
	}

	private void setAlgorithm (String aAlgorithm) {
		algorithm = aAlgorithm;
	}

	public String stripWhitespaceFromXML (String aMessage) {
		String tTrimmedMessage;
		String tRegex = "[\\p{C}]";

		tTrimmedMessage = aMessage.replaceAll ("\\r\\n","\n").
						replaceAll ("[\\t\\f]*", "").
						replaceAll ("    ", "").
						replaceAll (tRegex, " ").
						replaceAll ("> <", "><").
						replaceAll ("  ", " ").
						replaceAll (" $","");

		return tTrimmedMessage;
	}

	public String stripTimeStampsFromXML (String aMessage) {
		// actionEndTime="2026-11-07T09:00:04.366336" actionStartTime="2026-11-07T09:00:04.366336"
		String tTrimmedMessage;

		tTrimmedMessage = aMessage.replaceAll (" actionEndTime=\"[0-9\\-:.T]*\" ", "");
		tTrimmedMessage = tTrimmedMessage.replaceAll (" actionStartTime=\"[0-9\\-:.T]*\"", "");

		return tTrimmedMessage;
	}
		
//	public String MD5 (XMLDocument aXMLDocument) {
//		return MD5 (aXMLDocument.toXMLString (), STRIP_WHITESPACE);
//	}
//
	public String MD5 (String aMessage) {
		return MD5 (aMessage, DONT_STRIP_WHITESPACE);
	}

	public String MD5 (String aMessage, boolean aStripWhitespace) {
		MessageDigest tMD;
		StringBuffer tStringBuffer;
		String tTrimmedMessage;
		byte [] tBytes;

		try {
			if (aStripWhitespace) {
				tTrimmedMessage = stripTimeStampsFromXML (aMessage);
				tTrimmedMessage = stripWhitespaceFromXML (tTrimmedMessage);
			} else {
				tTrimmedMessage = aMessage;
			}
			tMD = java.security.MessageDigest.getInstance (algorithm);
			tBytes = tMD.digest (tTrimmedMessage.getBytes ());
			tStringBuffer = new StringBuffer ();

	        for (byte tByte : tBytes) {
	          tStringBuffer.append (Integer.toHexString ((tByte & 0xFF) | 0x100).substring (1, 3));
	        }

	        return tStringBuffer.toString ();
	    } catch (NullPointerException eNull) {

	    } catch (NoSuchAlgorithmException eNSA) {

	    }

	    return null;
	}
	
    public String MD5Hex (String aMessage, boolean aStripWhitespace) {
        MessageDigest tMessageDigest;
        byte[] tDigest;
        String tMD5Hex;
        String tTrimmedMessage;
        StringBuilder tHex;
        
        try {
			if (aStripWhitespace) {
				tTrimmedMessage = stripTimeStampsFromXML (aMessage);
				tTrimmedMessage = stripWhitespaceFromXML (tTrimmedMessage);
			} else {
				tTrimmedMessage = aMessage;
			}
	
	        tMessageDigest = MessageDigest.getInstance ("MD5");
	        tDigest = tMessageDigest.digest (tTrimmedMessage.getBytes (StandardCharsets.UTF_8));
	        tHex = new StringBuilder (tDigest.length * 2);
	        for (byte tByte : tDigest) {
	        	tHex.append (String.format ("%02x",  tByte));
	        }
	        tMD5Hex = tHex.toString ();
	        
	        return tMD5Hex;
	    } catch (NullPointerException eNull) {
	
	    } catch (NoSuchAlgorithmException eNSA) {
	
	    }

        return null;
    }
    
//	public String MD5Hex (XMLDocument aXMLDocument) {
//		String tMessage;
//		String tMD5Hex;
//		
//		tMessage = aXMLDocument.toXMLString ();
//		tMD5Hex = MD5Hex (tMessage, STRIP_WHITESPACE);
//		
//		return tMD5Hex;
//	}
//
	public String MD5Hex (String aMessage) {
		return MD5Hex (aMessage, DONT_STRIP_WHITESPACE);
	}

}
