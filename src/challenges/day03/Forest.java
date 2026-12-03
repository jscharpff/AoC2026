package challenges.day03;

import java.util.List;

/**
 * Forest that describes a matrix of tree positions
 *  
 * @author Joris
 */
public class Forest {
	/** The size of the forest */
	private final int width, height ;
	
	/** The map of the forest */
	private final boolean[][] M;
	
	/**
	 * Constructs the matrix map of the forest from a list of strings
	 * 
	 * @param map The tree positions described by a list of strings such that
	 *   every string corresponds to a row where trees are marked by '#'
	 */
	public Forest( final List<String> map ) {
		// transform input into an NxM array of booleans with value true iff
		// there is a tree present at a certain position in the forest
		width = map.get(0).length();
		height = map.size();
		M = new boolean[ width ][ height ];
		for( int y = 0; y < map.size(); y++ ) {
			final String row = map.get( y );
			for( int x = 0; x < row.length(); x++ )
				if( row.charAt( x ) == '#' ) M[x][y] = true; 
		}
	}

	/**
	 * Counts the number of (rotated) squares that can be found in the forest
	 * where at each of its corner points there is a tree. 
	 * 
	 * @param rotated Also count rotated squares
	 * @return The number of squares that can be found with a tree in each of
	 *   its corner points 
	 */
	public long countSquares( final boolean rotated ) {
		long count = 0;
		
		// start count from all possible top left corner points
		for( int y = 0; y < height - 1; y++ ) {
			for( int x = 0; x < width - 1; x++ ) {
				// no tree here? not a valid corner point
				if( !M[x][y] ) continue;
				
				// go over all possible top right corner points
				for( int dx = 1; dx < width - x; dx++ ) {
					// find top right corner points in all possible rotations
					// in the bottom-right quadrant starting from the top left
					// corner (or just horizontal if rotated is false)
					for( int dy = 0; dy < (rotated ? height - y : 1); dy++ ) {
						// is this a valid top right corner point that has a tree?
						final int xtr = x + dx, ytr = y + dy;
						if( xtr < 0 || xtr >= width || ytr < 0 || ytr >= height ) continue;
						if( !M[xtr][ytr] ) continue;

						// yes, compute the other corner point coordinates
						final int xbl = x - dy, ybl = y + dx;
						final int xbr = xtr - dy, ybr = ytr + dx;
						if( xbl < 0 || xbl >= width || ybl < 0 || ybl >= height ) continue;
						if( xbr < 0 || xbr >= width || ybr < 0 || ybr >= height ) continue;
						
						// count a square if there are trees in both other
						// (valid) corner points
						if( M[xbl][ybl] && M[xbr][ybr] ) count++;
					}
				}
			}
		}
		
		return count;
	}
}
