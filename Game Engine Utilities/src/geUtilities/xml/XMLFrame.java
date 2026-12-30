package geUtilities.xml;

import java.awt.Dimension;
import java.awt.Frame;
import java.awt.Image;
import java.awt.Point;
import java.awt.event.ActionListener;
import java.io.IOException;

import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JSlider;
import javax.swing.event.ChangeListener;

import geUtilities.FrameInfo;
import geUtilities.GUI;
import geUtilities.GameFrameConfig;
import swingTweaks.KButton;

public class XMLFrame extends JFrame {
	public static final XMLFrame NO_XML_FRAME = null;
	public static final String NO_XML_FRAME_NAME = GUI.NULL_STRING;

	public static enum Visibility {
		ON, OFF, CONFIG_VALUE
	}

	private static final long serialVersionUID = 1L;
	public GameEngineManager gameEngineManager;
	boolean defaultVisible;
	int defaultWidth;
	int defaultHeight;
	int defaultXLocation;
	int defaultYLocation;
	int defaultHexScale;
	int defaultState;
	String gameName;
	public JScrollPane scrollPane;

	public XMLFrame (String aFrameName, GameEngineManager aGameManager) {
		super ();
		setGameManager (aFrameName, aGameManager);
	}

	public XMLFrame () {
		super ();
	}

	public void setGameManager (String aFrameName, GameEngineManager aGameManager) {
		setGameManager (aGameManager);
		if (gameEngineManager == GameManagerI.NO_GAME_MANAGER) {
			gameName = GameManagerI.NO_GAME_NAME;
		} else {
			gameName = gameEngineManager.getActiveGameName ();
		}
		setTitle (aFrameName);
	}

	public void setGameManager (GameEngineManager aGameManager) {
		gameEngineManager = aGameManager;
	}

	public void setGameManager (NetworkGameSupport aGameManager) {
		gameEngineManager = (GameEngineManager) aGameManager;
	}

	public GameEngineManager getGameManager () {
		return gameEngineManager;
	}

	public String getPlayerName () {
		return gameEngineManager.getClientUserName ();
	}

	protected void updateFrameTitle (String aBaseTitle) {
		String tFrameTitle;

		if (gameEngineManager != GameManagerI.NO_GAME_MANAGER) {
			tFrameTitle = gameEngineManager.createFrameTitle (aBaseTitle);
			setTitle (tFrameTitle);
		}
	}

	protected void setIconImage (GameEngineManager aGameManager) {
		Image tImage;

		tImage = aGameManager.getIconImage ();
		setIconImage (tImage);
	}

	public String getGameName () {
		return gameName;
	}

	/**
	 * 	The buildScrollPane method takes an JComponent and calls the two arg buildScrollPane method
	 *
	 * @param aImage a JComponent that will be added to the ScrollPane
	 *
	 */
	public void buildScrollPane (JComponent aImage) {
		buildScrollPane (aImage, GUI.NULL_STRING);
	}

	/**
	 * The buildScrollPane method to add the JComponent to the ScrollPanel
	 * It will then add the ScrollPanel with the BorderLayout
	 *
	 * @param aImage a JComponent that will be added to the ScrollPane
	 * @param aBorderLayout If not NULL, will specify what Border Layout should be
	 *
	 */
	public void buildScrollPane (JComponent aImage, String aBorderLayout) {
		scrollPane = new JScrollPane ();
		scrollPane.setViewportView (aImage);
		if (aBorderLayout != GUI.NULL_STRING) {
			add (scrollPane, aBorderLayout);
		} else {
			add (scrollPane);
		}
	}

	public JScrollPane buildAScrollPane (JComponent aImage) {
		JScrollPane tScrollPane;
		
		tScrollPane = new JScrollPane ();
		tScrollPane.setViewportView (aImage);
		
		return tScrollPane;
	}

	public JSlider buildScaleSlider (int aSliderOrientation, ChangeListener aSliderListener) {
		JSlider tScaleSlider;

		tScaleSlider = new JSlider (aSliderOrientation, 4, 16, 8);
		tScaleSlider.addChangeListener (aSliderListener);

		// Turn on labels at major tick marks.
		tScaleSlider.setMajorTickSpacing (4);
		tScaleSlider.setMinorTickSpacing (1);
		tScaleSlider.setPaintTicks (true);
		tScaleSlider.setPaintLabels (true);

		return tScaleSlider;
	}

	public String extractFrameName () {
		int tIndexLastSpace;
		String tFrameName;
		String tPattern;

		tPattern = "^(.*) \\([A-Za-z][A-Za-z0-9_]*\\)$";
		tFrameName = getTitle ();
		if (tFrameName.matches (tPattern)) {
			tIndexLastSpace = tFrameName.lastIndexOf (" ");
			tFrameName = tFrameName.substring (0, tIndexLastSpace);
		}

		return tFrameName;
	}

	public boolean loadXML (XMLDocument aXMLDocument, LoadableXMLI aLoadableObject) throws IOException {
		boolean tXMLFileWasLoaded;

		try {
			aLoadableObject.loadXML (aXMLDocument);
			tXMLFileWasLoaded = true;
		} catch (Exception tException) {
			System.err.println ("Exception Message [" + tException.getMessage () + "].");
			tException.printStackTrace (System.err);
			tXMLFileWasLoaded = false;
		}

		return tXMLFileWasLoaded;
	}

	public boolean loadXML (String aXMLFileName, LoadableXMLI aLoadableObject) throws IOException {
		boolean tXMLFileWasLoaded;
		XMLDocument tXMLDocument;

		if (!(GUI.EMPTY_STRING.equals (aXMLFileName))) {
			try {
				tXMLDocument = new XMLDocument (aXMLFileName);
				aLoadableObject.loadXML (tXMLDocument);
				tXMLFileWasLoaded = true;
			} catch (Exception tException) {
				System.err.println ("Oops, mucked up the XML " + aLoadableObject.getTypeName () + " File Access ["
						+ aXMLFileName + "].");
				System.err.println ("Exception Message [" + tException.getMessage () + "].");
				tException.printStackTrace (System.err);
				tXMLFileWasLoaded = false;
			}
		} else {
			System.err.println ("No File Name for " + aLoadableObject.getTypeName ());
			tXMLFileWasLoaded = false;
		}

		return tXMLFileWasLoaded;
	}

	public void setFrameToConfigDetails (GameEngineManager aGameManager) {
		setFrameToConfigDetails (aGameManager, getVisibileOFF ());
	}

	public void setFrameToConfigDetails (GameEngineManager aGameManager, String aVisibility) {
		GameFrameConfig tGameFrameConfig;

		tGameFrameConfig = aGameManager.getGameFrameConfig ();
		if (tGameFrameConfig != GameFrameConfig.NO_GAME_FRAME) {
			setFrameToConfigDetails (tGameFrameConfig, aVisibility);
		}
	}

	public void setFrameToConfigDetails (GameFrameConfig aGameFrameConfig) {
		setFrameToConfigDetails (aGameFrameConfig, getVisibileConfig ());
	}

	public void setFrameToConfigDetails (GameFrameConfig aGameFrameConfig, String aVisibility) {
		String tGameName;

		tGameName = getGameName ();
		if (aGameFrameConfig == GameFrameConfig.NO_GAME_FRAME) {
			System.err.println ("No Configuration Data for " + tGameName);
		} else {
			setFrameToConfigDefaults (aGameFrameConfig, aVisibility);
		}
	}

	public void setFrameToConfigDefaults (GameFrameConfig aGameFrameConfig, String aVisibility) {
		String tFrameName;
		FrameInfo tFrameInfo;

		tFrameName = getTitle ();
		tFrameInfo = aGameFrameConfig.getFrameInfoFor (tFrameName);
		if (tFrameInfo != FrameInfo.NO_FRAME_INFO) {
			setDefaults (tFrameInfo);
			setDefaultFrameInfo ();
		}

		// If there is a Default Hex Scale for this Frame, set it.
		if (defaultHexScale > 0) {
			setHexScale (defaultHexScale);
		}

		// If the Visibility Flag passed in is
		// ON- always set it Visible,
		// OFF - always set it to Invisible
		// Otherwise, the Default Frame setting will be used from the Game, or the
		// User's Config File
		if (aVisibility.equals (Visibility.ON.toString ())) {
			setVisible (true);
		} else if (aVisibility.equals (Visibility.OFF.toString ())) {
			setVisible (false);
		}
		setFrameNormal ();
	}

	public void setDefaults (XMLNode aXMLMapRoot) {
		FrameInfo tFrameInfo;

		tFrameInfo = new FrameInfo (aXMLMapRoot);
		setDefaults (tFrameInfo);
	}

	public void setDefaults (FrameInfo aFrameInfo) {
		setDefaults (aFrameInfo.getWidth (), aFrameInfo.getHeight (), aFrameInfo.getXLocation (),
				aFrameInfo.getYLocation (), aFrameInfo.getVisible (), aFrameInfo.getHexScale (),
				aFrameInfo.getState ());
	}

	public void setDefaults (int aWidth, int aHeight, int aXLocation, int aYLocation, boolean aVisible, int aHexScale,
			int aState) {
		defaultWidth = aWidth;
		defaultHeight = aHeight;
		defaultXLocation = aXLocation;
		defaultYLocation = aYLocation;
		defaultVisible = aVisible;
		defaultHexScale = aHexScale;
		defaultState = aState;
	}

	public int getDefaultWidth () {
		return defaultWidth;
	}

	public int getDefaultHeight () {
		return defaultHeight;
	}

	public int getDefaultXLocation () {
		return defaultXLocation;
	}

	public int getDefaultYLocation () {
		return defaultYLocation;
	}

	public boolean getDefaultVisible () {
		return defaultVisible;
	}

	public int getDefaultHexScale () {
		return defaultHexScale;
	}

	public int getDefaultState () {
		return defaultState;
	}

	public void setDefaultFrameInfo () {
		setLocation (defaultXLocation, defaultYLocation);
		setSize (defaultWidth, defaultHeight);
		setVisible (defaultVisible);
		setState (defaultState);
		if (defaultHexScale > 0) {
			setHexScale (defaultHexScale);
		}
	}

	public XMLElement getXMLFrameElement (XMLDocument aXMLDocument) {
		FrameInfo tFrameInfo;
		GameFrameConfig tGameFrameConfig;
		XMLElement tXMLFrameElement;

		tGameFrameConfig = new GameFrameConfig ("template");
		tXMLFrameElement = tGameFrameConfig.createXMLFrameElement (aXMLDocument);
		tFrameInfo = new FrameInfo (this);
		tFrameInfo.appendXMLFrameAttributes (tXMLFrameElement);

		return tXMLFrameElement;
	}

	public static String getVisibileConfig () {
		return Visibility.CONFIG_VALUE.toString ();
	}

	public static String getVisibileOFF () {
		return Visibility.OFF.toString ();
	}

	public static String getVisibileON () {
		return Visibility.ON.toString ();
	}

	public int getHexScale () {
		return 0;
	}

	public void setHexScale (int aScale) {
		// DO NOTHING by default - If a Specific Frame Type needs to set the Scale, it
		// will have it's Overriding Function.
		// For any Frame that draw a Hex (MapFrame, TileTrayFrame)
		System.out.println ("Ready to setHexScale -- BUT THIS SHOULD NOT BE CALLED");
	}

	public void toTheFront () {
		int tState;

		tState = super.getExtendedState () & ~Frame.ICONIFIED & Frame.NORMAL;
		super.setExtendedState (tState);
		super.setEnabled (true);
		super.setAlwaysOnTop (true);
		super.setVisible (true);
		super.toFront ();
		super.requestFocus ();
		super.setAlwaysOnTop (false);
	}

	public boolean isMinimized () {
		boolean tIsMinimized;

		if (getExtendedState () == Frame.ICONIFIED) {
			tIsMinimized = true;
		} else {
			tIsMinimized = false;
		}

		return tIsMinimized;
	}

	public void setFrameNormal () {
		setState (Frame.NORMAL);
	}

	public Point getOffsetFrame () {
		Point tFramePoint;
		Point tNewPoint;
		double tX;
		double tY;
		int tNewX;
		int tNewY;

		tFramePoint = getLocation ();
		tX = tFramePoint.getX ();
		tY = tFramePoint.getY ();
		tNewX = (int) tX + 100;
		tNewY = (int) tY + 100;
		tNewPoint = new Point (tNewX, tNewY);

		return tNewPoint;
	}

	public void showFrame () {
		toTheFront ();
		revalidate ();
	}

	public void hideFrame () {
		setVisible (false);
	}

	public void setScrollPanePSize (Dimension aNewDimension) {
		if (scrollPane != GUI.NO_SCROLL_PANE) {
			scrollPane.setPreferredSize (aNewDimension);
			scrollPane.revalidate ();
		}
	}

	/**
	 * Create a new KButton with the specified parameters.
	 *
	 * @param aLabel     Label for the Button
	 * @param aAction    Action Command for the Button
	 * @param aListener  The Action Listener Class
	 * @param aAlignment The Alignment
	 * @return the newly create KButton
	 */
	public KButton setupButton (String aLabel, String aAction, ActionListener aListener, float aAlignment) {
		KButton tButton;

		tButton = new KButton (aLabel);
		setupButton (aAction, aListener, aAlignment, tButton);

		return tButton;
	}

	/**
	 * Modify the provided KButton with the specified parameters
	 *
	 * @param aAction    Action Command for the Button
	 * @param aListener  The Action Listener Class
	 * @param aAlignment The Alignment
	 * @param aButton    The Button to be modified
	 */
	public void setupButton (String aAction, ActionListener aListener, float aAlignment, KButton aButton) {
		aButton.setActionCommand (aAction);
		aButton.addActionListener (aListener);
		aButton.setAlignmentX (aAlignment);
	}
}