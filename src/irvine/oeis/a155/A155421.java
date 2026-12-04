package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155421 Number of ways to place zero or more nonadjacent 0,0 1,0 2,1 3,1 4,2 4,3 5,4 5,5 polyhexes in any orientation on a planar nXnXn triangular grid.
 * orientation on a planar nXnXn triangular grid.
 * @author Gregory Morse
 */
public class A155421 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155421() {
    super(5, "0,0 1,0 2,1 3,1 4,2 4,3 5,4 5,5");
  }
}
