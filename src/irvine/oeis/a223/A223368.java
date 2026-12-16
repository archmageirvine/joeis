package irvine.oeis.a223;

import irvine.oeis.GridHomomorphisms;

/**
 * A223368 6 X 6 X 6 triangular graph coloring a rectangular array: number of n X 6 0..20 arrays where 0..20 label nodes of the fully triangulated graph and every array movement to a horizontal or vertical neighbor moves along an edge of this graph.
 * @author Gregory Morse
 */
public class A223368 extends GridHomomorphisms {

  /** Construct the sequence. */
  public A223368() {
    super(triangle(6, true), 6);
  }
}
