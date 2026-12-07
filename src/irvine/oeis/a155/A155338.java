package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155338 Number of ways to place zero or more nonadjacent 0,0 1,0 2,0 3,1 4,2 5,2 6,2 polyhexes in any orientation on a planar nXnXn triangular grid.
 * on a planar nXnXn triangular grid.
 * @author Gregory Morse
 */
public class A155338 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155338() {
    super(6, "0,0 1,0 2,0 3,1 4,2 5,2 6,2");
  }
}
