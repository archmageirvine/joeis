package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155302 Number of ways to place zero or more nonadjacent 1,1 2,0 2,1 3,2 3,3 4,2 polyhexes in any orientation on a planar nXnXn triangular grid.
 * a planar nXnXn triangular grid.
 * @author Gregory Morse
 */
public class A155302 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155302() {
    super(4, "1,1 2,0 2,1 3,2 3,3 4,2");
  }
}
