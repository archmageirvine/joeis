package irvine.oeis.a333;

import irvine.math.z.Z;
import irvine.oeis.DivisorCountCache;
import irvine.oeis.Sequence1;

/**
 * Count representations as a sum of two equal-divisor-count parts.
 * @author Gregory Morse
 */
public class EqualDivisorSums extends Sequence1 {

  private final DivisorCountCache mTau = new DivisorCountCache();
  private final boolean mDistinct;
  private final boolean mComposite;
  private int mN = 0;

  /**
   * Construct the sequence.
   * @param distinct disallow equal parts
   * @param composite require composite parts
   */
  public EqualDivisorSums(final boolean distinct, final boolean composite) {
    mDistinct = distinct;
    mComposite = composite;
  }

  @Override
  public Z next() {
    final int limit = (++mN - (mDistinct ? 1 : 0)) / 2;
    long count = 0;
    for (int k = 1; k <= limit; ++k) {
      final int tau = mTau.count(k);
      if ((!mComposite || tau > 2) && mTau.count(mN - k) == tau) {
        ++count;
      }
    }
    return Z.valueOf(count);
  }
}
