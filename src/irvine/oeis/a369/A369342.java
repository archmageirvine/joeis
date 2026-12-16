package irvine.oeis.a369;

import irvine.math.predicate.Predicates;
import irvine.oeis.SelectedPartCompositions;

/**
 * A369342 Number of compositions (ordered partitions) of n into squares not greater than sqrt(n).
 * @author Gregory Morse
 */
public class A369342 extends SelectedPartCompositions {

  /** Construct the sequence. */
  public A369342() {
    super((n, k) -> (long) k * k <= n && Predicates.SQUARE.is(k));
  }
}
