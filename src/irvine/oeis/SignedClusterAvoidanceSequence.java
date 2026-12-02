package irvine.oeis;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;

/**
 * Reciprocate the exponential series for signed chains or clusters.
 * @author Gregory Morse
 */
public abstract class SignedClusterAvoidanceSequence extends Sequence0 {

  private final List<Z> mCounts = new ArrayList<>();
  private final List<Z> mWeights = new ArrayList<>();

  /**
   * Return the signed sum of the nonsingleton chains or marked clusters.
   * @param n number of labels
   * @return the signed sum
   */
  protected abstract Z signedWeight(int n);

  /**
   * Return an earlier signed weight, with weight 1 for a singleton.
   * @param n number of labels
   * @return the signed weight
   */
  protected final Z weight(final int n) {
    return mWeights.get(n);
  }

  @Override
  public Z next() {
    final int n = mCounts.size();
    mWeights.add(n == 0 ? Z.ZERO : n == 1 ? Z.ONE : signedWeight(n));
    Z count = n == 0 ? Z.ONE : Z.ZERO;
    Z binomial = Z.ONE;
    for (int k = 1; k <= n; ++k) {
      binomial = binomial.multiply(n - k + 1).divide(k);
      final Z weight = mWeights.get(k);
      if (!weight.isZero()) {
        count = count.add(binomial.multiply(weight).multiply(mCounts.get(n - k)));
      }
    }
    mCounts.add(count);
    return count;
  }
}
