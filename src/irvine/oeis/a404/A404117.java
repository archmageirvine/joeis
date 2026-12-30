package irvine.oeis.a404;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.Sequence2;

/**
 * A404117 Sum of the positive integers less than n that are infinitarily relatively prime to n.
 * @author Gregory Morse
 */
public class A404117 extends Sequence2 {

  private long mN = 1;

  // For a Fermi-Dirac factor q, alternating the multiples of q^j selects
  // precisely the exponents with the corresponding binary digit clear.
  private Z sum(final long n, final long[] factors, final int k) {
    if (k == factors.length) {
      return Z.valueOf(n).multiply(n + 1).divide2();
    }
    final long q = factors[k];
    final Z all = sum(n, factors, k + 1);
    return q > n ? all : all.subtract(sum(n / q, factors, k).multiply(q));
  }

  @Override
  public Z next() {
    final FactorSequence fs = Jaguar.factor(++mN);
    final Z[] primes = fs.toZArray();
    int size = 0;
    for (final Z p : primes) {
      size += Integer.bitCount(fs.getExponent(p));
    }
    final long[] factors = new long[size];
    int k = 0;
    for (final Z p : primes) {
      for (int e = fs.getExponent(p); e != 0; e &= e - 1) {
        factors[k++] = p.pow(Integer.lowestOneBit(e)).longValueExact();
      }
    }
    return sum(mN - 1, factors, 0);
  }
}
