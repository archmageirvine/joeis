package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155426 Number of ways to place zero or more nonadjacent 0,0 1,0 2,1 3,2 4,0 4,1 4,2 5,0 polyhexes in any orientation on a planar nXnXn triangular grid.
 * orientation on a planar nXnXn triangular grid.
 * @author Gregory Morse
 */
public class A155426 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155426() {
    super(5, "0,0 1,0 2,1 3,2 4,0 4,1 4,2 5,0");
  }
}
