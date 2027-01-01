package irvine.oeis.a158;

import irvine.math.z.Z;
import irvine.oeis.prime.ConsecutiveSequence;

/**
 * A158957 Lesser of two successive primes p1, p2, where p2-p1 (gap) includes at least one entire primeless century.
 * @author Gregory Morse
 */
public class A158957 extends ConsecutiveSequence {

  @Override
  protected boolean condition() {
    return mTerms[(mCix + 1) & mMask].divide(100).subtract(mTerms[mCix].divide(100)).compareTo(Z.ONE) > 0;
  }
}
