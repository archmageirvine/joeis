package irvine.oeis.a260;

import java.util.function.LongUnaryOperator;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A260147 G.f. A(x) = Sum_{n=-oo..+oo} x^n * (1 + x^n)^(2*n).
 * @author Gregory Morse
 */
public class A260147 extends LambdaSequence {

  protected A260147(final LongUnaryOperator exponent, final boolean minus, final boolean weighted) {
    super(0, n -> {
      if (n == 0) {
        // The zero index and, for exponent 1 at k=1, the index -1.
        return Z.valueOf((weighted ? 0 : 1) + (exponent.applyAsLong(1) == 1 ? 1 : 0));
      }
      Z sum = Z.ZERO;
      for (final Z d : Jaguar.factor(n).divisors()) {
        final long k = d.longValueExact();
        final long q = n / k;
        final long e = exponent.applyAsLong(k);
        // Positive index k contributes x^k (1 +/- x^k)^e.
        Z t = Binomial.binomial(e, q - 1);
        if (minus && (q & 1) == 0) {
          t = t.negate();
        }
        // At -k first factor x^(k*(e-1)) from the Laurent expression.
        if (q >= e - 1) {
          final Z u = Binomial.binomial(q, e - 1);
          final boolean negative = ((minus ? e : q - e + 1) & 1) != 0;
          t = negative == weighted ? t.add(u) : t.subtract(u);
        }
        sum = sum.add(weighted ? t.multiply(k) : t);
      }
      return sum;
    });
  }

  /** Construct the sequence. */
  public A260147() {
    this(k -> 2 * k, false, false);
  }
}
