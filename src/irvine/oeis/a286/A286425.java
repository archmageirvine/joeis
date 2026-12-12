package irvine.oeis.a286;

import irvine.oeis.FixedStepDiagonalWalk;

/**
 * A286425 Total number of nodes summed over all lattice paths from (0,0) to (n,n) that do not go below the x-axis or above the diagonal x=y and consist of steps U=(1,1), D=(1,-1) and S=(0,1).
 * @author Gregory Morse
 */
public class A286425 extends FixedStepDiagonalWalk {

  /** Construct the sequence. */
  public A286425() {
    super(true, true, new int[] {1, 1}, new int[] {1, -1}, new int[] {0, 1});
  }
}
