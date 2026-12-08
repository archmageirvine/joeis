package irvine.oeis.a382;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence1;

/**
 * A382883 a(n) = A382881(n, 1) = -Sum_{d|n, 1&lt;d} A382881(n, d) for n &gt;= 2, otherwise n.
 * @author Gregory Morse
 */
public class A382883 extends Sequence1 implements DirectSequence {
  private long mN = 0;

  @Override
  public Z a(final Z n) {
    if (n.isOne()) {
      return Z.ONE;
    }
    final FactorSequence fs = Jaguar.factor(n);
    final Z[] primes = fs.toZArray();
    final int exponent = fs.getExponent(primes[0]);
    for (final Z p : primes) {
      if (fs.getExponent(p) != exponent) {
        return Z.ZERO;
      }
    }
    final int mu = Functions.MOBIUS.i(exponent);
    return Z.valueOf((primes.length & 1) == 0 ? mu : -mu);
  }

  @Override
  public Z a(final long n) {
    return a(Z.valueOf(n));
  }

  @Override
  public Z next() {
    return a(++mN);
  }
}
