package irvine.oeis.a329;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A329738 Number of compositions of n whose run-lengths are all equal.
 * @author Gregory Morse
 */
public class A329738 extends Sequence0 {

  private final List<Z> mCounts = new ArrayList<>();
  private final List<Long> mCoefficients = new ArrayList<>();

  @Override
  public Z next() {
    final int n = mCounts.size();
    if (n == 0) {
      mCounts.add(Z.ONE);
      mCoefficients.add(0L);
      return Z.ONE;
    }
    // The Carlitz composition series is 1/(1-sum_{j>=1} x^j/(1+x^j)).
    // The coefficient of x^n in the sum counts odd quotient divisors
    // positively and even quotient divisors negatively.
    final int twos = Integer.numberOfTrailingZeros(n);
    mCoefficients.add((1L - twos) * Functions.SIGMA0.l(n >>> twos));
    Z count = Z.ZERO;
    for (int j = 1; j <= n; ++j) {
      final long coefficient = mCoefficients.get(j);
      if (coefficient != 0) {
        count = count.add(mCounts.get(n - j).multiply(coefficient));
      }
    }
    mCounts.add(count);
    Z result = count;
    for (int j = 1; j <= n / 2; ++j) {
      if (n % j == 0) {
        result = result.add(mCounts.get(j));
      }
    }
    return result;
  }
}
