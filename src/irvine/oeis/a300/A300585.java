package irvine.oeis.a300;

import irvine.math.predicate.Predicates;
import irvine.oeis.NondivisorPartPartitions;

/**
 * A300585 Number of partitions of n into squarefree parts that do not divide n.
 * @author Gregory Morse
 */
public class A300585 extends NondivisorPartPartitions {

  /** Construct the sequence. */
  public A300585() {
    super(d -> Predicates.SQUARE_FREE.is(d), false);
  }
}
