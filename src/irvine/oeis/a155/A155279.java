package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155279 Number of ways to place zero or more nonadjacent 1,0 1,1 2,0 3,0 4,0 5,1 polyhexes in any orientation on a planar nXnXn triangular grid.
 * a planar nXnXn triangular grid.
 * @author Gregory Morse
 */
public class A155279 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155279() {
    super(4, "1,0 1,1 2,0 3,0 4,0 5,1");
  }
}
