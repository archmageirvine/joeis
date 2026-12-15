package irvine.oeis.a368;

import irvine.math.predicate.Predicates;
import irvine.oeis.SelectedPartCompositions;

/**
 * A368873
 * @author Gregory Morse
 */
public class A368873 extends SelectedPartCompositions {

  /** Construct the sequence. */
  public A368873() {
    super((n, k) -> (long) k * k <= n && !Predicates.PRIME.is(k));
  }
}
