package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155424 Number of ways to place zero or more nonadjacent 1,1 2,0 2,1 3,2 4,3 4,4 5,3 5,4 polyhexes in any orientation on a planar nXnXn triangular grid.
 * orientation on a planar nXnXn triangular grid.
 * @author Gregory Morse
 */
public class A155424 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155424() {
    super(5, "1,1 2,0 2,1 3,2 4,3 4,4 5,3 5,4");
  }
}
