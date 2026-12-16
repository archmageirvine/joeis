package irvine.oeis.a223;

import irvine.oeis.GridHomomorphisms;

/**
 * A223297 T(n,k)=4-loop graph coloring a rectangular array: number of nXk 0..8 arrays where 0..8 label nodes of a graph with edges 0,1 1,2 2,0 0,3 3,4 4,0 0,5 5,6 6,0 0,7 7,8 8,0 and every array movement to a horizontal or vertical neighbor moves along an edge of this graph.
 * @author Gregory Morse
 */
public class A223297 extends GridHomomorphisms {

  /** Construct the sequence. */
  public A223297() {
    super(windmill(4), -1);
  }
}
