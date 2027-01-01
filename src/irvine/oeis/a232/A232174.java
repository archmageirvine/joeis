package irvine.oeis.a232;

import irvine.math.predicate.Predicates;
import irvine.oeis.transform.RestrictedPairSumSequence;

/**
 * A232174 Number of ways to write n = x + y (x, y &gt; 0) with x + n*y and x^2 + n*y^2 both prime.
 * @author Gregory Morse
 */
public class A232174 extends RestrictedPairSumSequence {

  /** Construct the sequence. */
  public A232174() {
    super(1, k -> k > 0, k -> k > 0);
  }

  @Override
  protected boolean acceptPair(final int x, final int y) {
    return Predicates.PRIME.is(x + (long) (x + y) * y) && Predicates.PRIME.is(Math.addExact((long) x * x, Math.multiplyExact((long) y * y, x + y)));
  }
}
