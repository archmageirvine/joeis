package irvine.oeis.a192;

import irvine.oeis.FixedStepDiagonalWalk;

/**
 * A192371 Number of lattice paths from (0,0) to (n,n) using steps (1,1), (0,2), (2,0), (0,3), (3,0).
 * @author Gregory Morse
 */
public class A192371 extends FixedStepDiagonalWalk {

  /** Construct the sequence. */
  public A192371() {
    super(false, false, new int[] {1, 1}, new int[] {0, 2}, new int[] {2, 0}, new int[] {0, 3}, new int[] {3, 0});
  }
}
