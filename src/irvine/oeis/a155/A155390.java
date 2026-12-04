package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155390 Number of ways to place zero or more nonadjacent 0,0 1,0 2,0 3,0 4,1 5,1 6,1 7,1 polyhexes in any orientation on a planar nXnXn triangular grid.
 * orientation on a planar nXnXn triangular grid.
 * @author Gregory Morse
 */
public class A155390 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155390() {
    super(7, "0,0 1,0 2,0 3,0 4,1 5,1 6,1 7,1");
  }
}
