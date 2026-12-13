package irvine.oeis.a209;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.WordRunCounts;

/**
 * A209232 a(n) is 2^n times the expected value of the shortest run of 0's in a binary word of length n.
 * @author Gregory Morse
 */
public class A209232 extends AbstractSequence {

  private final WordRunCounts mCounts = new WordRunCounts(2);
  private int mN = -1;

  /** Construct the sequence. */
  public A209232() {
    super(0);
  }

  @Override
  public Z next() {
    ++mN;
    Z sum = Z.ZERO;
    for (int k = 1; k <= mN; ++k) {
      sum = sum.add(mCounts.shortestAtLeast(mN, k));
    }
    return sum;
  }
}
