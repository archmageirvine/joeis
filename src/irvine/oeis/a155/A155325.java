package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155325 Number of ways to place zero or more nonadjacent 1,1 2,1 3,0 3,1 3,2 4,1 5,1 polyhexes in any orientation on a planar n X n X n triangular grid.
 * on a planar n X n X n triangular grid.
 * @author Gregory Morse
 */
public class A155325 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155325() {
    super(5, "1,1 2,1 3,0 3,1 3,2 4,1 5,1");
  }
}
