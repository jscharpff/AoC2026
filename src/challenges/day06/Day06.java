package challenges.day06;

import java.util.List;

import aocutil.geometry.Coord2D;
import aocutil.io.FileReader;

public class Day06 {

	/**
	 * Day 6 of the Advent of Code 2026
	 * 
	 * https://adventofcode.com/2026/day/6
	 * 
	 * @param args The command line arguments
	 * @throws Exception
	 */
	public static void main( final String[] args ) throws Exception {
		final List<String> ex_input = new FileReader( Day06.class.getResource( "example.txt" ) ).readLines( );
		final List<String> input = new FileReader( Day06.class.getResource( "input.txt" ) ).readLines( );
		
		System.out.println( "---[ Part 1 ]---" );
		System.out.println( "Example: " + part1( ex_input ) );
		System.out.println( "Answer : " + part1( input ) );

		System.out.println( "\n---[ Part 2 ]---" );
		System.out.println( "Example: " + part2( ex_input, new Coord2D[] { new Coord2D(11, 20), new Coord2D(10, 22), new Coord2D(12, 20) }, "7" ) );
		System.out.println( "Answer : " + part2( input, new Coord2D[] { new Coord2D(47, 30), new Coord2D(29, 59), new Coord2D(56, 35) }, "2026" ) );
	}
	
	/**
	 * Finds the light that is at the centre of a grid of lights
	 * 
	 * @param input The grid of lights, specified through a series of
	 *   connections [x -> a, b, ...]. Each row specifies the light ID x,
	 *   followed by a comma separated list of IDs of the lights it is connected
	 *   to
	 * @return The ID of the light that is at the centre of the grid
	 */
	private static long part1( final List<String> input ) {
		return Long.parseLong( new LightGrid( input ).getCentre( ).getLabel( ) );
	}

	/**
	 * Aligns the lights in the grid to a 2D coordinate system such that lights
	 * 1, 2 and 3 are aligned at the positions given, then returns the ID of
	 * the light at the requested position.
	 * 
	 * @param input The grid of lights, specified through a series of
	 *   connections [x -> a, b, ...]. Each row specifies the light ID x,
	 *   followed by a comma separated list of IDs of the lights it is connected
	 *   to
	 * @param snapCoords An array of coordinates of size n such that the first n
	 *   lights must align with these positions.
	 * @param light The light to, after alignment, return the 2D position of
	 * @return The position of the specified light after aligning the light
	 *   grid to the specified coordinates
	 */
	private static String part2( final List<String> input, final Coord2D[] snapCoords, final String light ) {
		return new LightGrid( input ).snapToAndFind( snapCoords, light ).toString();
	}
}