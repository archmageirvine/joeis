package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155357 Number of ways to place zero or more nonadjacent 1,0 1,1 2,0 2,1 3,0 3,1 4,0 4,1 polyhexes in any orientation on a planar nXnXn triangular grid.
 * orientation on a planar nXnXn triangular grid.
 * @author Gregory Morse
 */
public class A155357 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155357() {
    super(4, "1,0 1,1 2,0 2,1 3,0 3,1 4,0 4,1");
  }
}
