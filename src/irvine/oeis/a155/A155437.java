package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155437 Number of ways to place zero or more nonadjacent 1,0 1,1 2,0 2,2 3,1 3,2 4,1 5,1 polyhexes in any orientation on a planar nXnXn triangular grid.
 * orientation on a planar nXnXn triangular grid.
 * @author Gregory Morse
 */
public class A155437 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155437() {
    super(5, "1,0 1,1 2,0 2,2 3,1 3,2 4,1 5,1");
  }
}
