package challenges.day02;

import java.util.Arrays;

import aocutil.io.FileReader;

public class Day02 {

	/**
	 * Day 2 of the Advent of Code 2026
	 * 
	 * https://adventofcode.com/2026/day/2
	 * 
	 * @param args The command line arguments
	 * @throws Exception
	 */
	public static void main( final String[] args ) throws Exception {
		final String ex_input = new FileReader( Day02.class.getResource( "example.txt" ) ).readLines( ).get( 0 );
		final String ex2_input = new FileReader( Day02.class.getResource( "example2.txt" ) ).readLines( ).get( 0 );
		final String input = new FileReader( Day02.class.getResource( "input.txt" ) ).readLines( ).get( 0 );
		
		System.out.println( "---[ Part 1 ]---" );
		System.out.println( "Example: " + part1( ex_input ) );
		System.out.println( "Answer : " + part1( input ) );

		System.out.println( "\n---[ Part 2 ]---" );
		System.out.println( "Example: " + part2( ex2_input ) );
		System.out.println( "Answer : " + part2( input ) );
	}
	
	/**
	 * Computes the total units of distance travelled by following the
	 * specified pattern of next waypoints.
	 * 
	 * @param input The string that represents the waypoints to visit
	 * @return The total steps needed to travel to all waypoints specified
	 */
	private static long part1( final String input ) {
		final String WP = "roygbv"; // fixed order of waypoints
		final String moves = "r" + input; // add the starting waypoint to the route
		
		// compute travel distance per subsequent pair of waypoints
		long dist = 0;
		for( int idx = 1; idx < moves.length( ); idx++ ) {
			int d = WP.indexOf( moves.charAt( idx ) ) - WP.indexOf( moves.charAt( idx - 1 ) );
			if( d <= 0 ) d += 6;
			dist += d;
		}
		return dist;
	}

	/**
	 * Computes the maximum travel distance that can be achieved by visiting
	 * the specified waypoints in any order. 
	 * 
	 * @param instr The list of waypoint instructions as a string of characters 
	 * @return The maximum travelling distance that can be achieved by
	 *   reordering the waypoint instructions.    
	 */
	private static long part2( final String input ) {
		// use a string to sort the waypoints on their distance from the
		// starting waypoint 'r'
		final String sort = "rvbgyo";
		
		// then sort the actual waypoint instructions using this distance
		// encoding, thus giving the maximal distance instruction set
		final Character[] sorted = new Character[ input.length( ) ];
		for( int i = 0; i < input.length( ); i++ ) sorted[i] = input.charAt( i );
		Arrays.sort( sorted, (x,y) -> sort.indexOf( x ) - sort.indexOf( y ) );
		
		// recreate the instruction from the sorted characters and compute
		// travel distance using part1 solution
		final StringBuilder sb = new StringBuilder( );
		for( final char c : sorted ) sb.append( c );		
		return part1( sb.toString( ) );
	}
}