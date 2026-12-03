package irvine.oeis.a302;

import irvine.oeis.transform.AffineSubsequence;

/**
 * A302243 Total weight of the n-th twice-odd-factored multiset partition.
 * @author Gregory Morse
 */
public class A302243 extends AffineSubsequence {

  /** Construct the sequence. */
  public A302243() {
    super(0, new A302242(), 2, 1);
  }
}
