package irvine.oeis.a334;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.WordRunCounts;

/**
 * A334833 Total length squared of longest runs of 1's in all bitstrings of length n.
 * @author Gregory Morse
 */
public class A334833 extends AbstractSequence {

  private final WordRunCounts mCounts = new WordRunCounts(2);
  private int mN = 0;

  /** Construct the sequence. */
  public A334833() {
    super(1);
  }

  @Override
  public Z next() {
    ++mN;
    Z sum = Z.ZERO;
    for (int k = 1; k <= mN; ++k) {
      sum = sum.add(mCounts.power(mN).subtract(mCounts.longestAtMost(mN, k - 1)).multiply(2L * k - 1));
    }
    return sum;
  }
}
