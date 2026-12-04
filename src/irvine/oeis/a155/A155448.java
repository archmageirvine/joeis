package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155448 Number of ways to place zero or more nonadjacent 2,0 3,1 4,2 4,3 4,4 5,2 6,2 7,2 polyhexes in any orientation on a planar nXnXn triangular grid.
 * orientation on a planar nXnXn triangular grid.
 * @author Gregory Morse
 */
public class A155448 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155448() {
    super(7, "2,0 3,1 4,2 4,3 4,4 5,2 6,2 7,2");
  }
}
