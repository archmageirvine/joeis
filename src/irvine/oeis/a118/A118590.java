package irvine.oeis.a118;

import irvine.math.predicate.Predicates;
import irvine.oeis.prime.ConsecutiveSequence;

/**
 * A118590 Larger of two consecutive primes whose positive difference is a square.
 * @author Gregory Morse
 */
public class A118590 extends ConsecutiveSequence {

  /** Construct the sequence. */
  public A118590() {
    super(1, 2, 8);
  }

  @Override
  protected boolean condition() {
    return Predicates.SQUARE.is(mDiffs[(mCix + 1) & mMask]);
  }
}
