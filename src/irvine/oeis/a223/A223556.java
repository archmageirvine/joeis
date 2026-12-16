package irvine.oeis.a223;

import irvine.oeis.SkewGridColorings;

/**
 * A223556 T(n,k)=Petersen graph (3,1) coloring a rectangular array: number of nXk 0..5 arrays where 0..5 label nodes of a graph with edges 0,1 0,3 3,5 3,4 1,2 1,4 4,5 2,0 2,5 and every array movement to a horizontal or antidiagonal neighbor moves along an edge of this graph, with the array starting at 0.
 * @author Gregory Morse
 */
public class A223556 extends SkewGridColorings {

  /** Construct the sequence. */
  public A223556() {
    super(petersen(3, 1), -1, true);
  }
}
