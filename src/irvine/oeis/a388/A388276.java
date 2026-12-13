package irvine.oeis.a388;

import java.util.TreeSet;

import irvine.factor.factor.Jaguar;
import irvine.factor.prime.Fast;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a386.A386428;

/**
 * A388276 Numbers k for which A053585(sigma(k)) is equal to A053585(k) and that satisfy also Euler's condition for odd perfect numbers (A228058).
 * @author Gregory Morse
 */
public class A388276 extends Sequence1 {

  private final Fast mPrimes = new Fast();
  private final TreeSet<Z> mValues = new TreeSet<>();
  private final A386428 mPowers = new A386428();
  private Z mNextPower;
  private Z mHi = Z.ONE;

  private static Z largestPrimePower(final Z n) {
    final FactorSequence fs = Jaguar.factor(n);
    final Z p = fs.largestPrimeFactor();
    return p.pow(fs.getExponent(p));
  }

  private void firstPowers(final Z lo) {
    final Z maxRoot = mHi.divide(5).sqrt();
    for (Z r = Z.THREE; r.compareTo(maxRoot) <= 0; r = r.add(2)) {
      final Z m = r.square();
      final FactorSequence fs = Jaguar.factor(r);
      final FactorSequence sumFactors = Jaguar.factor(Functions.SIGMA1.z(m));
      final Z q = fs.largestPrimeFactor();
      final Z s = sumFactors.largestPrimeFactor();
      // The largest prime factor of p+1 for odd p is strictly below p.
      // Hence the required largest prime power must already be in sigma(m).
      if (s.compareTo(q) > 0) {
        final Z n = m.multiply(s);
        if (s.mod(4) == 1 && sumFactors.getExponent(s) == 1
            && n.compareTo(lo) >= 0 && n.compareTo(mHi) <= 0) {
          mValues.add(n);
        }
      } else if (s.equals(q) && sumFactors.getExponent(q) == 2 * fs.getExponent(q)) {
        final Z hiPrime = mHi.divide(m).min(q.subtract(1));
        for (Z p = mPrimes.nextPrime(lo.subtract(1).divide(m).max(Z.FOUR)); p.compareTo(hiPrime) <= 0; p = mPrimes.nextPrime(p)) {
          if (p.mod(4) == 1 && !r.mod(p).isZero()) {
            mValues.add(m.multiply(p));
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
      if (mNextPower == null) {
        mNextPower = mPowers.next();
      }
      while (mNextPower.compareTo(mHi) <= 0) {
        if (largestPrimePower(mNextPower).equals(largestPrimePower(Functions.SIGMA1.z(mNextPower)))) {
          mValues.add(mNextPower);
        }
        mNextPower = mPowers.next();
      }
    }
    return mValues.pollFirst();
  }
}
