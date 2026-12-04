package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155354 Number of ways to place zero or more nonadjacent 2,0 3,1 4,2 4,3 4,4 5,2 6,2 polyhexes in any orientation on a planar nXnXn triangular grid.
 * on a planar nXnXn triangular grid.
 * @author Gregory Morse
 */
public class A155354 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155354() {
    super(6, "2,0 3,1 4,2 4,3 4,4 5,2 6,2");
  }
}
