package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155333 Number of ways to place zero or more nonadjacent 0,0 1,0 2,0 3,0 4,1 5,2 6,3 polyhexes in any orientation on a planar nXnXn triangular grid.
 * on a planar nXnXn triangular grid.
 * @author Gregory Morse
 */
public class A155333 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155333() {
    super(6, "0,0 1,0 2,0 3,0 4,1 5,2 6,3");
  }
}
