package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155223 Number of ways to place zero or more nonadjacent 0,0 1,0 2,0 3,0 polyhexes in any orientation on a planar nXnXn triangular grid.
 * nXnXn triangular grid.
 * @author Gregory Morse
 */
public class A155223 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155223() {
    super(3, "0,0 1,0 2,0 3,0");
  }
}
