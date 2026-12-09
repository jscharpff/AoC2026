
package challenges.day05;

import java.util.Map;
import java.util.Set;

import aocutil.io.FileReader;

public class Day05 {

	/**
	 * Day 5 of the Advent of Code 2026
	 * 
	 * https://adventofcode.com/2026/day/5
	 * 
	 * @param args The command line arguments
	 * @throws Exception
	 */
	public static void main( final String[] args ) throws Exception {
		final String ex_input = new FileReader( Day05.class.getResource( "example.txt" ) ).readLines( ).get( 0 );
		final String input = new FileReader( Day05.class.getResource( "input.txt" ) ).readLines( ).get( 0 );
		
		System.out.println( "---[ Part 1 ]---" );
		System.out.println( "Example: " + part1( ex_input ) );
		System.out.println( "Answer : " + part1( input ) );

		System.out.println( "\n---[ Part 2 ]---" );
		System.out.println( "Example: " + part2( ex_input ) );
		System.out.println( "Answer : " + part2( input ) );
	}
	
	/**
	 * Finds all possible display values that can be found by pressing any
	 * combinations of three buttons on the Fancy Microwave
	 * 
	 * @param input The microwave buttons as a space-separated string
	 * @return The sum of unique display values after any three button presses
	 */
	private static long part1( final String input ) {
		final Map<Long, String> M = new FancyMicrowave( input ).findAllReachableMaxPresses( 3 );
		return M.keySet().stream().mapToLong( l -> l ).sum();
	}

	/**
	 * Finds all possible display values that can be found by pressing any
	 * number of buttons on the Fancy Microwave while keeping within at most
	 * four display digits
	 * 
	 * @param input The microwave buttons as a space-separated string
	 * @return The sum of unique display values over all valid button sequences
	 *   that use at most four display digits
	 */
	private static long part2( final String input ) {
		final Set<Long> M = new FancyMicrowave( input ).findAllReachableMaxDigits( 4 );
		return M.stream().mapToLong( l -> l ).sum();
	}
}