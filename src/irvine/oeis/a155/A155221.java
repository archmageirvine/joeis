package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155221 Number of ways to place zero or more nonadjacent 1,1 2,0 2,1 2,2 polyhexes in any orientation on a planar nXnXn triangular grid.
 * nXnXn triangular grid.
 * @author Gregory Morse
 */
public class A155221 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155221() {
    super(2, "1,1 2,0 2,1 2,2");
  }
}
