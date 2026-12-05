package geUtilities;

public interface ActionI {
	
	public enum StateOfAction implements ActionI {
		NoState ("No State"),
		New ("New"),
		Requeseted ("Requested"),
		Pending ("Pending"),
		Received ("Received"),
		SentToAll ("Sent To All"),
		Complete ("Complete"),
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

		public static ActionI.StateOfAction fromString (String aStateOfAction) {
			ActionI.StateOfAction tFoundStateOfAction;

			tFoundStateOfAction = StateOfAction.NoState;
			for (ActionI tStateOfAction : StateOfAction.values ()) {
				if (tStateOfAction.toString ().equalsIgnoreCase (aStateOfAction)) {
					tFoundStateOfAction = (StateOfAction) tStateOfAction;
				}
			}
			
			return tFoundStateOfAction;
		}
	}
}