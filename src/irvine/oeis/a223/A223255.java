package irvine.oeis.a223;

import irvine.oeis.GridHomomorphisms;

/**
 * A223255 T(n,k)=Two-loop graph coloring a rectangular array: number of nXk 0..4 arrays where 0..4 label nodes of a graph with edges 0,1 1,2 2,0 0,3 3,4 4,0 and every array movement to a horizontal or vertical neighbor moves along an edge of this graph.
 * @author Gregory Morse
 */
public class A223255 extends GridHomomorphisms {

  /** Construct the sequence. */
  public A223255() {
    super(windmill(2), -1);
  }
}
