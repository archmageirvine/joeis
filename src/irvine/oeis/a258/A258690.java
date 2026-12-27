package irvine.oeis.a258;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A258690 Total number of longest increasing runs in all permutations of [n].
 * @author Gregory Morse
 */
public class A258690 extends Sequence0 {

  private int mN = -1;

  // Mark runs of length m in permutations with no longer run.
  // By the run theorem the EGF is the reciprocal of the exponential transform
  // of 1/(1+x+...+x^(m-1)+t*x^m). Differentiate at t=1 to count the marks.
  private Z marked(final int m) {
    final Z[] counts = new Z[mN + 1];
    final Z[] marks = new Z[mN + 1];
    counts[0] = Z.ONE;
    marks[0] = Z.ZERO;
    for (int n = 1; n <= mN; ++n) {
      Z c = Z.ZERO;
      Z d = Z.ZERO;
      for (int i = 1; i <= n; ++i) {
        final int r = i % (m + 1);
        if (r <= 1) {
          final Z b = Binomial.binomial(n, i);
          final Z coeff = r == 1 ? b : b.negate();
          c = c.add(coeff.multiply(counts[n - i]));
          d = d.add(coeff.multiply(marks[n - i]));
        }
        // Coefficient of x^i in x^m (1-x)^2 / (1-x^(m+1))^2.
        if (i >= m) {
          final int j = (i - m) % (m + 1);
          if (j <= 2) {
            final long mult = (i - m) / (m + 1) + 1L;
            d = d.add(Binomial.binomial(n, i).multiply(counts[n - i]).multiply(j == 1 ? -2 * mult : mult));
          }
        }
      }
      counts[n] = c;
      marks[n] = d;
    }
    return marks[mN];
  }

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    Z sum = Z.valueOf(mN); // The decreasing permutation.
    for (int m = 2; m <= mN; ++m) {
      sum = sum.add(marked(m));
    }
    return sum;
  }
}
