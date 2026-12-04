package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155262 Number of ways to place zero or more nonadjacent 1,1 2,1 2,2 3,0 3,1 4,2 polyhexes in any orientation on a planar nXnXn triangular grid.
 * a planar nXnXn triangular grid.
 * @author Gregory Morse
 */
public class A155262 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155262() {
    super(4, "1,1 2,1 2,2 3,0 3,1 4,2");
  }
}
