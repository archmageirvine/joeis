package irvine.oeis.a375;

import irvine.math.predicate.Predicates;
import irvine.oeis.PartitionStatisticsSequence;

/**
 * A375731 a(n) is the number of partitions of n having a square number of parts whose sum of squares is a square.
 * @author Gregory Morse
 */
public class A375731 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A375731() {
    super(0, true, p -> Predicates.SQUARE.is(p.length) && Predicates.SQUARE.is(squares(p)));
  }
}
