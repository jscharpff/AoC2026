package challenges.day06;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Stack;

import aocutil.geometry.Coord2D;
import aocutil.graph.Edge;
import aocutil.graph.Graph;
import aocutil.graph.Node;
import aocutil.grid.CoordGrid;

/**
 * Grid of lights that, once untangled, is a nice square grid of lamps
 */
public class LightGrid {
	/** The graph of lights */
	private final Graph grid;

	/**
	 * Reconstructs a light grid from a string description of lights and their
	 * connections
	 * 
	 * @param lights The description of lights and their connections, one per line
	 *               as x - [a,b,c,...]
	 */
	public LightGrid( final List<String> lights ) {
		grid = new Graph( );
		for( final String light : lights ) {
			final String[] l = light.split( "\\-" );
			final Node n = grid.addNode( l[0] );
			for( final String n2 : l[1].split( "," ) ) {
				grid.addEdge( new Edge( n, grid.addNode( n2 ) ) );
			}
		}
	}

	/**
	 * Finds the node that is in the centre of the graph, i.e., the one that has the
	 * lowest maximal distance to any other node
	 * 
	 * @return The centre node
	 */
	public Node getCentre( ) {
		// build APSP matrix for all nodes and store the maximum distance to
		// any other node, the one in the centre must be the one that is
		// closest to every other node
		Node centre = null;
		int minD = Integer.MAX_VALUE;
		for( final Node n : grid.getNodes( ) ) {
			final Map<Node, Integer> D = grid.findAPSPMatrix( n );
			final int maxD = D.values( ).stream( ).mapToInt( i -> i ).max( ).orElse( Integer.MAX_VALUE );

			if( maxD < minD ) {
				minD = maxD;
				centre = n;
			}
		}
		return centre;
	}

	/**
	 * Reconstructs the actual topology of the light grid, then aligns it to a
	 * coordinate grid that is defined by the given positions of light 1, 2 and
	 * 3.
	 * 
	 * @param coords The coordinates of lights 1, 2 and 3
	 * @param light The light to return position of after alignment
	 * @return The position of the specified light after alignment of lights 1,
	 *   2 and 3
	 */
	public Coord2D snapToAndFind( final Coord2D[] coords, final String light ) {
		// first reconstruct a coordinate based grid from the graph of lights
		// use light 1 as starting point for reconstruction
		final CoordGrid<Node> G = new CoordGrid<>( null );
		final Map<Node, Coord2D> N = new HashMap<>( grid.size( ) );
		final Node n1 = grid.getNode( "1" );
		N.put( n1, new Coord2D( 0, 0 ) );
		G.set( N.get( n1 ), n1 );
		
		// setup a triangle of three nodes as initial layout for the algorithm
		// pick one node at random to be the southern neighbour
		final Node nb = n1.getNeighbours().iterator().next();
		N.put( nb, N.get( n1 ).move(0, 1) );
		G.set( N.get( nb ), nb );
		
		// and pick a node as its east neighbour, this must be a node that 
		// connects to the starting node directly and to the southern node via
		// a single hop
		for( final Node n : n1.getNeighbours( ) ) {
			// do not consider the southern neighbour again
			if( n.equals( nb ) ) continue;
			
			// find the first neighbour that shares two nodes with the southern
			// neighbour
			final Set<Node> common = new HashSet<Node>( nb.getNeighbours( ) );
			common.retainAll( n.getNeighbours( ) );
			common.remove( n1 );
			
			// share a node besides the starting node?
			if( common.size( ) != 1 ) continue;
			
			// yes, pick this one as the eastern neighbour
			N.put( n, N.get( n1 ).move( 1, 0 ) );
			G.set( N.get( n ), n );
			break;
		}


		// now we have snapped three nodes in a coordinate system, we can infer
		// the coordinates of the remaining nodes through the connecting edges
		// starting from the initial node
		final Stack<Node> E = new Stack<>( );
		E.push( n1 );
		while( !E.isEmpty( ) ) {
			final Stack<Node> next = new Stack<>( );
			while( !E.isEmpty( ) ) {
				// explore from the next node, try to snap its neighbours and
				// 'corner points': the nodes that share two of its neighbours
				final Node n = E.pop( );

				// first infer positions of direct neighbours, if not known
				for( final Node ngb : n.getNeighbours( ) ) {
					if( N.containsKey( ngb ) ) continue;

					// find neighbour of n on opposite side
					for( final Node op : n.getNeighbours( ) ) {
						final Set<Node> common = new HashSet<>( op.getNeighbours( ) );
						common.retainAll( ngb.getNeighbours( ) );
						common.remove( n );
						
						// no common neighbours means they're at opposite ends of n
						// this means we can snap them to the grid
						if( common.size( ) == 0 ) {
							final Coord2D d = N.get( op ).diff( N.get( n ) );
							final Coord2D newc = N.get( n ).move( d );
							N.put( ngb, newc );
							G.set( newc, ngb );
						}
					}
				}
				
				// now all neighbours are snapped to the grid, snap their corner points
				for( final Node ngb : n.getNeighbours( ) ) {
					for( final Node cp : n.getNeighbours( ) ) { 
						if( ngb.equals( cp ) ) continue;
						
						// find pairs of neighbours that have 2 nodes in common: the
						// current exploration node and second one. The second one is
						// the corner point that we can now also snap to the coords
						final Set<Node> common = new HashSet<>( ngb.getNeighbours( ) );
						common.retainAll( cp.getNeighbours( ) );
						common.remove( n );
						if( common.size( ) != 1 ) continue;
						
						// these two neighbours share a corner point, snap it!
						final Node com = common.iterator( ).next( );
						if( N.containsKey( com ) ) continue;
						final Coord2D nc = N.get( n );
						final Coord2D newc = nc.move( nc.diff( N.get( ngb ) ) ).move( nc.diff( N.get( cp ) ) );
						N.put( com, newc );
						G.set( newc, com );
					}
				}
				
				
				// we have snapped all neighbours and corner points, now
				// explore all neighbours in next round if they have unvisited
				// neighbours themselves
				for( final Node ngb : n.getNeighbours( ) ) {
					final Set<Node> found = new HashSet<>( ngb.getNeighbours( ) );
					found.removeAll( N.keySet( ) );
					if( found.size( ) == 0 ) continue;
					
					// some neighbours not snapped yet, snap from here next
					next.add( ngb );
				}
				
			}
			
			// done with this iteration, add all nodes to snap from in next round
			E.addAll( next );
		}

		// all nodes have been snapped in the grid, now find the rotation/flip
		// of the grid that aligns the lights 1, 2 and 3 to the specified
		// coordinates. This is done simply by trying all orientations
		for( int i = 0; i < 4; i++ ) {
			for( final boolean flip : new boolean[]{ false, true } ) {
				// create new grid by rotating and flipping (if needed)
				CoordGrid<Node> Gnew = G.rotate( i );
				if( flip ) Gnew = Gnew.flip( true );
				
				// get relative position of light 1 in this new grid
				final Coord2D l1 = Gnew.find( grid.getNode( "1" ) ).iterator( ).next( ).diff( coords[0] );
				
				// check if other coordinates match relatively to l1 in this orientation
				boolean match = true;
				for( int j = 0; j < coords.length; j++ )
					match &= coords[j].equals( Gnew.find( grid.getNode( "" + (j+1) ) ).iterator( ).next( ).move( l1 ) );
				
				// yes, all coordinates match relative positions! Return the
				// position of the light we seek
				if( match ) return Gnew.find( grid.getNode( light ) ).iterator( ).next( ).move( l1 );
			}
		}

		// failed to find the correct alignment of lights
		throw new RuntimeException( "Failed to find correct alignment for given coordinates" );
	}
}
