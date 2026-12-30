package irvine.oeis.a369;

import irvine.math.predicate.Predicates;
import irvine.oeis.LimitedPartCountPartitions;

/**
 * A369916 Number of partitions of n into two arithmetic numbers.
 * @author Gregory Morse
 */
public class A369916 extends LimitedPartCountPartitions {

  /** Construct the sequence. */
  public A369916() {
    super(1, 2, 2, Predicates.ARITHMETIC::is, false);
  }
}
