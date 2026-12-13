package irvine.oeis.a379;

import java.util.List;

import irvine.factor.util.FactorUtils;
import irvine.math.function.Functions;
import irvine.math.polynomial.BinaryPolynomial;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a065.A065621;

/**
 * A379113 a(1) = 1; for n &gt; 1, a(n) is the greatest proper unitary divisor d of n such that A048720(A065621(sigma(d)),sigma(n/d)) is equal to sigma(n).
 * @author Gregory Morse
 */
public class A379113 extends LambdaSequence {

  private static final A065621 MULTIPLIERS = new A065621();

  private static boolean matches(final long n, final Z d, final Z sigma) {
    return sigma.equals(BinaryPolynomial.multiply(MULTIPLIERS.a(Functions.SIGMA1.z(d)),
      Functions.SIGMA1.z(n / d.longValueExact())));
  }

  static Z largest(final long n) {
    final List<Z> divisors = FactorUtils.unitaryDivisors(n);
    final Z sigma = Functions.SIGMA1.z(n);
    for (int k = divisors.size() - 2; k > 0; --k) {
      final Z d = divisors.get(k);
      if (matches(n, d, sigma)) {
        return d;
      }
    }
    return Z.ONE;
  }

  static Z count(final long n, final boolean proper) {
    final List<Z> divisors = FactorUtils.unitaryDivisors(n);
    final Z sigma = Functions.SIGMA1.z(n);
    int count = 0;
    for (int k = proper ? 1 : 0; k < divisors.size() - (proper ? 1 : 0); ++k) {
      if (matches(n, divisors.get(k), sigma)) {
        ++count;
      }
    }
    return Z.valueOf(count);
  }

  /** Construct the sequence. */
  public A379113() {
    super(1, A379113::largest);
  }
}
