package irvine.oeis.a076;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.DivisorCountMinimum;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A076964 a(1) = 3, then a(n) = smallest multiple of the previous term with as many divisors.
 * @author Gregory Morse
 */
public class A076964 extends Sequence1 {

  private Z mA = Z.ONE;

  // Assign the exponents of the required primes, then minimize over all
  // other primes with the remaining divisor count.
  private Z minimum(final FactorSequence fs, final Z[] primes, final int k, final Z count) {
    if (k == primes.length) {
      return DivisorCountMinimum.compute(count, 2, Integer.MAX_VALUE, p -> mA.mod(p) != 0).value();
    }
    final Z p = primes[k];
    Z best = null;
    for (final Z d : Jaguar.factor(count).divisors()) {
      if (d.compareTo(fs.getExponent(p)) > 0) {
        final Z tail = minimum(fs, primes, k + 1, count.divide(d));
        if (tail != null) {
          final Z v = tail.multiply(p.pow(d.subtract(1)));
          if (best == null || v.compareTo(best) < 0) {
            best = v;
          }
        }
      }
    }
    return best;
  }

  @Override
  public Z next() {
    if (mA == null) {
      return null;
    }
    if (mA.isOne()) {
      mA = Z.THREE;
    } else {
      final Z min = DivisorCountMinimum.compute(mA, 2).value();
      if (min.mod(mA).isZero()) {
        mA = min;
      } else {
        final FactorSequence fs = Jaguar.factor(mA);
        mA = minimum(fs, fs.toZArray(), 0, mA);
      }
    }
    return mA;
  }
}
