package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155222 Number of ways to place zero or more nonadjacent 1,0 1,1 2,0 3,0 polyhexes in any orientation on a planar nXnXn triangular grid.
 * nXnXn triangular grid.
 * @author Gregory Morse
 */
public class A155222 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155222() {
    super(3, "1,0 1,1 2,0 3,0");
  }
}
