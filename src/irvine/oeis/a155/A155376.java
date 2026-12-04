package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155376 Number of ways to place zero or more nonadjacent 1,1 2,0 2,1 3,1 3,2 4,1 5,1 6,1 polyhexes in any orientation on a planar nXnXn triangular grid.
 * orientation on a planar nXnXn triangular grid.
 * @author Gregory Morse
 */
public class A155376 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155376() {
    super(6, "1,1 2,0 2,1 3,1 3,2 4,1 5,1 6,1");
  }
}
