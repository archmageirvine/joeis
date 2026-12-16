package irvine.oeis.a223;

import irvine.oeis.GridHomomorphisms;

/**
 * A223366 6 X 6 X 6 triangular graph coloring a rectangular array: number of n X 4 0..20 arrays where 0..20 label nodes of the fully triangulated graph and every array movement to a horizontal or vertical neighbor moves along an edge of this graph.
 * @author Gregory Morse
 */
public class A223366 extends GridHomomorphisms {

  /** Construct the sequence. */
  public A223366() {
    super(triangle(6, true), 4);
  }
}
