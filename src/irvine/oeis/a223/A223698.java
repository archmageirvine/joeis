package irvine.oeis.a223;

import irvine.oeis.SkewGridColorings;

/**
 * A223698 Petersen graph (8,2) coloring a rectangular array: number of 7Xn 0..15 arrays where 0..15 label nodes of a graph with edges 0,1 0,8 8,14 8,10 1,2 1,9 9,15 9,11 2,3 2,10 10,12 3,4 3,11 11,13 4,5 4,12 12,14 5,6 5,13 13,15 6,7 6,14 7,0 7,15 and every array movement to a horizontal or antidiagonal neighbor moves along an edge of this graph.
 * @author Gregory Morse
 */
public class A223698 extends SkewGridColorings {

  /** Construct the sequence. */
  public A223698() {
    super(petersen(8, 2), -7, false);
  }
}
