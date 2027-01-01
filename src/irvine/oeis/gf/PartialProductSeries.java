package irvine.oeis.gf;

import java.util.ArrayList;
import java.util.List;

import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Coefficients of the sum of x^k times the first k factors of a product, including the empty product.
 * @author Gregory Morse
 */
public abstract class PartialProductSeries extends Sequence0 {

  protected static final SeriesRing<Z> RING = SeriesRing.SZ;
  private final List<Series<Z>> mProducts = new ArrayList<>();

  /** Return factor k, numbered from one. */
  protected abstract Series<Z> factor(int k);

  @Override
  public Z next() {
    final int n = mProducts.size();
    mProducts.add(n == 0 ? RING.one() : RING.multiply(mProducts.get(n - 1), factor(n)));
    Z sum = Z.ZERO;
    for (int k = 0; k <= n; ++k) {
      sum = sum.add(mProducts.get(k).coeff(n - k));
    }
    return sum;
  }
}
