package irvine.oeis.a369;

import irvine.math.predicate.Predicates;
import irvine.oeis.SelectedPartCompositions;

/**
 * A369341 Number of compositions (ordered partitions) of n into triangular numbers not greater than sqrt(n).
 * @author Gregory Morse
 */
public class A369341 extends SelectedPartCompositions {

  /** Construct the sequence. */
  public A369341() {
    super((n, k) -> (long) k * k <= n && Predicates.TRIANGULAR.is(k));
  }
}
