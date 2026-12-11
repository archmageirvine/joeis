package irvine.oeis.a225;

import irvine.oeis.FixedStepDiagonalWalk;

/**
 * A225042 Number of lattice paths from (0,0) to (n,n) that do not go below the x-axis or above the diagonal x=y and consist of steps U=(1,1), D=(1,-1), H=(1,0) and S=(0,1).
 * @author Gregory Morse
 */
public class A225042 extends FixedStepDiagonalWalk {

  /** Construct the sequence. */
  public A225042() {
    super(true, false, new int[] {1, 1}, new int[] {1, -1}, new int[] {1, 0}, new int[] {0, 1});
  }
}
