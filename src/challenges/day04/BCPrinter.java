package challenges.day04;

/**
 * The Barcode Printer that can print barcodes from repetitive sequences
 * 
 */
public class BCPrinter {
	/** The barcode we are replicating */
	private final String bcode;
	
	/** The string of all possible barcode characters */
	private static final String C = "roygbv";

	/**
	 * Creates a new Barcode Printer
	 * 
	 * @param barcode The barcode to replicate
	 */
	public BCPrinter( final String barcode ) {
		this.bcode = barcode;
	}
	
	/**
	 * Finds a subsequence of characters that, if repeated enough times, can
	 * print the barcode.
	 * 
	 * @return The repeatable sequence that can produce the barcode
	 */
	public String findPrintSequence( ) {
		// go over all substrings and try to see what sub patterns match
		// possible printing sequences
		for( int i = 1; i < bcode.length(); i++ ) {
			final String testseq = bcode.substring( 0, i );

			// check if the pattern matches
			if( !checkPattern( testseq ) ) continue;
			
			// yes, try and synthesize a valid sequence without wildcards
			String seq = testseq;
			int idx = -1;
			while( (idx = seq.indexOf( '?', idx + 1 )) != -1 ) {
				// replace the next wildcard by any of the other characters and
				// test if the pattern is still valid
				for( final char c : C.toCharArray() ) {
					// replace
					final String newseq = seq.substring(0, idx ) + c + seq.substring( idx + 1 );
					if( !checkPattern( newseq ) ) continue;
					
					// pattern is still valid, replace it and continue to next
					// wildcard if any
					seq = newseq;
					break;
				}
			};
			
			// all wildcards replaced? we've got a winner!
			if( seq.indexOf('?') == -1 ) return seq;
		}
		
		// there is no possible smaller print sequence for this code than its
		// exact copy
		return bcode;
	}
	
	/**
	 * Checks if the given sequence, possibly containing wildcards, matches the
	 * barcode if repeated enough times
	 * 
	 * @param seq The sequence to test
	 * @return True iff this sequence matches the barcode when repeated
	 */
	private boolean checkPattern( final String seq ) {
		// check all characters in the sequence
		for( int i = 0; i < seq.length(); i++ ) { 
			// ignore wildcards in pattern match
			final char c = seq.charAt( i );
			if( c == '?' ) continue;
			
			// check other characters for exact matches
			for( int j = i; j < bcode.length(); j += seq.length() ) {
				final char check = bcode.charAt( j );
				
				// this character does not match the sequence
				if( check != c && check != '?' ) return false;
			}
		}
		
		// no character did fail hence all must match!
		return true;
	}
}
