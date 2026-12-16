package irvine.oeis.a300;

import irvine.math.predicate.Predicates;
import irvine.oeis.SelectedPartCompositions;

/**
 * A300715 Number of compositions (ordered partitions) of n into squares that do not divide n.
 * @author Gregory Morse
 */
public class A300715 extends SelectedPartCompositions {

  /** Construct the sequence. */
  public A300715() {
    super((n, k) -> n % k != 0 && Predicates.SQUARE.is(k));
  }
}
