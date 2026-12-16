package irvine.oeis.a223;

import irvine.oeis.GridHomomorphisms;

/**
 * A223305 T(n,k)=4X4X4 triangular graph coloring a rectangular array: number of nXk 0..9 arrays where 0..9 label nodes of a graph with edges 0,1 0,2 1,2 1,3 1,4 2,4 3,4 2,5 4,5 3,6 3,7 4,7 6,7 4,8 5,8 7,8 5,9 8,9 and every array movement to a horizontal or vertical neighbor moves along an edge of this graph.
 * @author Gregory Morse
 */
public class A223305 extends GridHomomorphisms {

  /** Construct the sequence. */
  public A223305() {
    super(triangle(4, true), -1);
  }
}
