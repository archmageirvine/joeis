package irvine.oeis.a088;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.LimitedPartCountPartitions;

/**
 * A088918 Number of representations of n as sum of two squares of distinct primes.
 * @author Gregory Morse
 */
public class A088918 extends LimitedPartCountPartitions {

  /** Construct the sequence. */
  public A088918() {
    super(1, 2, 2, k -> Predicates.SQUARE.is(k) && Predicates.PRIME.is(Functions.SQRT.i(k)), true);
  }
}
