package irvine.oeis.a356;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A356253 a(n) is the largest coefficient of P(x) := Product_{k} (x + p_k), where (p_k) are the primes dividing n listed with multiplicity.
 * @author Gregory Morse
 */
public class A356253 extends LambdaSequence {

  /** Construct the sequence. */
  public A356253() {
    super(1, A356253::largestCoefficient);
  }

  private static Z largestCoefficient(final long n) {
    final FactorSequence fs = Jaguar.factor(n);
    final Z[] coefficients = new Z[Math.toIntExact(fs.bigOmega()) + 1];
    coefficients[0] = Z.ONE;
    int degree = 0;
    for (final Z p : fs.toZArray()) {
      final int exponent = fs.getExponent(p);
      for (int k = 0; k < exponent; ++k) {
        coefficients[++degree] = Z.ONE;
        for (int j = degree - 1; j > 0; --j) {
          coefficients[j] = coefficients[j].multiply(p).add(coefficients[j - 1]);
        }
        coefficients[0] = coefficients[0].multiply(p);
      }
    }
    Z maximum = Z.ZERO;
    for (final Z c : coefficients) {
      maximum = maximum.max(c);
    }
    return maximum;
  }
}
