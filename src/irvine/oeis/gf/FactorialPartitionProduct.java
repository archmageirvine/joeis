package irvine.oeis.gf;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Partition generating function weighted by factorials of part multiplicities.
 * @author Gregory Morse
 */
public class FactorialPartitionProduct extends Sequence0 {

  private final Z[] mWeights;
  private final List<Z> mLocal = new ArrayList<>();
  private final List<Z> mLog = new ArrayList<>();
  private final List<Z> mTerms = new ArrayList<>();
  private int mN = -1;

  /**
   * Construct the weighted product.
   * @param cap maximum multiplicity of each part
   * @param alternating whether odd multiplicities have negative weight
   */
  public FactorialPartitionProduct(final int cap, final boolean alternating) {
    mWeights = new Z[cap + 1];
    for (int k = 0; k <= cap; ++k) {
      final Z value = Functions.FACTORIAL.z(k);
      mWeights[k] = alternating && (k & 1) == 1 ? value.negate() : value;
    }
    mLocal.add(Z.ZERO);
    mLog.add(Z.ZERO);
    mTerms.add(Z.ONE);
  }

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    // Let P be the local factor. First extend x P'(x) / P(x).
    Z local = mN < mWeights.length ? mWeights[mN].multiply(mN) : Z.ZERO;
    for (int k = 1; k < Math.min(mN, mWeights.length); ++k) {
      local = local.subtract(mWeights[k].multiply(mLocal.get(mN - k)));
    }
    mLocal.add(local);
    // Its substituted copies give the logarithmic derivative of the product.
    Z log = Z.ZERO;
    for (int k = 1; k <= mN / k; ++k) {
      if (mN % k == 0) {
        final int d = mN / k;
        log = log.add(mLocal.get(d).multiply(k));
        if (d != k) {
          log = log.add(mLocal.get(k).multiply(d));
        }
      }
    }
    mLog.add(log);
    Z total = Z.ZERO;
    for (int k = 1; k <= mN; ++k) {
      total = total.add(mLog.get(k).multiply(mTerms.get(mN - k)));
    }
    final Z term = total.divide(mN);
    mTerms.add(term);
    return term;
  }
}
