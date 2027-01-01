package irvine.oeis.a340;

import irvine.factor.prime.Fast;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A340842 Emirps p such that p + (sum of digits of p) is an emirp.
 * @author Gregory Morse
 */
public class A340842 extends Sequence1 {

  private final Fast mPrime = new Fast();
  private long mP = 11;

  private boolean isEmirp(final long p) {
    final long r = Functions.REVERSE.l(p);
    return r != p && mPrime.isPrime(r);
  }

  @Override
  public Z next() {
    while (true) {
      mP = mPrime.nextPrime(mP);
      final long q = mP + Functions.DIGIT_SUM.l(mP);
      if ((q & 1) != 0 && mPrime.isPrime(q) && isEmirp(mP) && isEmirp(q)) {
        return Z.valueOf(mP);
      }
    }
  }
}
