package irvine.oeis.a339;

import irvine.math.predicate.Predicates;
import irvine.oeis.RepeatedPartSizePartitions;

/**
 * A339220 Number of partitions of n into squarefree parts where every part appears at least 2 times.
 * @author Gregory Morse
 */
public class A339220 extends RepeatedPartSizePartitions {

  /** Construct the sequence. */
  public A339220() {
    super(n -> Predicates.SQUARE_FREE.is(n));
  }
}
