package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155386 Number of ways to place zero or more nonadjacent 0,0 1,0 2,0 3,0 4,0 5,0 6,0 7,0 polyhexes in any orientation on a planar nXnXn triangular grid.
 * orientation on a planar nXnXn triangular grid.
 * @author Gregory Morse
 */
public class A155386 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155386() {
    super(7, "0,0 1,0 2,0 3,0 4,0 5,0 6,0 7,0");
  }
}
