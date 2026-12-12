package irvine.oeis.a192;

import irvine.oeis.FixedStepDiagonalWalk;

/**
 * A192368 Number of lattice paths from (0,0) to (n,n) using steps (1,0), (2,0), (0,2), (1,1).
 * @author Gregory Morse
 */
public class A192368 extends FixedStepDiagonalWalk {

  /** Construct the sequence. */
  public A192368() {
    super(false, false, new int[] {1, 0}, new int[] {2, 0}, new int[] {0, 2}, new int[] {1, 1});
  }
}
