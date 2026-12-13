package irvine.oeis.a354;

import java.util.TreeSet;

import irvine.factor.factor.Jaguar;
import irvine.factor.prime.Fast;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a386.A386428;

/**
 * A354362 Intersection of A228058 and A260021.
 * @author Gregory Morse
 */
public class A354362 extends Sequence1 {

  private final Fast mPrimes = new Fast();
  private final TreeSet<Z> mValues = new TreeSet<>();
  private final A386428 mPowers = new A386428();
  private Z mNextPower;
  private Z mHi = Z.ONE;

  private Z eulerPhiProduct(final Z s, final Z phi, final Z t) {
    final FactorSequence fs = Jaguar.factor(t);
    Z result = phi;
    for (final Z q : fs.toZArray()) {
      final boolean divides = s.mod(q).isZero();
      result = result.multiply(q.pow(fs.getExponent(q) - 1)).multiply(divides ? q : q.subtract(1));
    }
    return result;
  }

  private void firstPowers(final Z lo) {
    for (Z r = Z.THREE; r.compareTo(mHi.divide(5).sqrt()) <= 0; r = r.add(2)) {
      final Z m = r.square();
      final Z s = Functions.SIGMA1.z(m);
      final Z c = r.multiply(Functions.PHI.z(r));
      final Z b = Functions.PHI.z(s);
      final Z gap = c.multiply2().subtract(b);
      Z hi = mHi.divide(m);
      // For t=p+1, 2*phi(s*t) <= t*phi(s), because s is odd.
      if (gap.signum() > 0) {
        hi = hi.min(c.multiply(4).divide(gap).subtract(1));
      }
      if (r.equals(Z.THREE)) {
        // m=9 gives s=13, c=6. Equality excludes 13|t by reduction
        // modulo 13. Otherwise phi(t/2)=t/2-1, so t/2 is prime
        // and p>5 is already in the Golomb family.
        hi = hi.min(Z.FIVE);
      }
      final Z period = Functions.LCM.z(Z.FOUR, b.divide(b.gcd(c)));
      final Z lower = lo.subtract(1).divide(m).max(Z.FOUR);
      for (Z p = lower.add(period).subtract(1).divide(period).multiply(period).add(1);
           p.compareTo(hi) <= 0; p = p.add(period)) {
        if (!r.mod(p).isZero() && mPrimes.isPrime(p)
            && eulerPhiProduct(s, b, p.add(1)).equals(c.multiply(p.subtract(1)))) {
          final Z n = m.multiply(p);
          if (!A354344.matches(n)) {
            mValues.add(n);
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
        if (!A354344.matches(mNextPower)
            && Functions.PHI.z(mNextPower).equals(Functions.PHI.z(Functions.SIGMA1.z(mNextPower)))) {
          mValues.add(mNextPower);
        }
        mNextPower = mPowers.next();
      }
    }
    return mValues.pollFirst();
  }
}
