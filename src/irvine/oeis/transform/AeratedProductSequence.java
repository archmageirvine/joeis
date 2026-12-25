package irvine.oeis.transform;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence0;

/**
 * Coefficients of the product of all positive integral aerations of a series.
 * @author Gregory Morse
 */
public class AeratedProductSequence extends Sequence0 {
  private final Sequence mSource;
  private final List<Z> mTerms = new ArrayList<>();
  private final List<Z> mLog = new ArrayList<>(List.of(Z.ZERO));
  private final List<Z> mProductLog = new ArrayList<>(List.of(Z.ZERO));
  private final List<Z> mProduct = new ArrayList<>();

  /**
   * Construct the transform of a series with constant term one.
   * @param source input series
   */
  protected AeratedProductSequence(final Sequence source) {
    mSource = source;
  }

  @Override
  public Z next() {
    final int n = mProduct.size();
    mTerms.add(mSource.next());
    if (n == 0) {
      if (!Z.ONE.equals(mTerms.get(0))) {
        throw new IllegalArgumentException("Expected a unit series");
      }
      mProduct.add(Z.ONE);
      return Z.ONE;
    }
    // Compute the logarithmic derivative of the source.
    Z log = mTerms.get(n).multiply(n);
    for (int j = 1; j < n; ++j) {
      log = log.subtract(mLog.get(j).multiply(mTerms.get(n - j)));
    }
    mLog.add(log);
    Z all = Z.ZERO;
    for (int d = 1; d <= n; ++d) {
      if (n % d == 0) {
        all = all.add(mLog.get(n / d).multiply(d));
      }
    }
    mProductLog.add(all);
    Z weighted = Z.ZERO;
    for (int j = 1; j <= n; ++j) {
      weighted = weighted.add(mProductLog.get(j).multiply(mProduct.get(n - j)));
    }
    final Z value = weighted.divide(n);
    mProduct.add(value);
    return value;
  }
}
