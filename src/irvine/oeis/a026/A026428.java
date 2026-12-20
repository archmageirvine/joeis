package irvine.oeis.a026;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A026428 a(n) = position of n-th prime in A026416.
 * @author Sean A. Irvine
 */
public class A026428 extends Sequence1 {

  private final A026416 mSeq = new A026416();

  private final Fast mPrime = new Fast();
  private Z mP = Z.ONE;
  private long mM = 0;

  @Override
  public Z next() {
    mP = mPrime.nextPrime(mP);
    Z t;
    do {
      t = mSeq.next();
      ++mM;
    } while (!t.equals(mP));
    return Z.valueOf(mM);
  }
}
