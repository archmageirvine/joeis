package irvine.oeis.a294;

import irvine.math.predicate.Predicates;
import irvine.oeis.DivisorCompositions;

/**
 * A294105 Number of compositions (ordered partitions) of n into squares dividing n.
 * @author Gregory Morse
 */
public class A294105 extends DivisorCompositions {

  /** Construct the sequence. */
  public A294105() {
    super((n, d) -> Predicates.SQUARE.is(d), false);
  }
}
