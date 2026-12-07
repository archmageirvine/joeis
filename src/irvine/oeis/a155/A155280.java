package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155280 Number of ways to place zero or more nonadjacent 1,1 2,1 3,1 4,0 4,1 5,2 polyhexes in any orientation on a planar nXnXn triangular grid.
 * a planar nXnXn triangular grid.
 * @author Gregory Morse
 */
public class A155280 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155280() {
    super(5, "1,1 2,1 3,1 4,0 4,1 5,2");
  }
}
