package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155331 Number of ways to place zero or more nonadjacent 1,0 1,1 2,0 3,0 4,0 5,0 6,1 polyhexes in any orientation on a planar nXnXn triangular grid.
 * on a planar nXnXn triangular grid.
 * @author Gregory Morse
 */
public class A155331 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155331() {
    super(5, "1,0 1,1 2,0 3,0 4,0 5,0 6,1");
  }
}
