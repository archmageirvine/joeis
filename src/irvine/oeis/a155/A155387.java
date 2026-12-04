package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155387 Number of ways to place zero or more nonadjacent 1,0 1,1 2,0 3,0 4,0 5,0 6,0 7,1 polyhexes in any orientation on a planar nXnXn triangular grid.
 * orientation on a planar nXnXn triangular grid.
 * @author Gregory Morse
 */
public class A155387 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155387() {
    super(6, "1,0 1,1 2,0 3,0 4,0 5,0 6,0 7,1");
  }
}
