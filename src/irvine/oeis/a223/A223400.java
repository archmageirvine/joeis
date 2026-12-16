package irvine.oeis.a223;

import irvine.math.graph.GraphFactory;
import irvine.oeis.GridHomomorphisms;

/**
 * A223400 4X4 square grid graph coloring a rectangular array: number of nX6 0..15 arrays where 0..15 label nodes of the square grid graph and every array movement to a horizontal or vertical neighbor moves along an edge of this graph.
 * @author Gregory Morse
 */
public class A223400 extends GridHomomorphisms {

  /** Construct the sequence. */
  public A223400() {
    super(GraphFactory.grid(4, 4), 6);
  }
}
