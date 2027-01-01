package irvine.oeis.a236;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.transform.RestrictedPairSumSequence;

/**
 * A236548 Number of ways to write n = k^2 + m with k &gt; 0 and m &gt; 0 such that phi(k^2) + prime(m) is prime, where phi(.) is Euler's totient function.
 * @author Gregory Morse
 */
public class A236548 extends RestrictedPairSumSequence {

  /** Construct the sequence. */
  public A236548() {
    super(1, k -> k > 0 && Predicates.SQUARE.is(k), k -> k > 0);
  }

  @Override
  protected boolean acceptPair(final int x, final int y) {
    return Predicates.PRIME.is(Functions.PHI.l(x) + Functions.PRIME.l(y));
  }
}
