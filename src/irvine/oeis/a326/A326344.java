package irvine.oeis.a326;

import irvine.factor.prime.Fast;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A326344 a(1) = 1. Thereafter, if n is prime, a(n) is the next prime after a(n-1), but written backwards. If n is not prime, a(n) is the next composite after a(n-1), written backwards.
 * @author Gregory Morse
 */
public class A326344 extends Sequence1 {

  private final Fast mPrimes = new Fast();
  private long mN = 0;
  private long mA = 1;

  long step(final long previous, final boolean prime) {
    long v = previous;
    do {
      ++v;
    } while (mPrimes.isPrime(v) != prime);
    return Functions.REVERSE.l(v);
  }

  @Override
  public Z next() {
    if (++mN > 1) {
      mA = step(mA, mPrimes.isPrime(mN));
    }
    return Z.valueOf(mA);
  }
}
