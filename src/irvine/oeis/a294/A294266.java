package irvine.oeis.a294;

import irvine.math.predicate.Predicates;
import irvine.oeis.NondivisorPartPartitions;

/**
 * A294266 Number of partitions of n into distinct squares that do not divide n.
 * @author Gregory Morse
 */
public class A294266 extends NondivisorPartPartitions {

  /** Construct the sequence. */
  public A294266() {
    super(d -> Predicates.SQUARE.is(d), true);
  }
}
