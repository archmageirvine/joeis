package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155247 Number of ways to place zero or more nonadjacent 0,0 1,0 2,1 3,2 4,2 polyhexes in any orientation on a planar nXnXn triangular grid.
 * planar nXnXn triangular grid.
 * @author Gregory Morse
 */
public class A155247 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155247() {
    super(4, "0,0 1,0 2,1 3,2 4,2");
  }
}
