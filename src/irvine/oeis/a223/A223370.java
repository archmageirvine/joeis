package irvine.oeis.a223;

import irvine.oeis.GridHomomorphisms;

/**
 * A223370 T(n,k)=6X6X6 triangular graph coloring a rectangular array: number of nXk 0..20 arrays where 0..20 label nodes of the fully triangulated graph and every array movement to a horizontal or vertical neighbor moves along an edge of this graph.
 * @author Gregory Morse
 */
public class A223370 extends GridHomomorphisms {

  /** Construct the sequence. */
  public A223370() {
    super(triangle(6, true), -1);
  }
}
