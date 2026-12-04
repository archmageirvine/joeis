package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155307 Number of ways to place zero or more nonadjacent 0,0 1,0 2,1 3,0 3,1 4,0 polyhexes in any orientation on a planar nXnXn triangular grid.
 * a planar nXnXn triangular grid.
 * @author Gregory Morse
 */
public class A155307 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155307() {
    super(4, "0,0 1,0 2,1 3,0 3,1 4,0");
  }
}
