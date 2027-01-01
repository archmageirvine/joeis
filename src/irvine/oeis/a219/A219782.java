package irvine.oeis.a219;

import irvine.math.predicate.Predicates;
import irvine.oeis.transform.RestrictedPairSumSequence;

/**
 * A219782 Number of ways to write n=x+y (0&lt;x&lt;=y) with n^2-xy and n^2+xy both prime.
 * @author Gregory Morse
 */
public class A219782 extends RestrictedPairSumSequence {

  /** Construct the sequence. */
  public A219782() {
    super(1, k -> k > 0);
  }

  @Override
  protected boolean acceptPair(final int x, final int y) {
    final long s = (long) (x + y) * (x + y);
    final long p = (long) x * y;
    return Predicates.PRIME.is(s - p) && Predicates.PRIME.is(Math.addExact(s, p));
  }
}
