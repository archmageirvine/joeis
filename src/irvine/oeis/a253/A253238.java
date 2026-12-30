package irvine.oeis.a253;

import irvine.math.predicate.Predicates;
import irvine.oeis.transform.RestrictedPairSumSequence;

/**
 * A253238 Number of ways to write n as a sum of a perfect power (&gt;1) and a prime.
 * @author Gregory Morse
 */
public class A253238 extends RestrictedPairSumSequence {

  /** Construct the sequence. */
  public A253238() {
    super(1, k -> k > 1 && Predicates.POWER.is(k),
      m -> Predicates.PRIME.is(m));
  }
}
