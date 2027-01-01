package irvine.oeis.a232;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.transform.RestrictedPairSumSequence;

/**
 * A232270 Number of ways to write n = x + y (0 &lt; x &lt;= y) with sigma(x) + phi(y) prime, where sigma(x) is the sum of all (positive) divisors of x and phi is Euler's totient function.
 * @author Gregory Morse
 */
public class A232270 extends RestrictedPairSumSequence {

  /** Construct the sequence. */
  public A232270() {
    super(1, k -> k > 0);
  }

  @Override
  protected boolean acceptPair(final int x, final int y) {
    return Predicates.PRIME.is(Functions.SIGMA1.l(x) + Functions.PHI.l(y));
  }
}
