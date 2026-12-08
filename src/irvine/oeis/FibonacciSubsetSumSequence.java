package irvine.oeis;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;

/**
 * Subset sums of a Fibonacci sequence with two specified positive seeds.
 * @author Gregory Morse
 */
public class FibonacciSubsetSumSequence extends Sequence0 {

  private final List<Z> mCounts = new ArrayList<>();
  private Z mPart;
  private Z mNextPart;
  private int mN = -1;

  /**
   * Construct the sequence.
   * @param a first seed
   * @param b second seed
   */
  protected FibonacciSubsetSumSequence(final int a, final int b) {
    mCounts.add(Z.ONE);
    include(a);
    include(b);
    mPart = Z.valueOf(a).add(b);
    mNextPart = mPart.add(b);
  }

  private void include(final int shift) {
    final int size = mCounts.size();
    for (int k = 0; k < shift; ++k) {
      mCounts.add(Z.ZERO);
    }
    // Multiply by 1+x^shift in place, reading old coefficients first.
    for (int k = size - 1; k >= 0; --k) {
      mCounts.set(k + shift, mCounts.get(k + shift).add(mCounts.get(k)));
    }
  }

  @Override
  public Z next() {
    ++mN;
    while (mPart.compareTo(Z.valueOf(mN)) <= 0) {
      include(mPart.intValueExact());
      final Z next = mPart.add(mNextPart);
      mPart = mNextPart;
      mNextPart = next;
    }
    return mN < mCounts.size() ? mCounts.get(mN) : Z.ZERO;
  }
}
