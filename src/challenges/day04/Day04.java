package challenges.day04;

import java.util.List;

import aocutil.io.FileReader;

public class Day04 {

	/**
	 * Day 4 of the Advent of Code 2026
	 * 
	 * https://adventofcode.com/2026/day/4
	 * 
	 * @param args The command line arguments
	 * @throws Exception
	 */
	public static void main( final String[] args ) throws Exception {
		final List<String> ex_input = new FileReader( Day04.class.getResource( "example.txt" ) ).readLines( );
		final List<String> ex2_input = new FileReader( Day04.class.getResource( "example2.txt" ) ).readLines( );
		final List<String> input = new FileReader( Day04.class.getResource( "input.txt" ) ).readLines( );
		
		System.out.println( "---[ Part 1 ]---" );
		System.out.println( "Example: " + part1( ex_input ) );
		System.out.println( "Answer : " + part1( input ) );

		System.out.println( "\n---[ Part 2 ]---" );
		System.out.println( "Example: " + part2( ex2_input ) );
		System.out.println( "Answer : " + part2( input ) );
	}
	
	/**
	 * Finds the smallest sequences of characters that, when repeated, recreate
	 * the given barcodes.
	 * 
	 * @param input The list of barcodes
	 * @return The sum of all smallest sequence sizes over all barcodes
	 */
	private static long part1( final List<String> input ) {
		return input.stream().mapToLong( x -> new BCPrinter( x ).findPrintSequence( ).length() ).sum();
	}

	/**
	 * Same as part 1 but now the list of barcodes is actually considered a
	 * single, long barcode. 
	 * 
	 * @param input The barcode as a list of line-separated parts
	 * @return The size of the smallest sequence that can print the barcode
	 *   when repeated
	 */
	private static long part2( final List<String> input ) {
		final String bcode = input.stream().reduce( "", (x,y) -> (x + y) );
		return new BCPrinter( bcode ).findPrintSequence().length();
	}
}