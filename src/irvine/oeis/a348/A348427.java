package irvine.oeis.a348;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a002.A002808;

/**
 * A348427 Composite k for which sigma(k) is divisible by the sum of the arithmetic derivatives of the divisors of k.
 * @author Gregory Morse
 */
public class A348427 extends FilterSequence {

  /** Construct the sequence. */
  public A348427() {
    super(1, new A002808(), A348427::qualifies);
  }

  private static boolean qualifies(final Z n) {
    final FactorSequence fs = Jaguar.factor(n);
    final Z sigma = fs.sigma();
    Z sum = Z.ZERO;
    for (final Z p : fs.toZArray()) {
      Z power = Z.ONE;
      Z geometric = Z.ONE;
      Z derivative = Z.ZERO;
      final int exponent = fs.getExponent(p);
      for (int j = 1; j <= exponent; ++j) {
        derivative = derivative.add(power.multiply(j));
        power = power.multiply(p);
        geometric = geometric.add(power);
      }
      sum = sum.add(derivative.multiply(sigma.divide(geometric)));
    }
    return sigma.mod(sum).isZero();
  }
}
