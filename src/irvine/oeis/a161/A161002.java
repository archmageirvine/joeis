package irvine.oeis.a161;

import irvine.math.predicate.Predicates;
import irvine.oeis.prime.ConsecutiveSequence;

/**
 * A161002 Least prime of three consecutive primes (p1,p2,p3) such that p2-p1 and p3-p2 are both perfect squares.
 * @author Gregory Morse
 */
public class A161002 extends ConsecutiveSequence {

  @Override
  protected boolean condition() {
    return Predicates.SQUARE.is(mDiffs[(mCix + 1) & mMask]) && Predicates.SQUARE.is(mDiffs[(mCix + 2) & mMask]);
  }
}
