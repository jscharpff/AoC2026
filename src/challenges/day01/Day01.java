package challenges.day01;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

import aocutil.io.FileReader;

public class Day01 {

	/**
	 * Day 1 of the Advent of Code 2026
	 * 
	 * https://adventofcode.com/2026/day/1
	 * 
	 * @param args The command line arguments
	 * @throws Exception
	 */
	public static void main( final String[] args ) throws Exception {
		final List<String> ex_input = new FileReader( Day01.class.getResource( "example.txt" ) ).readLines( );
		final List<String> input = new FileReader( Day01.class.getResource( "input.txt" ) ).readLines( );
		
		System.out.println( "---[ Part 1 ]---" );
		System.out.println( "Example: " + getTop( ex_input, true ) );
		System.out.println( "Answer : " + getTop( input, true ) );

		System.out.println( "\n---[ Part 2 ]---" );
		System.out.println( "Example: " + getTop( ex_input, false ) );
		System.out.println( "Answer : " + getTop( input, false ) );
	}
	
	/**
	 * Gets the n most or least common IDs in the list of entries. 
	 * 
	 * @param input The list of IDs
	 * @param desc True to return the list of most occurring, false for least
	 *   occurring
	 * @return The product of the 3 IDs that occur the most or least, depending
	 *   on the desc parameter 
	 */
	private static long getTop( final List<String> input, final boolean desc ) {
		// count entries per ID
		final Map<Integer, Long> C = new HashMap<>();
		for( final String s : input ) {
			final int i = Integer.parseInt( s );
			C.put( i, C.getOrDefault( i, 0l ) + 1 );
		}
		
		// sort map keys as a list by their count
		final List<Entry<Integer, Long>> l = new ArrayList<>( C.entrySet() );
		l.sort( (x,y) -> Long.compare( desc ? y.getValue() : x.getValue(), desc ? x.getValue() : y.getValue()) );
	
		// return product of top 3 ID entries (either ascending or descending)
		return l.stream().limit( 3 ).mapToLong( x -> x.getKey() ).reduce( 1l, (x,y) -> x * y );
	}
}