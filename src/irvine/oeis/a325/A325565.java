package irvine.oeis.a325;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.polynomial.BinaryPolynomial;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a065.A065621;

/**
 * A325565 a(n) is the number of such divisors d of n that A048720(A065621(d),n/d) is equal to n.
 * @author Gregory Morse
 */
public class A325565 extends LambdaSequence {

  private static final A065621 MULTIPLIERS = new A065621();

  /**
   * Test the cross-domain condition for a divisor of n.
   * @param n product
   * @param d divisor
   * @return true if the products agree
   */
  public static boolean matches(final Z n, final Z d) {
    if (d.bitCount() == 1) {
      return true;
    }
    final Z q = MULTIPLIERS.a(d);
    final Z k = n.divide(d);
    if (n.bitLength() <= Long.SIZE - 3) {
      // The binary polynomial product has at most one more bit than n.
      final long p = q.longValueExact();
      long res = 0;
      for (long b = k.longValueExact(); b != 0; b &= b - 1) {
        res ^= p << Long.numberOfTrailingZeros(b);
      }
      return res == n.longValueExact();
    }
    return n.equals(BinaryPolynomial.multiply(q, k));
  }

  static int count(final Z n) {
    return count(n, Jaguar.factor(n));
  }

  static int count(final Z n, final FactorSequence fs) {
    int count = 0;
    for (final Z d : fs.divisors()) {
      if (matches(n, d)) {
        ++count;
      }
    }
    return count;
  }

  /** Construct the sequence. */
  public A325565() {
    super(1, n -> Z.valueOf(count(Z.valueOf(n))));
  }
}
