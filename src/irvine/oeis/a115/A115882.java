package irvine.oeis.a115;

import irvine.factor.prime.SegmentedPrimeIterator;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A115882 Numbers k such that k + prime(k) gives a triangular number.
 * @author Gregory Morse
 */
public class A115882 extends Sequence1 {

  private final SegmentedPrimeIterator mPrimes = new SegmentedPrimeIterator();
  private long mN;

  @Override
  public Z next() {
    do {
      ++mN;
    } while (!Predicates.TRIANGULAR.is(mPrimes.nextPrime() + mN));
    return Z.valueOf(mN);
  }
}
