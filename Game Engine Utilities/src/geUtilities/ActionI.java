package geUtilities;

public interface ActionI {
	
	public enum StateOfAction implements ActionI {
		NoState ("No State"),
		New ("New"),
		Requeseted ("Requested"),
		Pending ("Pending"),
		Received ("Received"),
		SentToAll ("Sent To All"),
		Posted ("Posted"),
		PostedToAll ("Posted To All");
		
		private String enumString;

		StateOfAction (String aEnumString) {
			enumString = aEnumString;
		}

		@Override
		public String toString () {
			return enumString;
		}

		public static ActionI fromString (String aStateOfAction) {
			ActionI tFoundStateOfAction;

			tFoundStateOfAction = StateOfAction.NoState;
			for (ActionI tStateOfAction : StateOfAction.values ()) {
				if (tStateOfAction.toString ().equalsIgnoreCase (aStateOfAction)) {
					tFoundStateOfAction = tStateOfAction;
				}
			}
			
			return tFoundStateOfAction;
		}
	}
}