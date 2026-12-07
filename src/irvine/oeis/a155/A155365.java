package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155365 Number of ways to place zero or more nonadjacent 1,1 2,1 2,2 3,1 4,1 5,0 5,1 6,1 polyhexes in any orientation on a planar nXnXn triangular grid.
 * orientation on a planar nXnXn triangular grid.
 * @author Gregory Morse
 */
public class A155365 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155365() {
    super(6, "1,1 2,1 2,2 3,1 4,1 5,0 5,1 6,1");
  }
}
