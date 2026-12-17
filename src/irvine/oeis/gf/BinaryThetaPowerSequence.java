package irvine.oeis.gf;

import java.util.ArrayList;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence0;

/**
 * Powers of theta_3(q) theta_3(q^d) + theta_2(q) theta_2(q^d).
 * @author Gregory Morse
 */
public abstract class BinaryThetaPowerSequence extends Sequence0 implements DirectSequence {

  private final int mD;
  private final int mStep;
  private final ArrayList<Z> mTerms = new ArrayList<>();
  private final ArrayList<Integer> mSupport = new ArrayList<>();
  private final ArrayList<Long> mCounts = new ArrayList<>();
  private int mN = -1;

  /**
   * Construct the series.
   * @param d multiplier in the second theta function
   */
  protected BinaryThetaPowerSequence(final int d) {
    mD = d;
    mStep = (d & 1) == 0 ? 1 : (d & 3) == 1 ? 2 : 4;
    mTerms.add(Z.ONE);
  }

  /**
   * Return the exponent of the series.
   * @return exponent
   */
  protected abstract int power();

  // In powers of q^(1/4), count x^2 + d*y^2 with x and y of the same parity.
  private long count(final int n) {
    final long target = (long) n * mStep;
    long count = 0;
    for (long y = 0; mD * y * y <= target; ++y) {
      final long r = target - mD * y * y;
      final long x = (long) Math.sqrt(r);
      if (x * x == r && ((x ^ y) & 1) == 0) {
        count += (x == 0 || y == 0) ? 2 : 4;
      }
    }
    return count;
  }

  @Override
  public Z a(final long n) {
    final int index = Math.toIntExact(n);
    if (index == 0) {
      return Z.ONE;
    }
    final int p = power();
    if (p == 1) {
      return Z.valueOf(count(index));
    }
    // For B = F^p use F B' = p F' B, skipping zero coefficients of F.
    while (mTerms.size() <= index) {
      final int k = mTerms.size();
      final long c = count(k);
      if (c != 0) {
        mSupport.add(k);
        mCounts.add(c);
      }
      Z sum = Z.ZERO;
      for (int i = 0; i < mSupport.size(); ++i) {
        final int j = mSupport.get(i);
        sum = sum.add(mTerms.get(k - j).multiply((p + 1L) * j - k).multiply(mCounts.get(i)));
      }
      mTerms.add(sum.divide(k));
    }
    return mTerms.get(index);
  }

  @Override
  public Z a(final Z n) {
    return a(n.longValueExact());
  }

  @Override
  public Z next() {
    return a(++mN);
  }
}
