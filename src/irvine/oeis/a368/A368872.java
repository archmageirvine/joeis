package irvine.oeis.a368;

import irvine.math.predicate.Predicates;
import irvine.oeis.SelectedPartCompositions;

/**
 * A368872 Number of compositions (ordered partitions) of n into prime parts not greater than sqrt(n).
 * @author Gregory Morse
 */
public class A368872 extends SelectedPartCompositions {

  /** Construct the sequence. */
  public A368872() {
    super((n, k) -> (long) k * k <= n && Predicates.PRIME.is(k));
  }
}
