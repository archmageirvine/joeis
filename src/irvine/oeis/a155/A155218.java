package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155218 Number of ways to place zero or more nonadjacent 1,0 1,1 2,0 polyhexes in any orientation on a planar nXnXn triangular grid.
 * nXnXn triangular grid.
 * @author Gregory Morse
 */
public class A155218 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155218() {
    super(2, "1,0 1,1 2,0");
  }
}
