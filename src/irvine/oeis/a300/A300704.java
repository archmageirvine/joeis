package irvine.oeis.a300;

import irvine.math.predicate.Predicates;
import irvine.oeis.SelectedPartCompositions;

/**
 * A300704 Number of compositions (ordered partitions) of n into prime power parts (not including 1) that do not divide n.
 * @author Gregory Morse
 */
public class A300704 extends SelectedPartCompositions {

  /** Construct the sequence. */
  public A300704() {
    super((n, k) -> n % k != 0 && k > 1 && Predicates.PRIME_POWER.is(k));
  }
}
