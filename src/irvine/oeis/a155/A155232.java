package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155232 Number of ways to place zero or more nonadjacent 0,0 1,0 1,1 2,0 2,2 polyhexes in any orientation on a planar nXnXn triangular grid.
 * planar nXnXn triangular grid.
 * @author Gregory Morse
 */
public class A155232 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155232() {
    super(2, "0,0 1,0 1,1 2,0 2,2");
  }
}
