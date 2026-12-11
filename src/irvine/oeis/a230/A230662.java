package irvine.oeis.a230;

import irvine.oeis.FixedStepDiagonalWalk;

/**
 * A230662 Number of lattice paths from (0,0) to (n,n) that do not go below the x-axis or above the diagonal x=y and consist of steps u=(1,1), U=(1,2), d=(1,-1), D=(1,-2) and H=(1,0).
 * @author Gregory Morse
 */
public class A230662 extends FixedStepDiagonalWalk {

  /** Construct the sequence. */
  public A230662() {
    super(true, false, new int[] {1, 1}, new int[] {1, 2}, new int[] {1, -1}, new int[] {1, -2}, new int[] {1, 0});
  }
}
