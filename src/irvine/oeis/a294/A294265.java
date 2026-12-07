package irvine.oeis.a294;

import irvine.math.predicate.Predicates;
import irvine.oeis.NondivisorPartPartitions;
import irvine.oeis.a001.A001156;

/**
 * A294265 Number of partitions of n into squares that do not divide n.
 * @author Gregory Morse
 */
public class A294265 extends NondivisorPartPartitions {

  /** Construct the sequence. */
  public A294265() {
    super(d -> Predicates.SQUARE.is(d), false, new A001156());
  }
}
