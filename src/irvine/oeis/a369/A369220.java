package irvine.oeis.a369;

import irvine.math.predicate.Predicates;
import irvine.oeis.SelectedPartCompositions;

/**
 * A369220 Number of compositions (ordered partitions) of n into squarefree parts not greater than sqrt(n).
 * @author Gregory Morse
 */
public class A369220 extends SelectedPartCompositions {

  /** Construct the sequence. */
  public A369220() {
    super((n, k) -> (long) k * k <= n && Predicates.SQUARE_FREE.is(k));
  }
}
