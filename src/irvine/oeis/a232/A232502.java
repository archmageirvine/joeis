package irvine.oeis.a232;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.transform.RestrictedPairSumSequence;

/**
 * A232502 Number of ways to write n = k + m (0 &lt; k &lt; m) with 2*prime(m) - prime(k) prime.
 * @author Gregory Morse
 */
public class A232502 extends RestrictedPairSumSequence {

  /** Construct the sequence. */
  public A232502() {
    super(1, k -> k > 0);
  }

  @Override
  protected boolean acceptPair(final int x, final int y) {
    return x < y && Predicates.PRIME.is(2 * Functions.PRIME.l(y) - Functions.PRIME.l(x));
  }
}
