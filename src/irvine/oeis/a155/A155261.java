package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155261 Number of ways to place zero or more nonadjacent 1,0 1,1 2,0 2,1 3,0 4,1 polyhexes in any orientation on a planar nXnXn triangular grid.
 * a planar nXnXn triangular grid.
 * @author Gregory Morse
 */
public class A155261 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155261() {
    super(3, "1,0 1,1 2,0 2,1 3,0 4,1");
  }
}
