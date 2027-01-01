package irvine.oeis.a236;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.transform.RestrictedPairSumSequence;

/**
 * A236765 Number of ways to write n = k^2 + m with k &gt; 1 and m &gt; 1 such that sigma(k^2) + prime(m) - 1 is prime, where sigma(j) denotes the sum of all positive divisors of j.
 * @author Gregory Morse
 */
public class A236765 extends RestrictedPairSumSequence {

  /** Construct the sequence. */
  public A236765() {
    super(1, k -> k > 1 && Predicates.SQUARE.is(k), k -> k > 1);
  }

  @Override
  protected boolean acceptPair(final int x, final int y) {
    return Predicates.PRIME.is(Functions.SIGMA1.l(x) + Functions.PRIME.l(y) - 1);
  }
}
