package irvine.oeis.a209;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.WordRunCounts;

/**
 * A209241 3^n times the expected value of the longest run of 0's in all length n words on {0,1,2}.
 * @author Gregory Morse
 */
public class A209241 extends AbstractSequence {

  private final WordRunCounts mCounts = new WordRunCounts(3);
  private int mN = -1;

  /** Construct the sequence. */
  public A209241() {
    super(0);
  }

  @Override
  public Z next() {
    ++mN;
    Z sum = Z.ZERO;
    for (int k = 1; k <= mN; ++k) {
      sum = sum.add(mCounts.power(mN).subtract(mCounts.longestAtMost(mN, k - 1)));
    }
    return sum;
  }
}
