package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155313 Number of ways to place zero or more nonadjacent 1,0 1,1 2,0 2,2 3,0 3,2 polyhexes in any orientation on a planar nXnXn triangular grid.
 * a planar nXnXn triangular grid.
 * @author Gregory Morse
 */
public class A155313 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155313() {
    super(3, "1,0 1,1 2,0 2,2 3,0 3,2");
  }
}
