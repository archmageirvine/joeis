package irvine.oeis.a325;

import java.util.TreeSet;

import irvine.factor.factor.Jaguar;
import irvine.factor.prime.Fast;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A325822 Terms k of A228058 for which A325814(k) is a multiple of A034460(k).
 * @author Gregory Morse
 */
public class A325822 extends Sequence1 {

  private final Fast mPrimes = new Fast();
  private final TreeSet<Z> mValues = new TreeSet<>();
  private Z mHi = Z.valueOf(32);

  private static boolean divisible(final Z n) {
    final FactorSequence fs = Jaguar.factor(n);
    return n.multiply2().subtract(fs.sigma()).mod(fs.unitarySigma().subtract(n)).isZero();
  }

  private void firstPowers(final Z lo) {
    final Z maxRoot = mHi.divide(5).sqrt();
    for (Z r = Z.THREE; r.compareTo(maxRoot) <= 0; r = r.add(2)) {
      final Z m = r.square();
      final FactorSequence fs = Jaguar.factor(m);
      final Z s = fs.sigma();
      final Z u = fs.unitarySigma();
      final Z step = u.subtract(m);
      // For n=p*m, the divisor is d=p*(u-m)+u. Eliminating p
      // from d | 2*p*m-(p+1)*s shows d | m*(2*u-s). This is
      // nonzero because sigma(m) is odd for odd square m.
      final Z delta = m.multiply(u.multiply2().subtract(s)).abs();
      for (final Z d : Jaguar.factor(delta).divisors()) {
        if (d.compareTo(u) > 0) {
          final Z[] qr = d.subtract(u).divideAndRemainder(step);
          final Z p = qr[0];
          if (qr[1].isZero() && p.compareTo(Z.FIVE) >= 0 && p.mod(4) == 1) {
            final Z n = p.multiply(m);
            if (n.compareTo(lo) >= 0 && n.compareTo(mHi) <= 0 && !r.mod(p).isZero()
                && mPrimes.isPrime(p) && n.multiply2().subtract(p.add(1).multiply(s)).mod(d).isZero()) {
              mValues.add(n);
            }
          }
        }
      }
    }
  }

  private void higherPowers(final Z lo) {
    for (Z p = Z.FIVE; p.pow(5).multiply(9).compareTo(mHi) <= 0; p = mPrimes.nextPrime(p)) {
      if (p.mod(4) == 1) {
        final Z step = p.pow(4);
        for (Z power = p.multiply(step); power.multiply(9).compareTo(mHi) <= 0; power = power.multiply(step)) {
          final Z maxRoot = mHi.divide(power).sqrt();
          for (Z r = Z.THREE; r.compareTo(maxRoot) <= 0; r = r.add(2)) {
            final Z n = power.multiply(r.square());
            if (n.compareTo(lo) >= 0 && !r.mod(p).isZero() && divisible(n)) {
              mValues.add(n);
            }
          }
        }
      }
    }
  }

  @Override
  public Z next() {
    while (mValues.isEmpty()) {
      final Z lo = mHi.add(1);
      mHi = mHi.multiply2();
      firstPowers(lo);
      higherPowers(lo);
    }
    return mValues.pollFirst();
  }
}
