package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155230 Number of ways to place zero or more nonadjacent 1,0 2,0 2,1 2,2 3,0 polyhexes in any orientation on a planar nXnXn triangular grid.
 * planar nXnXn triangular grid.
 * @author Gregory Morse
 */
public class A155230 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155230() {
    super(3, "1,0 2,0 2,1 2,2 3,0");
  }
}
