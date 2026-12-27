package irvine.oeis.a322;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A322203 a(n) = coefficient of x^n*y^n/n in Sum_{n&gt;=1} -log(1 - (x^n + y^n)), for n &gt;= 1.
 * @author Gregory Morse
 */
public class A322203 extends LambdaSequence {

  /** Construct the sequence. */
  public A322203() {
    super(1, n -> coefficient(n, 1, false));
  }

  /**
   * Compute n times the x^(r*n)*y^n coefficient of the logarithm.
   * @param n index
   * @param r exponent ratio
   * @param odd restrict factors to odd degrees
   * @return scaled coefficient
   */
  static Z coefficient(final long n, final int r, final boolean odd) {
    Z sum = Z.ZERO;
    for (final Z d : Jaguar.factor(n).divisors()) {
      if (!odd || d.isOdd()) {
        final long m = n / d.longValue();
        sum = sum.add(d.multiply(Binomial.binomial((r + 1L) * m - 1, m - 1)));
      }
    }
    return sum;
  }
}
