package irvine.oeis.a223;

import irvine.oeis.GridHomomorphisms;

/**
 * A223415 T(n,k)=4X4X4 triangular graph without horizontal edges coloring a rectangular array: number of nXk 0..9 arrays where 0..9 label nodes of a graph with edges 0,1 0,2 1,3 1,4 2,4 2,5 3,6 3,7 4,7 4,8 5,8 5,9 and every array movement to a horizontal or vertical neighbor moves along an edge of this graph.
 * @author Gregory Morse
 */
public class A223415 extends GridHomomorphisms {

  /** Construct the sequence. */
  public A223415() {
    super(triangle(4, false), -1);
  }
}
