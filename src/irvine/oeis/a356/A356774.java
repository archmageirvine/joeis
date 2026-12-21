package irvine.oeis.a356;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A356774 Coefficients in the power series expansion of A(x) = Sum_{n=-oo..+oo} n * x^n * (1 - x^n)^(n-2).
 * @author Gregory Morse
 */
public class A356774 extends LambdaSequence {

  protected A356774(final int r) {
    super(r, n -> {
      Z sum = Z.ONE; // Contribution from index 1.
      for (final Z d : Jaguar.factor(n).divisors()) {
        final long k = d.longValueExact();
        final long m = n / k;
        if (k >= 2 && m >= r && m - r <= k - 2) {
          final Z t = Binomial.binomial(k + r - 1, r).multiply(Binomial.binomial(k - 2, m - r));
          sum = ((m - r) & 1) == 0 ? sum.add(t) : sum.subtract(t);
        }
        // Index -k contributes from degree k*(k+2-r) onwards.
        if (k >= r && m >= k + 2 - r) {
          final Z t = Binomial.binomial(k, r).multiply(Binomial.binomial(m + r - 1, k + 1));
          sum = ((k + r) & 1) == 0 ? sum.add(t) : sum.subtract(t);
        }
      }
      return sum;
    });
  }

  /** Construct the sequence. */
  public A356774() {
    this(1);
  }
}
