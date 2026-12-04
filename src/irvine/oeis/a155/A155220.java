package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155220 Number of ways to place zero or more nonadjacent 1,0 1,1 2,1 2,2 polyhexes in any orientation on a planar nXnXn triangular grid.
 * nXnXn triangular grid.
 * @author Gregory Morse
 */
public class A155220 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155220() {
    super(2, "1,0 1,1 2,1 2,2");
  }
}
