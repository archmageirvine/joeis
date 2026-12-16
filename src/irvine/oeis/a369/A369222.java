package irvine.oeis.a369;

import irvine.math.predicate.Predicates;
import irvine.oeis.SelectedPartCompositions;

/**
 * A369222 Number of compositions (ordered partitions) of n into powers of 2 not greater than sqrt(n).
 * @author Gregory Morse
 */
public class A369222 extends SelectedPartCompositions {

  /** Construct the sequence. */
  public A369222() {
    super((n, k) -> (long) k * k <= n && Predicates.POWER_OF_TWO.is(k));
  }
}
