package irvine.oeis.a223;

import irvine.oeis.GridHomomorphisms;

/**
 * A223423 T(n,k)=3-level binary fanout graph coloring a rectangular array: number of nXk 0..6 arrays where 0..6 label nodes of a graph with edges 0,1 1,3 1,4 0,2 2,5 2,6 and every array movement to a horizontal or vertical neighbor moves along an edge of this graph.
 * @author Gregory Morse
 */
public class A223423 extends GridHomomorphisms {

  /** Construct the sequence. */
  public A223423() {
    super(binaryTree(3), -1);
  }
}
