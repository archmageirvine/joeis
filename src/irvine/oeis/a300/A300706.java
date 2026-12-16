package irvine.oeis.a300;

import irvine.math.predicate.Predicates;
import irvine.oeis.SelectedPartCompositions;

/**
 * A300706 Number of compositions (ordered partitions) of n into squarefree parts that do not divide n.
 * @author Gregory Morse
 */
public class A300706 extends SelectedPartCompositions {

  /** Construct the sequence. */
  public A300706() {
    super((n, k) -> n % k != 0 && Predicates.SQUARE_FREE.is(k));
  }
}
