package irvine.oeis.a368;

import irvine.math.predicate.Predicates;
import irvine.oeis.SelectedPartCompositions;

/**
 * A368872
 * @author Gregory Morse
 */
public class A368872 extends SelectedPartCompositions {

  /** Construct the sequence. */
  public A368872() {
    super((n, k) -> (long) k * k <= n && Predicates.PRIME.is(k));
  }
}
