package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155237 Number of ways to place zero or more nonadjacent 0,0 1,0 2,0 3,0 4,0 polyhexes in any orientation on a planar nXnXn triangular grid.
 * planar nXnXn triangular grid.
 * @author Gregory Morse
 */
public class A155237 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155237() {
    super(4, "0,0 1,0 2,0 3,0 4,0");
  }
}
