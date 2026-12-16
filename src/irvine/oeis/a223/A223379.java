package irvine.oeis.a223;

import irvine.math.graph.GraphFactory;
import irvine.oeis.GridHomomorphisms;

/**
 * A223379 T(n,k)=3X3 square grid graph coloring a rectangular array: number of nXk 0..8 arrays where 0..8 label nodes of the square grid graph and every array movement to a horizontal or vertical neighbor moves along an edge of this graph.
 * @author Gregory Morse
 */
public class A223379 extends GridHomomorphisms {

  /** Construct the sequence. */
  public A223379() {
    super(GraphFactory.grid(3, 3), -1);
  }
}
