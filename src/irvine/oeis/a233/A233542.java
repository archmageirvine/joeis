package irvine.oeis.a233;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.transform.RestrictedPairSumSequence;

/**
 * A233542 Number of ways to write n = k^2 + m with k &gt; 0 and m &gt; 0 such that phi(k^2)*phi(m) - 1 is prime, where phi(.) is Euler's totient function (A000010).
 * @author Gregory Morse
 */
public class A233542 extends RestrictedPairSumSequence {

  /** Construct the sequence. */
  public A233542() {
    super(1, k -> k > 0 && Predicates.SQUARE.is(k), k -> k > 0);
  }

  @Override
  protected boolean acceptPair(final int x, final int y) {
    return Predicates.PRIME.is(Functions.PHI.l(x) * Functions.PHI.l(y) - 1);
  }
}
