package irvine.oeis.gf;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * Sums of weighted partition products shifted by triangular numbers.
 * @author Gregory Morse
 */
public class WeightedPartitionProductSum extends AbstractSequence {

  private final boolean mReverse;
  private final boolean mMultiplicity;
  private final boolean mFactorial;
  private final List<List<Z>> mProducts = new ArrayList<>();
  private final List<List<Z>> mLogarithmic = new ArrayList<>();
  private int mN = -1;

  /**
   * Construct the series.
   * @param offset sequence offset
   * @param reverse whether the weight of the kth factor in product j is j-k+1 rather than k
   * @param multiplicity whether the weight is a multiplicity rather than the weight of a part
   * @param factorial whether to multiply the product with j factors by j!
   */
  protected WeightedPartitionProductSum(final int offset, final boolean reverse,
                                        final boolean multiplicity, final boolean factorial) {
    super(offset);
    mReverse = reverse;
    mMultiplicity = multiplicity;
    mFactorial = factorial;
  }

  private Z ascending(final int factors, final int degree) {
    if (factors == 0 || degree == 0) {
      return degree == 0 ? Z.ONE : Z.ZERO;
    }
    final List<Z> row = mProducts.get(factors - 1);
    while (row.size() <= degree) {
      final int n = row.size();
      Z total = ascending(factors - 1, n);
      if (mMultiplicity && factors > 1) {
        for (int j = 1; j <= n / factors; ++j) {
          total = total.add(Binomial.binomial((long) factors + j - 1, j).multiply(ascending(factors - 1, n - j * factors)));
        }
      } else if (n >= factors) {
        total = total.add(row.get(n - factors).multiply(factors));
      }
      row.add(total);
    }
    return row.get(degree);
  }

  // The coefficients of x*P'(x)/P(x) are sums over the factors of P.
  private Z logarithmicCoefficient(final int factors, final int degree) {
    Z total = Z.ZERO;
    for (int j = 1; j <= factors && j <= degree; ++j) {
      if (degree % j == 0) {
        final int weight = factors - j + 1;
        total = total.add(mMultiplicity ? Z.valueOf((long) j * weight) : Z.valueOf(weight).pow(degree / j).multiply(j));
      }
    }
    return total;
  }

  private Z descending(final int factors, final int degree) {
    final List<Z> row = mProducts.get(factors - 1);
    final List<Z> logarithmic = mLogarithmic.get(factors - 1);
    while (row.size() <= degree) {
      final int n = row.size();
      logarithmic.add(logarithmicCoefficient(factors, n));
      Z total = Z.ZERO;
      for (int j = 1; j <= n; ++j) {
        total = total.add(logarithmic.get(j).multiply(row.get(n - j)));
      }
      row.add(total.divide(n));
    }
    return row.get(degree);
  }

  @Override
  public Z next() {
    final int n = ++mN;
    Z total = n == 0 ? Z.ONE : Z.ZERO;
    for (int k = 1; (long) k * (k + 1) / 2 <= n; ++k) {
      if (mProducts.size() < k) {
        final List<Z> row = new ArrayList<>();
        row.add(Z.ONE);
        mProducts.add(row);
        if (mReverse) {
          final List<Z> logarithmic = new ArrayList<>();
          logarithmic.add(Z.ZERO);
          mLogarithmic.add(logarithmic);
        }
      }
      final int degree = n - (int) ((long) k * (k + 1) / 2);
      final Z value = mReverse ? descending(k, degree) : ascending(k, degree);
      total = total.add(mFactorial ? value.multiply(Functions.FACTORIAL.z(k)) : value);
    }
    return total;
  }
}
