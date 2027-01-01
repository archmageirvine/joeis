package irvine.oeis.a128;

import java.util.TreeSet;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A128490 Integers of the form (p(n+1)*p(n) - 1)/(p(n+1) - p(n)) where p(n) denotes the n-th prime.
 * @author Gregory Morse
 */
public class A128490 extends Sequence1 {

  private final Fast mPrime = new Fast();
  private final TreeSet<Z> mPending = new TreeSet<>();
  private Z mP = Z.TWO;

  @Override
  public Z next() {
    // (pq - 1)/(q - p) = p + (p^2 - 1)/(q - p) exceeds p.
    while (mPending.isEmpty() || mPending.first().compareTo(mP) > 0) {
      final Z p = mP;
      mP = mPrime.nextPrime(p);
      final Z[] qr = p.multiply(mP).subtract(1).divideAndRemainder(mP.subtract(p));
      if (qr[1].isZero()) {
        mPending.add(qr[0]);
      }
    }
    return mPending.pollFirst();
  }
}
