package irvine.oeis.a196;

import irvine.math.predicate.Predicates;
import irvine.oeis.transform.RestrictedPairSumSequence;

/**
 * A196228 Number of ways of writing n as sum of a prime and a perfect power.
 * @author Gregory Morse
 */
public class A196228 extends RestrictedPairSumSequence {

  /** Construct the sequence. */
  public A196228() {
    super(1, k -> k == 1 || (k > 1 && Predicates.POWER.is(k)),
      m -> Predicates.PRIME.is(m));
  }
}
