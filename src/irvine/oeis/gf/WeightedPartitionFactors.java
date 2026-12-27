package irvine.oeis.gf;

import java.util.Arrays;
import java.util.function.BiFunction;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Coefficients of a product of series in x^k, with a weight for each multiplicity.
 * @author Gregory Morse
 */
public class WeightedPartitionFactors extends Sequence0 {

  private final boolean mExponential;
  private final BiFunction<Integer, Integer, Z> mWeight;
  private Z[] mCoeffs = {Z.ONE};
  private int mN = -1;

  /**
   * Construct the product. Each factor has constant term 1.
   * @param exponential use exponential generating functions
   * @param weight coefficient for part size k and multiplicity r, scaled by (kr)! in exponential mode
   */
  protected WeightedPartitionFactors(final boolean exponential, final BiFunction<Integer, Integer, Z> weight) {
    mExponential = exponential;
    mWeight = weight;
  }

  private void expand(final int n) {
    mCoeffs = new Z[n + 1];
    Arrays.fill(mCoeffs, Z.ZERO);
    mCoeffs[0] = Z.ONE;
    for (int k = 1; k <= n; ++k) {
      final Z[] previous = mCoeffs.clone();
      for (int j = k; j <= n; j += k) {
        Z w = mWeight.apply(k, j / k);
        if (!w.isZero()) {
          for (int i = j; i <= n; ++i) {
            if (mExponential && i > j) {
              // Update the binomial factor C(i,j).
              w = w.multiply(i).divide(i - j);
            }
            mCoeffs[i] = mCoeffs[i].add(previous[i - j].multiply(w));
          }
        }
      }
    }
  }

  @Override
  public Z next() {
    if (++mN == mCoeffs.length) {
      expand(2 * mN - 1);
    }
    return mCoeffs[mN];
  }
}
