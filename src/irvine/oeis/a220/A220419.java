package irvine.oeis.a220;

import irvine.math.predicate.Predicates;
import irvine.oeis.transform.RestrictedPairSumSequence;

/**
 * A220419 Number of ways to write n=x+y (x&gt;0, y&gt;0) with 2x+1, 2y-1 and x^3+2y^3 all prime.
 * @author Gregory Morse
 */
public class A220419 extends RestrictedPairSumSequence {

  /** Construct the sequence. */
  public A220419() {
    super(1, k -> k > 0 && Predicates.PRIME.is(2L * k + 1), k -> k > 0 && Predicates.PRIME.is(2L * k - 1));
  }

  @Override
  protected boolean acceptPair(final int x, final int y) {
    return Predicates.PRIME.is(Math.addExact(Math.multiplyExact((long) x * x, x), Math.multiplyExact(2L * y * y, y)));
  }
}
