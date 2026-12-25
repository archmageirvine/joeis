package irvine.oeis.base;

import java.util.ArrayList;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * Sums of the maximum heights of Dyck paths, optionally counting each path once more.
 * @author Gregory Morse
 */
public class DyckPathHeightSum extends AbstractSequence {

  private final ArrayList<Z> mDivisors = new ArrayList<>();
  private final boolean mIncludePaths;
  private int mN;

  /**
   * Choose the offset and whether to add the number of paths.
   * @param offset first index
   * @param includePaths add the corresponding Catalan number
   */
  protected DyckPathHeightSum(final int offset, final boolean includePaths) {
    super(offset);
    mN = offset - 1;
    mIncludePaths = includePaths;
    mDivisors.add(Z.ZERO);
  }

  private Z tau(final int k) {
    return k > 0 ? mDivisors.get(k) : Z.ZERO;
  }

  @Override
  public Z next() {
    final int n = ++mN;
    while (mDivisors.size() <= n + 1) {
      mDivisors.add(Functions.SIGMA0.z(mDivisors.size()));
    }
    Z total = Z.ZERO;
    Z binomial = Z.ONE;
    // Collect the three reflection-principle binomial coefficients by their lower index.
    for (int j = 0; j <= n; ++j) {
      final int k = n + 1 - j;
      total = total.add(binomial.multiply(tau(k).subtract(tau(k - 1).multiply2()).add(tau(k - 2))));
      binomial = binomial.multiply(2L * n - j).divide(j + 1);
    }
    return mIncludePaths ? total : total.subtract(Functions.CATALAN.z(n));
  }
}
