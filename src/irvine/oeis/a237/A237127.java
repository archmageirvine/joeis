package irvine.oeis.a237;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.transform.RestrictedPairSumSequence;

/**
 * A237127 Number of ways to write n = k + m (0 &lt; k &lt; m) with k and m terms of A072281.
 * @author Gregory Morse
 */
public class A237127 extends RestrictedPairSumSequence {

  /** Construct the sequence. */
  public A237127() {
    super(1, k -> {
      final long phi = k == 0 ? 0 : Functions.PHI.l(k);
      return phi > 2 && Predicates.PRIME.is(phi - 1) && Predicates.PRIME.is(phi + 1);
    });
  }

  @Override
  protected boolean acceptPair(final int x, final int y) {
    return x < y;
  }
}
