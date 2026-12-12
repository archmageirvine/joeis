package irvine.oeis.a284;

import irvine.math.predicate.Predicates;
import irvine.oeis.DivisorCompositions;

/**
 * A284839 Number of compositions (ordered partitions) of n into prime power divisors of n (including 1).
 * @author Gregory Morse
 */
public class A284839 extends DivisorCompositions {

  /** Construct the sequence. */
  public A284839() {
    super((n, d) -> d == 1 || Predicates.PRIME_POWER.is(d), false);
  }
}
