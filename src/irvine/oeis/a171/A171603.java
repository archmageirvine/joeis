package irvine.oeis.a171;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.prime.ConsecutiveSequence;

/**
 * A171603 Lesser of two consecutive primes such that half-sums are product of two distinct primes.
 * @author Gregory Morse
 */
public class A171603 extends ConsecutiveSequence {

  @Override
  protected boolean condition() {
    final Z sum = mTerms[mCix].add(mTerms[(mCix + 1) & mMask]);
    return sum.isEven() && Predicates.SEMIPRIME.is(sum.divide2()) && !sum.divide2().isSquare();
  }
}
