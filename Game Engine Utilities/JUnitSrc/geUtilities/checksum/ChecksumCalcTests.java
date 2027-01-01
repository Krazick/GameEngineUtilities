package geUtilities.checksum;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import checksum.ChecksumCalc;
import geUtilities.GUI;

class ChecksumCalcTests {
	ChecksumCalc checksumCalc;

	@BeforeEach
	void setUp () throws Exception {
		checksumCalc = new ChecksumCalc ("MD5");
	}

	@Test
	@DisplayName ("Test Timestamp Stripping")
	void timestampStripTests () {
		String tResult;
		String tTimestampSample = "<Player actionEndTime=\"2026-11-07T09:00:04.366336\" " +
			" actionStartTime=\"2026-11-07T09:00:14.019062\" addTimeBudget=\"true\" auctionState=\"No Action\" " +
			" bidShare=\"false\" boughtShare=\"\" cash=\"1200\" certificateLimit=\"28\" dividendCount=\"0\" " +
			" dividends=\"\" exchangePrezShare=\"\" name=\"David\" playerIndex=\"0\" primaryState=\"No Action\" " +
			" soldCompanies=\"\" startTimedEvents=\"true\" timeBudget=\"PT0S\" totalTimeUsed=\"PT0S\" triggeredAuction=\"false\">\n";
		String tTimestampResult = "<Player addTimeBudget=\"true\" auctionState=\"No Action\" " +
				" bidShare=\"false\" boughtShare=\"\" cash=\"1200\" certificateLimit=\"28\" dividendCount=\"0\" " +
				" dividends=\"\" exchangePrezShare=\"\" name=\"David\" playerIndex=\"0\" primaryState=\"No Action\" " +
				" soldCompanies=\"\" startTimedEvents=\"true\" timeBudget=\"PT0S\" totalTimeUsed=\"PT0S\" triggeredAuction=\"false\">\n";

		tResult = checksumCalc.stripTimeStampsFromXML (tTimestampSample);
		assertEquals (tResult, tTimestampResult);
		System.out.println ("ALL timestampStripTests Pass");
	}
	
	@Test
	@DisplayName ("Strip WhiteSpace tests")
	void stripWhitespaceTests () {
		String tResultMac;
		String tResultWindows;
		String tXMLWhiteSpaceTextMac = "    <Players>\n"
				+ "        <Player name=\"richard\" playerIndex=\"0\"/>\n"
				+ "        <ChecksumXMLElement label=\"richard\" nodeName=\"Player\"/>\n"
				+ "        <Player name=\"David\" playerIndex=\"1\"/>\n"
				+ "        <ChecksumXMLElement label=\"David\" nodeName=\"Player\"/>\n"
				+ "        <Player name=\"jeff\" playerIndex=\"2\"/>\n"
				+ "        <ChecksumXMLElement label=\"jeff\" nodeName=\"Player\"/>\n"
				+ "        <Player name=\"Mark\" playerIndex=\"3\"/>\n"
				+ "        <ChecksumXMLElement label=\"Mark\" nodeName=\"Player\"/>\n"
				+ "    </Players>\n";
		String tXMLWhiteSpaceTextWindows = "<Players>\r\n"
				+ "<Player name=\"richard\" playerIndex=\"0\"/>\r\n"
				+ "<ChecksumXMLElement label=\"richard\" nodeName=\"Player\"/>\r\n"
				+ "<Player name=\"David\" playerIndex=\"1\"/>\r\n"
				+ "<ChecksumXMLElement label=\"David\" nodeName=\"Player\"/>\r\n"
				+ "<Player name=\"jeff\" playerIndex=\"2\"/>\r\n"
				+ "<ChecksumXMLElement label=\"jeff\" nodeName=\"Player\"/>\r\n"
				+ "<Player name=\"Mark\" playerIndex=\"3\"/>\r\n"
				+ "<ChecksumXMLElement label=\"Mark\" nodeName=\"Player\"/>\r\n"
				+ "</Players>\r\n";
		
		tResultMac = checksumCalc.stripWhitespaceFromXML (tXMLWhiteSpaceTextMac);
		tResultWindows = checksumCalc.stripWhitespaceFromXML (tXMLWhiteSpaceTextWindows);
		assertEquals (tResultMac, tResultWindows);
		System.out.println ("ALL stripWhitespaceTests Pass");
	}
	
	@Test
	@DisplayName ("Empty Checksum Tests")
	void emptyChecksumTests () {
		String tMessage;
		String tChecksum;
		String tTrimmedMacMessage;
		String tTrimmedWinMessage;
		String tPrivateCompany1TestMacXML = "<Private id=\"802\" name=\"TEST-Champlain &amp; St. Lawrence\" "
				+ "    abbrev=\"TEST-C&amp;SL\" cost=\"40\" \n"
				+ "    revenue=\"10\" homeCell1=\"B20\" homeLocation1=\"7\" homeLocation2=\"12\" \n"
				+ "    note=\"A Corporation owning the C&amp;SL may lay a tile on C&amp;SL's hex even if this hex is not connected to the Corporation's Railhead. This free tile placement is in addition to the Corporation's tile placement — For this turn only the Corporation may play two tiles. The tile played on the C&amp;SL hex does not have to connect to any existing adjacent track.\"\n"
				+ "    special=\"Free Tile Placement\">\n" 
				+ "    <Benefits>\n"
				+ "        <Benefit actorType=\"Share Company\" class=\"ge18xx.company.benefit.TilePlacementBenefit\" extra=\"true\" mapCell=\"B20\" cost=\"0\" passive=\"false\"/>\n"
				+ "    </Benefits>\n" 
				+ "    <Certificate director=\"YES\" percentage=\"100\" allowedOwners=\"IPO,Player,Share\" /> </Private>\n";
		String tPrivateCompany1TestWinXML = "<Private id=\"802\" name=\"TEST-Champlain &amp; St. Lawrence\" "
				+ "    abbrev=\"TEST-C&amp;SL\" cost=\"40\" \r\n"
				+ "    revenue=\"10\" homeCell1=\"B20\" homeLocation1=\"7\" homeLocation2=\"12\" \r\n"
				+ "    note=\"A Corporation owning the C&amp;SL may lay a tile on C&amp;SL's hex even if this hex is not connected to the Corporation's Railhead. This free tile placement is in addition to the Corporation's tile placement — For this turn only the Corporation may play two tiles. The tile played on the C&amp;SL hex does not have to connect to any existing adjacent track.\"\r\n"
				+ "    special=\"Free Tile Placement\">\r\n" 
				+ "    <Benefits>\n"
				+ "        <Benefit actorType=\"Share Company\" class=\"ge18xx.company.benefit.TilePlacementBenefit\" extra=\"true\" mapCell=\"B20\" cost=\"0\" passive=\"false\"/>\n"
				+ "    </Benefits>\n" 
				+ "    <Certificate director=\"YES\" percentage=\"100\" allowedOwners=\"IPO,Player,Share\" /> </Private>\n";
		String tPrivateExpected = "<Private id=\"802\" name=\"TEST-Champlain &amp; St. Lawrence\" abbrev=\"TEST-C&amp;SL\" cost=\"40\" "
				+ "revenue=\"10\" homeCell1=\"B20\" homeLocation1=\"7\" homeLocation2=\"12\" "
				+ "note=\"A Corporation owning the C&amp;SL may lay a tile on C&amp;SL's hex even if this hex is not connected to the Corporation's Railhead. This free tile placement is in addition to the Corporation's tile placement — For this turn only the Corporation may play two tiles. The tile played on the C&amp;SL hex does not have to connect to any existing adjacent track.\" "
				+ "special=\"Free Tile Placement\">" 
				+ "<Benefits><Benefit actorType=\"Share Company\" class=\"ge18xx.company.benefit.TilePlacementBenefit\" extra=\"true\" mapCell=\"B20\" cost=\"0\" passive=\"false\"/></Benefits>" 
				+ "<Certificate director=\"YES\" percentage=\"100\" allowedOwners=\"IPO,Player,Share\" />" + "</Private>";

		tMessage = GUI.NULL_STRING;
		tChecksum = checksumCalc.MD5 (tMessage);
		assertEquals (GUI.NULL_STRING, tChecksum);

		tMessage = GUI.EMPTY_STRING;
		tChecksum = checksumCalc.MD5 (tMessage);
		assertEquals ("d41d8cd98f00b204e9800998ecf8427e", tChecksum);

		tMessage = "This is a test of the Checksum Routine";
		tChecksum = checksumCalc.MD5 (tMessage);
		assertEquals ("bcd6504ea437f52b01416a81df4e5968", tChecksum);

		// Test Trimming Mac Message
		
		tTrimmedMacMessage = checksumCalc.stripWhitespaceFromXML (tPrivateCompany1TestMacXML);
		System.out.println ("Expected Mac Length " + tPrivateExpected.length () + 
				"  Actual Length " + tTrimmedMacMessage.length ());
		assertEquals (tPrivateExpected, tTrimmedMacMessage);
		
		// Test Trimming Win Message
		
		tTrimmedWinMessage = checksumCalc.stripWhitespaceFromXML (tPrivateCompany1TestWinXML);
		System.out.println ("Expected Win Length " + tPrivateExpected.length () + 
				"  Actual Length " + tTrimmedMacMessage.length ());
		assertEquals (tPrivateExpected, tTrimmedWinMessage);
		System.out.println ("Empty ChecksumTests Pass");
	}
	
	@Test
	@DisplayName ("Mac Checksum Tests")
	void checksumMacTests () {
		checksumMacTests (true);
	}
	
	void checksumMacTests (boolean aUseAssertEquals) {
		String tExpectedResult;
		String tTestLabel;
		String tChecksum;
		String tActualChecksumUTF8;
		String tTrimmedMacMessage;
		String tReportResult1;
		String tReportResult2;
		String tPrivateCompany1TestMacXML = "<Private id=\"802\" name=\"TEST-Champlain &amp; St. Lawrence\" "
				+ "    abbrev=\"TEST-C&amp;SL\" cost=\"40\" \n"
				+ "    revenue=\"10\" homeCell1=\"B20\" homeLocation1=\"7\" homeLocation2=\"12\" \n"
				+ "    note=\"A Corporation owning the C&amp;SL may lay a tile on C&amp;SL's hex even if this hex is not connected to the Corporation's Railhead. This free tile placement is in addition to the Corporation's tile placement — For this turn only the Corporation may play two tiles. The tile played on the C&amp;SL hex does not have to connect to any existing adjacent track.\"\n"
				+ "    special=\"Free Tile Placement\">\n" 
				+ "    <Benefits>\n"
				+ "        <Benefit actorType=\"Share Company\" class=\"ge18xx.company.benefit.TilePlacementBenefit\" extra=\"true\" mapCell=\"B20\" cost=\"0\" passive=\"false\"/>\n"
				+ "    </Benefits>\n" 
				+ "    <Certificate director=\"YES\" percentage=\"100\" allowedOwners=\"IPO,Player,Share\" /> </Private>\n";

		// Test MD5 Checksum Calculations
		tExpectedResult = "681158b8f50df4bbd1317e15cbd73b25";
		tTestLabel = "Private Company MD5";
		if (aUseAssertEquals) {
			tTestLabel = "JUNIT " + tTestLabel;
		} else {
			tTestLabel = "Standalone " + tTestLabel;
		}
		tChecksum = checksumCalc.MD5 (tPrivateCompany1TestMacXML, ChecksumCalc.STRIP_WHITESPACE);
		tReportResult1 = reportResult (aUseAssertEquals, tTestLabel, 
				tExpectedResult, tChecksum);
		
		
		tExpectedResult = "681158b8f50df4bbd1317e15cbd73b25";
		tTestLabel = "Private Company MD5Hex";
		if (aUseAssertEquals) {
			tTestLabel = "JUNIT " + tTestLabel;
		} else {
			tTestLabel = "Standalone " + tTestLabel;
		}
		tActualChecksumUTF8 = checksumCalc.MD5Hex (tPrivateCompany1TestMacXML, ChecksumCalc.STRIP_WHITESPACE);

		tReportResult1 = reportResult (aUseAssertEquals, tTestLabel, 
					tExpectedResult, tActualChecksumUTF8);

//		tChecksum = checksumCalc.MD5 (tPrivateCompany1TestMacXML, ChecksumCalc.STRIP_WHITESPACE);
//		assertEquals ("681158b8f50df4bbd1317e15cbd73b25", tChecksum);
//
//		tActualChecksumUTF8 = checksumCalc.MD5Hex (tPrivateCompany1TestMacXML, ChecksumCalc.STRIP_WHITESPACE);
//		assertEquals ("681158b8f50df4bbd1317e15cbd73b25", tActualChecksumUTF8);

		String tGameInfoMacXML = "<GameInfo gameID=\"2024-08-20-1506\" name=\"1830\">\n" + "    <VariantEffects>\n"
				+ "        <VariantEffect action=\"Allow M&amp;H Exchange at Operating Round Start\" benefitName=\"QUERY EXCHANGE\" class=\"ge18xx.game.variants.EnableBenefitVEffect\" companyID=\"1004\" defaultEffect=\"true\" hide=\"false\" id=\"501\" name=\"Query M&amp;H Exchange\" state=\"true\"/>\n"
				+ "        <VariantEffect action=\"Require Share Company to Operate before Sale\" attributeName=\"operateBeforeSale\" class=\"ge18xx.game.variants.ModifyGameInfoVEffect\" defaultEffect=\"true\" hide=\"false\" id=\"801\" name=\"Operate Before Sale\" state=\"true\"/>\n"
				+ "        <VariantEffect action=\"Random Player Start Order\" attributeName=\"randomizeStartOrder\" class=\"ge18xx.game.variants.ModifyGameInfoVEffect\" defaultEffect=\"true\" hide=\"false\" id=\"901\" name=\"Randomize Start Order\" state=\"false\"/>\n"
				+ "        <VariantEffect action=\"Set Diesel Train Quantity to 6 (Standard)\" class=\"ge18xx.game.variants.SetTrainCountVEffect\" defaultEffect=\"true\" hide=\"false\" id=\"202\" name=\"Standard\" quantity=\"6\" state=\"false\" trainName=\"Diesel\"/>\n"
				+ "    </VariantEffects>\n" + "</GameInfo>\n";
		
		tTrimmedMacMessage = checksumCalc.stripWhitespaceFromXML (tGameInfoMacXML);
		assertEquals ("<GameInfo gameID=\"2024-08-20-1506\" name=\"1830\">" + "<VariantEffects>"
				+ "<VariantEffect action=\"Allow M&amp;H Exchange at Operating Round Start\" benefitName=\"QUERY EXCHANGE\" class=\"ge18xx.game.variants.EnableBenefitVEffect\" companyID=\"1004\" defaultEffect=\"true\" hide=\"false\" id=\"501\" name=\"Query M&amp;H Exchange\" state=\"true\"/>"
				+ "<VariantEffect action=\"Require Share Company to Operate before Sale\" attributeName=\"operateBeforeSale\" class=\"ge18xx.game.variants.ModifyGameInfoVEffect\" defaultEffect=\"true\" hide=\"false\" id=\"801\" name=\"Operate Before Sale\" state=\"true\"/>"
				+ "<VariantEffect action=\"Random Player Start Order\" attributeName=\"randomizeStartOrder\" class=\"ge18xx.game.variants.ModifyGameInfoVEffect\" defaultEffect=\"true\" hide=\"false\" id=\"901\" name=\"Randomize Start Order\" state=\"false\"/>"
				+ "<VariantEffect action=\"Set Diesel Train Quantity to 6 (Standard)\" class=\"ge18xx.game.variants.SetTrainCountVEffect\" defaultEffect=\"true\" hide=\"false\" id=\"202\" name=\"Standard\" quantity=\"6\" state=\"false\" trainName=\"Diesel\"/>"
				+ "</VariantEffects>" + "</GameInfo>", tTrimmedMacMessage);

		tChecksum = checksumCalc.MD5 (tGameInfoMacXML, ChecksumCalc.STRIP_WHITESPACE);
		tExpectedResult = "681158b8f50df4bbd1317e15cbd73b25";
		tTestLabel = "Mac Input MD5";
		if (aUseAssertEquals) {
			tTestLabel = "JUNIT " + tTestLabel;
		} else {
			tTestLabel = "Standalone " + tTestLabel;
		}
		tReportResult1 = reportResult (aUseAssertEquals, tTestLabel, 
					tExpectedResult, tActualChecksumUTF8);

//		assertEquals (tExpectedResult, tChecksum);

		tExpectedResult = "6760d315c9a38058b2792cf20a419ebf";
		tActualChecksumUTF8 = checksumCalc.MD5Hex (tGameInfoMacXML, ChecksumCalc.STRIP_WHITESPACE);
		
		tTestLabel = "Mac Input MD5Hex";
		if (aUseAssertEquals) {
			tTestLabel = "JUNIT " + tTestLabel;
		} else {
			tTestLabel = "Standalone " + tTestLabel;
		}
		tReportResult2 = reportResult (aUseAssertEquals, tTestLabel, 
					tExpectedResult, tActualChecksumUTF8);
		
		System.out.println ("--- Mac checksumTests " + tReportResult1 + "/" +
							tReportResult2);
	}

	public String reportResult (boolean aUseAssertEquals, String aTestLabel, 
					String aExpectedResult, String aActualResult) {
		String tReportResult;
		
		if (aUseAssertEquals) {
			tReportResult = "FAILS";
			assertEquals (aExpectedResult, aActualResult);
			
			tReportResult = "PASS";
			System.out.println (aTestLabel + " " + tReportResult);
		} else {
			if (aExpectedResult.equals (aActualResult)) {
				tReportResult = "PASSES";
				System.out.println (aTestLabel + " " + tReportResult);
			} else {
				tReportResult = "FAILS";
				System.out.println (aTestLabel + " "+ tReportResult);
			}
		}
		
		return tReportResult;
	}
	
	@Test
	@DisplayName ("Win Checksum Tests")
	void checksumWinTests () {
		checksumWinTests (true);
	}
	
	void checksumWinTests (boolean aUseAssertEquals) {
		String tActualChecksum;
		String tActualChecksumUTF8;
		String tExpectedResult;
		String tTestLabel;
		String tReportResult1;
		String tReportResult2;
		
		String tGameInfoWindowsXML = "<GameInfo gameID=\"2024-08-20-1506\" name=\"1830\">\r\n" + "<VariantEffects>\r\n"
				+ "<VariantEffect action=\"Allow M&amp;H Exchange at Operating Round Start\" benefitName=\"QUERY EXCHANGE\" class=\"ge18xx.game.variants.EnableBenefitVEffect\" companyID=\"1004\" defaultEffect=\"true\" hide=\"false\" id=\"501\" name=\"Query M&amp;H Exchange\" state=\"true\"/>\r\n"
				+ "<VariantEffect action=\"Require Share Company to Operate before Sale\" attributeName=\"operateBeforeSale\" class=\"ge18xx.game.variants.ModifyGameInfoVEffect\" defaultEffect=\"true\" hide=\"false\" id=\"801\" name=\"Operate Before Sale\" state=\"true\"/>\r\n"
				+ "<VariantEffect action=\"Random Player Start Order\" attributeName=\"randomizeStartOrder\" class=\"ge18xx.game.variants.ModifyGameInfoVEffect\" defaultEffect=\"true\" hide=\"false\" id=\"901\" name=\"Randomize Start Order\" state=\"false\"/>\r\n"
				+ "<VariantEffect action=\"Set Diesel Train Quantity to 6 (Standard)\" class=\"ge18xx.game.variants.SetTrainCountVEffect\" defaultEffect=\"true\" hide=\"false\" id=\"202\" name=\"Standard\" quantity=\"6\" state=\"false\" trainName=\"Diesel\"/>\r\n"
				+ "</VariantEffects>\r\n" + "</GameInfo>\r\n\r\n";
		
		tExpectedResult = "6760d315c9a38058b2792cf20a419ebf";
		tActualChecksum = checksumCalc.MD5 (tGameInfoWindowsXML, ChecksumCalc.STRIP_WHITESPACE);
//		assertEquals ("6760d315c9a38058b2792cf20a419ebf", tActualChecksum);
//		assertEquals (tExpectedResult, tActualChecksum);
		tTestLabel = "Windows Input MD5";
		if (aUseAssertEquals) {
			tTestLabel = "JUNIT " + tTestLabel;
		} else {
			tTestLabel = "Standalone " + tTestLabel;
		}
		tReportResult1 = reportResult (aUseAssertEquals, tTestLabel, 
					tExpectedResult, tActualChecksum);

		tActualChecksumUTF8 = checksumCalc.MD5Hex (tGameInfoWindowsXML, ChecksumCalc.STRIP_WHITESPACE);
		tExpectedResult = "6760d315c9a38058b2792cf20a419ebf";
//		assertEquals ("6760d315c9a38058b2792cf20a419ebf", tChecksumUTF8);
//		assertEquals (tExpectedResult, tActualChecksumUTF8);

		tTestLabel = "Windows Input MD5Hex";
		if (aUseAssertEquals) {
			tTestLabel = "JUNIT " + tTestLabel;
		} else {
			tTestLabel = "Standalone " + tTestLabel;
		}
		tReportResult2 = reportResult (aUseAssertEquals, tTestLabel, 
					tExpectedResult, tActualChecksumUTF8);

		System.out.println ("--- Windows checksumTests " + tReportResult1 + 
				"/" + tReportResult2);
	}
	
	public static void main (String aArgs []) throws Exception {
		ChecksumCalcTests checksumCalcTests;
		ChecksumCalc checksumCalc;
		String tChecksum;
		LocalDateTime tLocalDateTime;
		DateTimeFormatter tFormatter;
		String tFormattedDateTime;
		 
		tLocalDateTime = LocalDateTime.now ();
		
		tFormatter = DateTimeFormatter.ofPattern ("yyyy-MM-dd HH:mm:ss");

        // Format and print
		tFormattedDateTime = tLocalDateTime.format(tFormatter);

		System.out.println ("Checksum Calc Tests - Version 0.4");
		System.out.println ("Executed on " + tFormattedDateTime);
		checksumCalc = new ChecksumCalc ("MD5");
		tChecksum = checksumCalc.MD5 ("Calculate Checksum");
		System.out.println ("Calculate Checksum [" + tChecksum + "]");
		checksumCalcTests = new ChecksumCalcTests ();
		checksumCalcTests.setUp ();
		checksumCalcTests.timestampStripTests ();
		checksumCalcTests.stripWhitespaceTests ();
		checksumCalcTests.emptyChecksumTests ();
		checksumCalcTests.checksumMacTests (false);		
		checksumCalcTests.checksumWinTests (false);
	}
}
