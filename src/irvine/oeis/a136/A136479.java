package irvine.oeis.a136;

import irvine.factor.factor.Jaguar;
import irvine.factor.prime.Fast;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence1;

/**
 * A136479 Odd primitive abundant numbers n such that n = x^2 + x + y^2 with y^2 &lt; 2*x and x and y primes, subsequence of A136476.
 * @author Georg Fischer
 */
public class A136479 extends Sequence1 implements DirectSequence {

  private final Fast mPrime = new Fast();
  private Z mX = Z.TWO;
  private Z mY = Z.TWO;

  private static boolean isPrimitiveAbundant(final Z k) {
    if (Functions.SIGMA1.z(k).compareTo(k.multiply2()) <= 0) {
      return false;
    }
    // Every proper divisor divides some k/p, and abundance passes to multiples.
    for (final Z p : Jaguar.factor(k).toZArray()) {
      final Z d = k.divide(p);
      if (Functions.SIGMA1.z(d).compareTo(d.multiply2()) > 0) {
        return false;
      }
    }
    return true;
  }

  @Override
  public Z next() {
    while (true) {
      mY = mPrime.nextPrime(mY);
      if (mY.square().compareTo(mX.multiply2()) >= 0) {
        mX = mPrime.nextPrime(mX);
        mY = Z.TWO;
      } else {
        final Z k = mX.square().add(mX).add(mY.square());
        if (isPrimitiveAbundant(k)) {
          return k;
        }
      }
    }
  }

  @Override
  public Z a(final long n) {
    final A136479 seq = new A136479();
    return seq.skip(n - 1).next();
  }

  @Override
  public Z a(final Z n) {
    return a(n.longValueExact());
  }
}
