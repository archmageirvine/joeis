package irvine.oeis.a218;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.transform.RestrictedPairSumSequence;

/**
 * A218829 Number of ordered ways to write n = k + m with k &gt; 0 and m &gt; 0 such that prime(k) + 2 and prime(prime(m)) + 2 are both prime.
 * @author Gregory Morse
 */
public class A218829 extends RestrictedPairSumSequence {

  /** Construct the sequence. */
  public A218829() {
    super(1, k -> k > 0 && Predicates.PRIME.is(Functions.PRIME.l(k) + 2),
      m -> m > 0 && Predicates.PRIME.is(Functions.PRIME.l(Functions.PRIME.l(m)) + 2));
  }
}
