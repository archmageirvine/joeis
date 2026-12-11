package irvine.oeis.a294;

import irvine.math.predicate.Predicates;
import irvine.oeis.DivisorCompositions;

/**
 * A294335 Number of compositions (ordered partitions) of n into cubes dividing n.
 * @author Gregory Morse
 */
public class A294335 extends DivisorCompositions {

  /** Construct the sequence. */
  public A294335() {
    super((n, d) -> Predicates.CUBE.is(d), false);
  }
}
