package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155345 Number of ways to place zero or more nonadjacent 0,0 1,0 2,1 3,1 4,1 5,2 6,2 polyhexes in any orientation on a planar nXnXn triangular grid.
 * on a planar nXnXn triangular grid.
 * @author Gregory Morse
 */
public class A155345 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155345() {
    super(6, "0,0 1,0 2,1 3,1 4,1 5,2 6,2");
  }
}
