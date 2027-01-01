package irvine.oeis.a225;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A225320 The number of iterations of the bi-unitary totient A116550 needed to reach 1 starting with n.
 * @author Gregory Morse
 */
public class A225320 extends Sequence1 {

  private long mN = 0;

  // Exclude integers having exactly the same positive p-adic valuation as n.
  private long count(final FactorSequence fs, final Z[] primes, final int k, final long limit) {
    if (k == primes.length || limit == 0) {
      return limit;
    }
    final Z p = primes[k];
    final long m = limit / p.pow(fs.getExponent(p)).longValueExact();
    return count(fs, primes, k + 1, limit) - count(fs, primes, k + 1, m) + count(fs, primes, k + 1, m / p.longValueExact());
  }

  @Override
  public Z next() {
    long m = ++mN;
    long steps = 0;
    while (m > 1) {
      final FactorSequence fs = Jaguar.factor(m);
      m = count(fs, fs.toZArray(), 0, m);
      ++steps;
    }
    return Z.valueOf(steps);
  }
}
