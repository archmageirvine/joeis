package irvine.oeis.a223;

import irvine.oeis.GridHomomorphisms;

/**
 * A223367 6X6X6 triangular graph coloring a rectangular array: number of nX5 0..20 arrays where 0..20 label nodes of the fully triangulated graph and every array movement to a horizontal or vertical neighbor moves along an edge of this graph.
 * @author Gregory Morse
 */
public class A223367 extends GridHomomorphisms {

  /** Construct the sequence. */
  public A223367() {
    super(triangle(6, true), 5);
  }
}
