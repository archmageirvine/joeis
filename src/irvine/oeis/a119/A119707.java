package irvine.oeis.a119;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.LambdaSequence;

/**
 * A119707 Number of distinct primes appearing in all partitions of n into prime parts.
 * @author Gregory Morse
 */
public class A119707 extends LambdaSequence {

  /** Construct the sequence. */
  public A119707() {
    super(1, n -> Functions.PRIME_PI.z(n).subtract(Predicates.PRIME.is(n - 1) ? 1 : 0));
  }
}
