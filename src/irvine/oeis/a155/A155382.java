package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155382 Number of ways to place zero or more nonadjacent 0,0 1,0 2,0 2,1 3,2 4,2 4,3 4,4 polyhexes in any orientation on a planar nXnXn triangular grid.
 * orientation on a planar nXnXn triangular grid.
 * @author Gregory Morse
 */
public class A155382 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155382() {
    super(4, "0,0 1,0 2,0 2,1 3,2 4,2 4,3 4,4");
  }
}
