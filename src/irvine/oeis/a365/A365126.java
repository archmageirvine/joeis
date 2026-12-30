package irvine.oeis.a365;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.transform.RestrictedPairSumSequence;

/**
 * A365126 Number of representations of n as the sum of a prime number and a fourth power of a nonnegative integer.
 * @author Gregory Morse
 */
public class A365126 extends RestrictedPairSumSequence {

  /** Construct the sequence. */
  public A365126() {
    super(1, k -> Predicates.SQUARE.is(k) && Predicates.SQUARE.is(Functions.SQRT.l(k)),
      m -> Predicates.PRIME.is(m));
  }
}
