package irvine.oeis.a237;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.transform.RestrictedPairSumSequence;

/**
 * A237130 Number of ordered ways to write n = k + m with k &gt; 0 and m &gt; 0 such that both {3*k - 1, 3*k + 1} and {phi(m) - 1, phi(m) + 1} are twin prime pairs, where phi(.) is Euler's totient function.
 * @author Gregory Morse
 */
public class A237130 extends RestrictedPairSumSequence {

  /** Construct the sequence. */
  public A237130() {
    super(1, k -> k > 0 && Predicates.PRIME.is(3L * k - 1) && Predicates.PRIME.is(3L * k + 1),
      m -> m > 0 && Predicates.PRIME.is(Functions.PHI.l(m) - 1) && Predicates.PRIME.is(Functions.PHI.l(m) + 1));
  }
}
