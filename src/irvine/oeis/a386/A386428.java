package irvine.oeis.a386;

import java.util.TreeSet;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A386428
 * @author Gregory Morse
 */
public class A386428 extends Sequence1 {

  private final Fast mPrimes = new Fast();
  private final TreeSet<Z> mValues = new TreeSet<>();
  private Z mHi = Z.ONE;

  @Override
  public Z next() {
    while (mValues.isEmpty()) {
      final Z lo = mHi.add(1);
      mHi = mHi.multiply2();
      for (Z p = Z.FIVE; p.pow(5).multiply(9).compareTo(mHi) <= 0; p = mPrimes.nextPrime(p)) {
        if (p.mod(4) == 1) {
          final Z step = p.pow(4);
          for (Z power = p.multiply(step); power.multiply(9).compareTo(mHi) <= 0; power = power.multiply(step)) {
            final Z lower = lo.subtract(1).divide(power).sqrt();
            final Z upper = mHi.divide(power).sqrt();
            for (Z r = lower.add(1).setBit(0).max(Z.THREE); r.compareTo(upper) <= 0; r = r.add(2)) {
              if (!r.mod(p).isZero()) {
                mValues.add(power.multiply(r.square()));
              }
            }
          }
        }
      }
    }
    return mValues.pollFirst();
  }
}
