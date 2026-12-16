package irvine.oeis.a223;

import irvine.math.graph.GraphFactory;
import irvine.oeis.GridHomomorphisms;

/**
 * A223378 3X3 square grid graph coloring a rectangular array: number of nX7 0..8 arrays where 0..8 label nodes of the square grid graph and every array movement to a horizontal or vertical neighbor moves along an edge of this graph.
 * @author Gregory Morse
 */
public class A223378 extends GridHomomorphisms {

  /** Construct the sequence. */
  public A223378() {
    super(GraphFactory.grid(3, 3), 7);
  }
}
