package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155317 Number of ways to place zero or more nonadjacent 1,1 2,0 2,1 2,2 3,1 4,1 4,2 polyhexes in any orientation on a planar nXnXn triangular grid.
 * on a planar nXnXn triangular grid.
 * @author Gregory Morse
 */
public class A155317 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155317() {
    super(4, "1,1 2,0 2,1 2,2 3,1 4,1 4,2");
  }
}
