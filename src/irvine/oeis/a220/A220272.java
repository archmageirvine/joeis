package irvine.oeis.a220;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.transform.RestrictedPairSumSequence;

/**
 * A220272 Number of ways to write n=x^2+y (x&gt;0, y&gt;0) with 2*x*y-1 prime.
 * @author Gregory Morse
 */
public class A220272 extends RestrictedPairSumSequence {

  /** Construct the sequence. */
  public A220272() {
    super(1, k -> k > 0 && Predicates.SQUARE.is(k), k -> k > 0);
  }

  @Override
  protected boolean acceptPair(final int x, final int y) {
    return Predicates.PRIME.is(2L * Functions.SQRT.i(x) * y - 1);
  }
}
