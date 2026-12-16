package irvine.oeis.a223;

import irvine.oeis.GridHomomorphisms;

/**
 * A223247 T(n,k)=3-loop graph coloring a rectangular array: number of nXk 0..6 arrays where 0..6 label nodes of a graph with edges 0,1 1,2 2,0 0,3 3,4 4,0 0,5 5,6 6,0 and every array movement to a horizontal or vertical neighbor moves along an edge of this graph.
 * @author Gregory Morse
 */
public class A223247 extends GridHomomorphisms {

  /** Construct the sequence. */
  public A223247() {
    super(windmill(3), -1);
  }
}
