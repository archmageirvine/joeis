package irvine.oeis.a260;

import irvine.oeis.recur.AdjacentDegreeTrees;

/**
 * A260403 Number of unlabeled rooted trees with n nodes where the outdegrees (branching factors) of adjacent nodes differ by at most one.
 * @author Gregory Morse
 */
public class A260403 extends AdjacentDegreeTrees {
  /** Construct the sequence. */
  public A260403() {
    super(false);
  }
}
