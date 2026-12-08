package irvine.oeis.a300;

import irvine.math.predicate.Predicates;
import irvine.oeis.NondivisorPartPartitions;

/**
 * A300586 Number of partitions of n into distinct squarefree parts that do not divide n.
 * @author Gregory Morse
 */
public class A300586 extends NondivisorPartPartitions {

  /** Construct the sequence. */
  public A300586() {
    super(d -> Predicates.SQUARE_FREE.is(d), true);
  }
}
