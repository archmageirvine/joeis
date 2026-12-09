package irvine.oeis.a116;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A116673 Row sums of triangle A116672, in which the binomial transform of the n-th row lists the Euler transform of the n-th sequence in A007318 (Pascal's Triangle).
 * of the n-th sequence in A007318 (Pascal's Triangle).
 * @author Gregory Morse
 */
public class A116673 extends Sequence1 {

  /** Construct the sequence. */
  public A116673() {
    super();
  }

  private Z[] mSums = {};
  private int mN = 0;

  private Z[] sums(final int limit) {
    final Z[] sum = new Z[limit + 1];
    for (int n = 0; n <= limit; ++n) {
      sum[n] = (n & 1) == 0 ? Z.ZERO : Z.ONE;
    }
    // A116672 takes inverse binomial transforms across rows of Euler coefficients.
    // Accumulate each Euler column's contribution to all row sums before discarding it.
    for (int k = 1; k < limit; ++k) {
      final Z[] logarithmicDerivative = new Z[limit + 1];
      Arrays.fill(logarithmicDerivative, Z.ZERO);
      Z binomial = Z.ONE;
      for (int d = 1; d <= limit; ++d) {
        final Z term = binomial.multiply(d);
        for (int j = d; j <= limit; j += d) {
          logarithmicDerivative[j] = logarithmicDerivative[j].add(term);
        }
        binomial = binomial.multiply(d + k - 1L).divide(d);
      }
      final Z[] column = new Z[limit + 1];
      column[0] = Z.ONE;
      Z weight = Z.ONE;
      Z choose = Z.ONE;
      for (int n = 1; n <= limit; ++n) {
        Z value = Z.ZERO;
        for (int j = 1; j <= n; ++j) {
          value = value.add(logarithmicDerivative[j].multiply(column[n - j]));
        }
        column[n] = value.divide(n);
        if (n > k) {
          sum[n] = sum[n].add(weight.multiply(column[n]));
          // weight for row n is Sum_{j=k..n-1} (-1)^(j-k) * binomial(j,k).
          choose = choose.multiply(n).divide(n - k);
          weight = weight.signedAdd(((n - k) & 1) == 0, choose);
        }
      }
    }
    return sum;
  }

  @Override
  public Z next() {
    if (++mN >= mSums.length) {
      mSums = sums(Math.max(16, 2 * (mSums.length - 1)));
    }
    return mSums[mN];
  }
}
