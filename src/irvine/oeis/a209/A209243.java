package irvine.oeis.a209;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.WordRunCounts;

/**
 * A209243 3^n times the expected value of the shortest run of 0's in a length n word on alphabet {0,1,2}.
 * @author Gregory Morse
 */
public class A209243 extends AbstractSequence {

  private final WordRunCounts mCounts = new WordRunCounts(3);
  private int mN = -1;

  /** Construct the sequence. */
  public A209243() {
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
