package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155444 Number of ways to place zero or more nonadjacent 2,0 3,0 4,1 4,2 4,3 4,4 5,1 6,2 polyhexes in any orientation on a planar nXnXn triangular grid.
 * orientation on a planar nXnXn triangular grid.
 * @author Gregory Morse
 */
public class A155444 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155444() {
    super(6, "2,0 3,0 4,1 4,2 4,3 4,4 5,1 6,2");
  }
}
