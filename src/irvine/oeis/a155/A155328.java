package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155328 Number of ways to place zero or more nonadjacent 0,0 1,0 2,0 3,0 3,1 4,0 5,0 polyhexes in any orientation on a planar nXnXn triangular grid.
 * on a planar nXnXn triangular grid.
 * @author Gregory Morse
 */
public class A155328 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155328() {
    super(5, "0,0 1,0 2,0 3,0 3,1 4,0 5,0");
  }
}
