package irvine.oeis.a247;

import java.util.TreeSet;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a000.A000040;

/**
 * A247791 Primes p such that there is a prime q for which sigma(sigma(2*q-1)) = p.
 * @author Georg Fischer
 */
public class A247791 extends Sequence1 {

  private final A000040 mSeq = new A000040();
  private Z mLower = Z.ZERO;
  private final TreeSet<Z> mPrimes = new TreeSet<>();

  @Override
  public Z next() {
    // All subsequent images exceed 2q-1.
    while (mPrimes.isEmpty() || mLower.compareTo(mPrimes.first()) < 0) {
      mLower = mSeq.next().multiply2().subtract(1);
      final Z p = Functions.SIGMA1.z(Functions.SIGMA1.z(mLower));
      if (Predicates.PRIME.is(p)) {
        mPrimes.add(p);
      }
    }
    return mPrimes.pollFirst();
  }
}
