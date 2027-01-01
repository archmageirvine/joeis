package irvine.oeis.a232;

import irvine.math.predicate.Predicates;
import irvine.oeis.transform.RestrictedPairSumSequence;

/**
 * A232186 Number of ways to write n = p + q (q &gt; 0) with p and p^3 + n*q^2 both prime.
 * @author Gregory Morse
 */
public class A232186 extends RestrictedPairSumSequence {

  /** Construct the sequence. */
  public A232186() {
    super(1, k -> Predicates.PRIME.is(k), k -> k > 0);
  }

  @Override
  protected boolean acceptPair(final int x, final int y) {
    return Predicates.PRIME.is(Math.addExact(Math.multiplyExact((long) x * x, x), Math.multiplyExact((long) y * y, x + y)));
  }
}
