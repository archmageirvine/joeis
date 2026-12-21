package irvine.oeis.a261;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A261605 G.f.: Sum_{n=-oo..+oo} x^(n^2) / (1 - x^n)^n.
 * @author Gregory Morse
 */
public class A261605 extends LambdaSequence {

  protected A261605(final int r) {
    super(r, n -> {
      if (n == 0) {
        return Z.ONE;
      }
      Z sum = Z.ZERO;
      for (final Z d : Jaguar.factor(n).divisors()) {
        final long k = d.longValueExact();
        final long q = n / k;
        // Pair indices k and -k in x^(k^2)/(1-x^k)^(k+r).
        final Z pos = Binomial.binomial(q + r - 1, k + r - 1);
        final Z neg = Binomial.binomial(k - r, q - r);
        sum = sum.add(((k + q) & 1) == 0 ? pos.add(neg) : pos.subtract(neg));
      }
      return sum;
    });
  }

  /** Construct the sequence. */
  public A261605() {
    this(0);
  }
}
