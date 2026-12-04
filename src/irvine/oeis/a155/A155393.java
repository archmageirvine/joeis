package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155393 Number of ways to place zero or more nonadjacent 1,0 1,1 2,1 3,1 4,2 4,3 4,4 5,4 polyhexes in any orientation on a planar nXnXn triangular grid.
 * orientation on a planar nXnXn triangular grid.
 * @author Gregory Morse
 */
public class A155393 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155393() {
    super(5, "1,0 1,1 2,1 3,1 4,2 4,3 4,4 5,4");
  }
}
