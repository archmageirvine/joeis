package irvine.oeis.a155;

import irvine.oeis.NonTouchingPolyhexSequence;

/**
 * A155238 Number of ways to place zero or more nonadjacent 1,0 1,1 2,0 3,0 4,1 polyhexes in any orientation on a planar n X n X n triangular grid.
 * planar n X n X n triangular grid.
 * @author Gregory Morse
 */
public class A155238 extends NonTouchingPolyhexSequence {

  /** Construct the sequence. */
  public A155238() {
    super(3, "1,0 1,1 2,0 3,0 4,1");
  }
}
