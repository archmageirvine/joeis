package irvine.oeis.a300;

import irvine.math.predicate.Predicates;
import irvine.oeis.SelectedPartCompositions;

/**
 * A300703 Number of compositions (ordered partitions) of n into prime parts that do not divide n.
 * @author Gregory Morse
 */
public class A300703 extends SelectedPartCompositions {

  /** Construct the sequence. */
  public A300703() {
    super((n, k) -> n % k != 0 && Predicates.PRIME.is(k));
  }
}
