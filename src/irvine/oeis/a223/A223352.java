package irvine.oeis.a223;

import irvine.oeis.GridHomomorphisms;

/**
 * A223352 T(n,k)=3X3X3 triangular graph without horizontal edges coloring a rectangular array: number of nXk 0..5 arrays where 0..5 label nodes of a graph with edges 0,1 0,2 1,3 1,4 2,4 2,5 and every array movement to a horizontal or vertical neighbor moves along an edge of this graph.
 * @author Gregory Morse
 */
public class A223352 extends GridHomomorphisms {

  /** Construct the sequence. */
  public A223352() {
    super(triangle(3, false), -1);
  }
}
