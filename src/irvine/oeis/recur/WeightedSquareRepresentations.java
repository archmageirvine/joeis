package irvine.oeis.recur;

import irvine.math.MemoryFunctionInt2;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Representations as signed squares with weights given by fixed powers of positive integers.
 * @author Gregory Morse
 */
public class WeightedSquareRepresentations extends Sequence0 {

  private final int mPower;
  private int mN = -1;
  private int mK = 0;
  private final MemoryFunctionInt2<Z> mCount = new MemoryFunctionInt2<>() {
    @Override
    protected Z compute(final int n, final int k) {
      if (n == 0) {
        return Z.ONE;
      }
      if (k == 0) {
        return Z.ZERO;
      }
      final long w = Z.valueOf(k).pow(mPower).longValueExact();
      Z count = get(n, k - 1);
      for (long j = 1; w * j * j <= n; ++j) {
        count = count.add(get(n - (int) (w * j * j), k - 1).multiply2());
      }
      return count;
    }
  };

  /**
   * Construct the sequence.
   * @param power exponent of the weights
   */
  protected WeightedSquareRepresentations(final int power) {
    mPower = power;
  }

  @Override
  public Z next() {
    ++mN;
    if (Z.valueOf(mK + 1).pow(mPower).compareTo(mN) <= 0) {
      ++mK;
    }
    return mCount.get(mN, mK);
  }
}
