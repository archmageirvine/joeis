package irvine.oeis.a099;

import java.util.TreeSet;

import irvine.factor.prime.SegmentedPrimeIterator;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A099382 Primes of the form 3p - q - 3, where p and q are consecutive primes.
 * @author Gregory Morse
 */
public class A099382 extends Sequence1 {

  private final TreeSet<Z> mPending = new TreeSet<>();
  private final SegmentedPrimeIterator mPrimes = new SegmentedPrimeIterator();
  private long mP = mPrimes.nextPrime();

  @Override
  public Z next() {
    // By Bertrand, q < 2p, so all unseen values exceed p - 3.
    while (mPending.isEmpty() || mPending.first().compareTo(Z.valueOf(mP - 3)) > 0) {
      final long q = mPrimes.nextPrime();
      final Z t = Z.valueOf(mP).multiply(3).subtract(q).subtract(3);
      if (t.isProbablePrime()) {
        mPending.add(t);
      }
      mP = q;
    }
    return mPending.pollFirst();
  }
}
