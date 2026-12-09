package challenges.day05;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Stack;

/**
 * Fancy Microwave that offers a very peculiar way to input the MW time
 */
public class FancyMicrowave {
	/** The list of buttons on this MW */
	private final List<FMWButton> buttons;
	
	/**
	 * Creates a new Fancy Microwave with the given buttonset
	 * 
	 * @param buttons The buttons as a space-separated string
	 */
	public FancyMicrowave( final String buttons ) {
		this.buttons = new ArrayList<>( );
		for( final String b : buttons.split(" ") ) this.buttons.add( new FMWButton( b ) );
	}
	
	/**
	 * Finds all distinct microwave durations that can be set by pressing any
	 * combination of N input buttons
	 * 
	 * @param presses The number of buttons to press 
	 * @return The map of unique display values that can be achieved with for
	 *   each value (one of) the button sequence that leads to that value
	 */
	public Map<Long, String> findAllReachableMaxPresses( final int presses ) {		
		// generate all possible combination of N button presses and store them
		// in the map based on their outcome
		final Map<Long, String> M = new HashMap<>();
		findAllReachableMP( presses, new Stack<>(), M );
		return M;
	}

	/**
	 * Do a depth-first search to generate all combinations of N button presses
	 * and add their display value to the map of found sequences, if new
	 * 
	 * @param presses The exact amount of button presses
	 * @param B The stack that keeps track of buttons "pressed" so far
	 * @param M The map that is constructed and will eventually contain all
	 *   unique display values and one sequence to achieve it
	 */
	private void findAllReachableMP( final int presses, final Stack<FMWButton> B, final Map<Long, String> M ) {
		// have we generated a sequence of exactly 'presses' buttons?
		if( B.size() >= presses ) {
			// yes, generate the display value and store if new
			final long res = toLong( pressAll( B, "0" ) );
			M.putIfAbsent( res, toButtonString( B ) );
			return;
		}

		// not yet, try all button presses from the current sequence
		for( final FMWButton b : buttons ) {
			B.push(b);
			findAllReachableMP(presses, B, M);
			B.pop();
		}
	}
	
	/**
	 * Finds all possible display values that can be achieved through sequences
	 * of button presses that keep the display value within a maximum amount of
	 * digits
	 * 
	 * @param maxdigits The maximum amount of digits the display can support,
	 *   any sequence that requires more digits is considered invalid
	 * @return The number of unique display values that can be achieved without
	 *   needing more than maxdigits digits while entering its button sequence
	 */
	public Set<Long> findAllReachableMaxDigits( final int maxdigits ) {
		// keep track of unique display values
		final Set<Long> M = new HashSet<>();
		
		// then do a breadth-first search that continuously explores new
		// display values, starting at the initial display value of "0"
		Stack<String> E = new Stack<>();
		E.push( "0" );
		while( !E.isEmpty() ) {
			final Stack<String> N = new Stack<>( );
			while( !E.isEmpty() ) {
				final String disp = E.pop();
				if( disp.length() > maxdigits ) continue;
				if( M.contains( toLong( disp ) ) ) continue;
				
				for( final FMWButton b : buttons ) N.push( b.press( disp ) );
				M.add( toLong( disp ) );
			}
			E = N;
		}
		
		return M;
	}
	
	/**
	 * Simulates pressing all buttons in the stack from the given initial
	 * display value
	 * 
	 * @param B The sequence of buttons to press
	 * @param startdisp The initial value of the display
	 * @return The resulting display value after all buttons have been pressed
	 */
	public String pressAll( final Collection<FMWButton> B, final String startdisp ) {
		String displ = "" + startdisp;
		for( final FMWButton b : B ) displ = b.press( displ );
		return displ;
	}

	/**
	 * Converts the collection of buttons into a human readable, space separated
	 * string of button labels
	 * 
	 * @param B The sequence of buttons
	 * @return The string that describes the buttons
	 */
	private String toButtonString( final Collection<FMWButton> B ) {
		final StringBuilder sb = new StringBuilder();
		for( final FMWButton b : B) sb.append( b.toString() + " " );
		return sb.toString();
	}
	
	/**
	 * Utility function to convert into long value which also accepts the empty
	 * string
	 * 
	 * @param val The string value to convert into long
	 * @return It's long value
	 */
	private static long toLong( final String val ) {
		if( val.equals("") ) return 0;
		return Long.parseLong(val);
	}
	
	
	/**
	 * Private class to hold a button
	 */
	private static class FMWButton { 
		/** The button's action as a string */
		private final String action;

		/**
		 * Creates a new button from a string description
		 * 
		 * @param b The button as a '[action]' string
		 */
		protected FMWButton( final String b ) {
			this.action = b.substring( 1, b.length() - 1 );
		}
		
		/**
		 * Simulates the pressing of the button. This will modify the given
		 * display value according to the button action
		 * 
		 * @param display The current display value
		 * @return The new display value that results from pressing the button
		 *   when the given display value is shown
		 */
		protected String press( final String display ) {
			// apply the right action
			if( action.equals( "oct" ) ) {
				// convert into octal value
				return Long.toOctalString( toLong( display ) );
			} else if( action.equals( "bksp" ) ) {
				// remove last digit (if any)
				if( display.length() == 0 ) return display;
				return display.substring( 0, display.length() - 1 );
			} else if( action.indexOf("->") != -1 ) {
				// A -> B, replace all digits A by B
				final int idx = action.indexOf( "->" );
				return display.replaceAll( action.substring( 0, idx ), action.substring( idx + 2 )) ;
			} else if( action.indexOf( "*" ) != -1 ) {
				// multiply
				return "" + (toLong( display ) * toLong( action.substring( 1 ) ));
			} else if( action.indexOf( "/" ) != -1 ) {
				// divide
				return "" + (toLong( display ) / toLong( action.substring( 1 ) ));
			} else {
				// simply append the number, replace if previous value was 0
				return toLong( display ) == 0 ? action : display + action;
			}
		}
		
		/**
		 * @return The button as a string [action]
		 */
		@Override
		public String toString() {
			return "[" + action + "]";
		}
	}
}
