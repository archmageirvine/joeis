package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155353 Number of ways to place zero or more nonadjacent 2,1 2,2 3,0 3,1 3,3 4,2 4,3 polyhexes in any orientation on a planar nXnXn triangular grid.
 * on a planar nXnXn triangular grid.
 * @author Gregory Morse
 */
public class A155353 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155353() {
    super(4, "2,1 2,2 3,0 3,1 3,3 4,2 4,3");
  }
}
