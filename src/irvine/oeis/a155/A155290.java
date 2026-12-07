package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155290 Number of ways to place zero or more nonadjacent 1,0 1,1 2,1 3,1 4,2 5,2 polyhexes in any orientation on a planar nXnXn triangular grid.
 * a planar nXnXn triangular grid.
 * @author Gregory Morse
 */
public class A155290 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155290() {
    super(4, "1,0 1,1 2,1 3,1 4,2 5,2");
  }
}
