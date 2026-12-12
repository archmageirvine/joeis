package irvine.oeis.a286;

import irvine.oeis.FixedStepDiagonalWalk;

/**
 * A286918 Total number of nodes summed over all lattice paths from (0,0) to (n,n) using steps {(k,0), (0,k) | 0&lt;k&lt;=4} which never go above the diagonal x=y.
 * @author Gregory Morse
 */
public class A286918 extends FixedStepDiagonalWalk {

  /** Construct the sequence. */
  public A286918() {
    super(true, true, new int[] {1, 0}, new int[] {0, 1}, new int[] {2, 0}, new int[] {0, 2}, new int[] {3, 0}, new int[] {0, 3}, new int[] {4, 0}, new int[] {0, 4});
  }
}
