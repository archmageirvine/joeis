package irvine.oeis.a369;

import irvine.math.predicate.Predicates;
import irvine.oeis.SelectedPartCompositions;

/**
 * A369221 Number of compositions (ordered partitions) of n into prime power parts (not including 1) not greater than sqrt(n).
 * @author Gregory Morse
 */
public class A369221 extends SelectedPartCompositions {

  /** Construct the sequence. */
  public A369221() {
    super((n, k) -> (long) k * k <= n && k > 1 && Predicates.PRIME_POWER.is(k));
  }
}
