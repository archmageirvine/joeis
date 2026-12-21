package irvine.oeis.a357;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A357406 Coefficients in the power series expansion of A(x) = Sum_{n=-oo..+oo} n * x^(2*n+2) * (1 - x^n)^(n+1).
 * @author Gregory Morse
 */
public class A357406 extends LambdaSequence {

  /** Construct the sequence. */
  public A357406() {
    super(0, n -> {
      // At degrees 0, 1, 2 the negative indices contribute -1+2, 0, 2-3 respectively.
      if (n <= 2) {
        return Z.valueOf(1 - n);
      }
      Z sum = Z.ZERO;
      for (final Z d : Jaguar.factor(n - 2).divisors()) {
        final long k = d.longValueExact();
        final long q = (n - 2) / k;
        final Z pos = Binomial.binomial(k + 1, q - 2);
        final Z neg = Binomial.binomial(q + 1, k - 2);
        sum = sum.add(((q & 1) == 0 ? pos : pos.negate()).add((k & 1) == 0 ? neg : neg.negate()).multiply(k));
      }
      return sum;
    });
  }
}
