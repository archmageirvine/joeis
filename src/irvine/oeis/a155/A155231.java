package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155231 Number of ways to place zero or more nonadjacent 1,1 2,1 2,2 3,0 3,1 polyhexes in any orientation on a planar nXnXn triangular grid.
 * planar nXnXn triangular grid.
 * @author Gregory Morse
 */
public class A155231 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155231() {
    super(3, "1,1 2,1 2,2 3,0 3,1");
  }
}
