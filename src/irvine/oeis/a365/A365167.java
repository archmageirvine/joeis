package irvine.oeis.a365;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.transform.RestrictedPairSumSequence;

/**
 * A365167 Number of representations of n as the sum of a prime number and a fourth power of a positive integer.
 * @author Gregory Morse
 */
public class A365167 extends RestrictedPairSumSequence {

  /** Construct the sequence. */
  public A365167() {
    super(1, k -> k > 0 && Predicates.SQUARE.is(k) && Predicates.SQUARE.is(Functions.SQRT.l(k)),
      m -> Predicates.PRIME.is(m));
  }
}
