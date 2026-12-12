package irvine.oeis.a284;

import irvine.math.predicate.Predicates;
import irvine.oeis.DivisorCompositions;

/**
 * A284465 Number of compositions (ordered partitions) of n into prime power divisors of n (not including 1).
 * @author Gregory Morse
 */
public class A284465 extends DivisorCompositions {

  /** Construct the sequence. */
  public A284465() {
    super((n, d) -> d > 1 && Predicates.PRIME_POWER.is(d), false);
  }
}
