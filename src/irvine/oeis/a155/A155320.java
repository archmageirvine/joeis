package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155320 Number of ways to place zero or more nonadjacent 0,0 1,0 1,1 2,0 3,0 4,0 4,1 polyhexes in any orientation on a planar nXnXn triangular grid.
 * on a planar nXnXn triangular grid.
 * @author Gregory Morse
 */
public class A155320 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155320() {
    super(4, "0,0 1,0 1,1 2,0 3,0 4,0 4,1");
  }
}
