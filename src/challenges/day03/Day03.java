package challenges.day03;

import java.util.List;

import aocutil.io.FileReader;

public class Day03 {

	/**
	 * Day 3 of the Advent of Code 2026
	 * 
	 * https://adventofcode.com/2026/day/3
	 * 
	 * @param args The command line arguments
	 * @throws Exception
	 */
	public static void main( final String[] args ) throws Exception {
		final List<String> ex_input = new FileReader( Day03.class.getResource( "example.txt" ) ).readLines( );
		final List<String> ex2_input = new FileReader( Day03.class.getResource( "example2.txt" ) ).readLines( );
		final List<String> ex3_input = new FileReader( Day03.class.getResource( "example3.txt" ) ).readLines( );
		final List<String> ex4_input = new FileReader( Day03.class.getResource( "example4.txt" ) ).readLines( );
		final List<String> input = new FileReader( Day03.class.getResource( "input.txt" ) ).readLines( );
		
		System.out.println( "---[ Part 1 ]---" );
		System.out.println( "Example: " + part1( ex_input ) );
		System.out.println( "Example: " + part1( ex2_input ) );
		System.out.println( "Answer : " + part1( input ) );

		System.out.println( "\n---[ Part 2 ]---" );
		System.out.println( "Example: " + part2( ex_input ) );
		System.out.println( "Example: " + part2( ex3_input ) );
		System.out.println( "Example: " + part2( ex4_input ) );
		System.out.println( "Answer : " + part2( input ) );
	}
	
	/**
	 * Counts the number of square areas in the forest that have a tree at each
	 * of its corner points
	 * 
	 * @param input The list of strings describing the tree layout
	 * @return The number of tree-cornered squares in the forest
	 */
	private static long part1( final List<String> input ) {
		return new Forest( input ).countSquares( false );
	}

	/**
	 * Counts the number of square areas in the forest that have a tree at each
	 * of its corner point. This part includes rotated squares as well
	 * 
	 * @param input The list of strings describing the tree layout
	 * @return The number of tree-cornered squares in the forest, in any
	 *   possible rotation
	 */
	private static long part2( final List<String> input ) {
		return new Forest( input ).countSquares( true );
	}
}