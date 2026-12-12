package irvine.oeis.a284;

import irvine.math.predicate.Predicates;
import irvine.oeis.DivisorCompositions;

/**
 * A284463 Number of compositions (ordered partitions) of n into prime divisors of n.
 * @author Gregory Morse
 */
public class A284463 extends DivisorCompositions {

  /** Construct the sequence. */
  public A284463() {
    super((n, d) -> Predicates.PRIME.is(d), false);
  }
}
