package irvine.oeis.a378;

import irvine.math.predicate.Predicates;
import irvine.oeis.DivisorCompositions;

/**
 * A378843 Number of compositions (ordered partitions) of n into distinct squarefree divisors of n.
 * @author Gregory Morse
 */
public class A378843 extends DivisorCompositions {

  /** Construct the sequence. */
  public A378843() {
    super((n, d) -> Predicates.SQUARE_FREE.is(d), true);
  }
}
