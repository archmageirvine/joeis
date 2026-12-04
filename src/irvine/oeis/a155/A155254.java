package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155254 Number of ways to place zero or more nonadjacent 1,0 2,0 2,1 2,2 3,0 4,0 polyhexes in any orientation on a planar nXnXn triangular grid.
 * a planar nXnXn triangular grid.
 * @author Gregory Morse
 */
public class A155254 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155254() {
    super(4, "1,0 2,0 2,1 2,2 3,0 4,0");
  }
}
