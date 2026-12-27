package irvine.oeis.a322;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A322191 a(n) = coefficient of x^n*y^n/n in log( Product_{n&gt;=1} 1/(1 - (x^(2*n) - y^(2*n))/(x - y)) ), for n &gt;= 1.
 * @author Gregory Morse
 */
public class A322191 extends LambdaSequence {

  /** Construct the sequence. */
  public A322191() {
    super(1, A322191::coefficient);
  }

  private static Z coefficient(final long n) {
    Z sum = Z.ZERO;
    for (final Z divisor : Jaguar.factor(n).divisors()) {
      if (divisor.isOdd()) {
        final long d = divisor.longValue();
        final long r = 2 * (n / d);
        Z central = Z.ZERO;
        for (long j = 0; j <= n / (d + 1); ++j) {
          final Z v = Binomial.binomial(r, j).multiply(Binomial.binomial(n - j * (d + 1) + r - 1, r - 1));
          central = (j & 1) == 0 ? central.add(v) : central.subtract(v);
        }
        sum = sum.add(central.multiply(d).divide2());
      }
    }
    return sum;
  }
}
