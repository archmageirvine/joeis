package irvine.oeis.a224;

import irvine.oeis.FixedStepDiagonalWalk;

/**
 * A224776 Number of lattice paths from (0,0) to (n,n) that do not go below the x-axis or above the diagonal x=y and consist of steps D=(1,-1), H=(1,0) and S=(0,1).
 * @author Gregory Morse
 */
public class A224776 extends FixedStepDiagonalWalk {

  /** Construct the sequence. */
  public A224776() {
    super(true, false, new int[] {1, -1}, new int[] {1, 0}, new int[] {0, 1});
  }
}
