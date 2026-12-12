package irvine.oeis.a175;

import irvine.oeis.FixedStepDiagonalWalk;

/**
 * A175937 Number of lattice paths from (0,0) to (n,n) using steps S={(k,0),(0,k),(r,r)|0&lt;k&lt;=4,0&lt;r&lt;=2} which never go above the line y=x.
 * @author Gregory Morse
 */
public class A175937 extends FixedStepDiagonalWalk {

  /** Construct the sequence. */
  public A175937() {
    super(true, false, new int[] {1, 0}, new int[] {0, 1}, new int[] {2, 0}, new int[] {0, 2}, new int[] {3, 0}, new int[] {0, 3}, new int[] {4, 0}, new int[] {0, 4}, new int[] {1, 1}, new int[] {2, 2});
  }
}
