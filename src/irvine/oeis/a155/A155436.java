package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155436 Number of ways to place zero or more nonadjacent 2,0 2,1 3,0 3,2 3,3 4,1 4,2 5,1 polyhexes in any orientation on a planar nXnXn triangular grid.
 * orientation on a planar nXnXn triangular grid.
 * @author Gregory Morse
 */
public class A155436 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155436() {
    super(5, "2,0 2,1 3,0 3,2 3,3 4,1 4,2 5,1");
  }
}
