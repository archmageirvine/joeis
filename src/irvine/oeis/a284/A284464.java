package irvine.oeis.a284;

import irvine.math.predicate.Predicates;
import irvine.oeis.DivisorCompositions;

/**
 * A284464 Number of compositions (ordered partitions) of n into squarefree divisors of n.
 * @author Gregory Morse
 */
public class A284464 extends DivisorCompositions {

  /** Construct the sequence. */
  public A284464() {
    super((n, d) -> Predicates.SQUARE_FREE.is(d), false);
  }
}
