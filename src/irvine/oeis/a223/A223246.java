package irvine.oeis.a223;

import irvine.oeis.GridHomomorphisms;

/**
 * A223246 3-loop graph coloring a rectangular array: number of nX7 0..6 arrays where 0..6 label nodes of a graph with edges 0,1 1,2 2,0 0,3 3,4 4,0 0,5 5,6 6,0 and every array movement to a horizontal or vertical neighbor moves along an edge of this graph.
 * @author Gregory Morse
 */
public class A223246 extends GridHomomorphisms {

  /** Construct the sequence. */
  public A223246() {
    super(windmill(3), 7);
  }
}
