package irvine.oeis.triangle;

import java.util.HashSet;
import java.util.Set;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.a006.A006842;

/**
 * Exact statistics of the rows of the Farey array.
 * @author Gregory Morse
 */
public class FareyRowStatistics extends A006842 {
  private final int mMode;
  private long mOrder = 0;
  private Z mLcm = Z.ONE;

  /**
   * Choose the row statistic.
   * @param mode statistic selector
   */
  protected FareyRowStatistics(final int mode) {
    mMode = mode;
  }

  @Override
  public Z next() {
    step();
    ++mOrder;
    final int size = mTerms.size();
    switch (mMode) {
      case 0:
        return Functions.FACTORIAL.z(mOrder).multiply(size).divide2();
      case 1:
        mLcm = mLcm.multiply(mOrder).divide(mLcm.gcd(Z.valueOf(mOrder)));
        return mLcm.multiply(size).divide2();
      case 2:
        Z weightedRank = Z.ZERO;
        for (int k = 1; k < size; ++k) {
          final Q q = mTerms.get(k);
          if (Z.ONE.equals(q.num())) {
            weightedRank = weightedRank.add(Functions.PHI.z(q.den()).multiply(k + 1L));
          }
        }
        return weightedRank;
      case 3:
        final Set<Z> products = new HashSet<>();
        for (int k = 1; k < size; ++k) {
          products.add(mTerms.get(k - 1).den().multiply(mTerms.get(k).den()));
        }
        return Z.valueOf(products.size());
      default:
        final Z gaps = Z.valueOf(size - 1L);
        long count = 0;
        for (int k = 0; k < size; ++k) {
          final Q q = mTerms.get(k);
          if (mMode == 4 ? gaps.mod(q.den()).isZero() : gaps.multiply(q.num()).equals(q.den().multiply(k))) {
            ++count;
          }
        }
        return Z.valueOf(count);
    }
  }
}
