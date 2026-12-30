package irvine.oeis.a369;

import irvine.math.predicate.Predicates;
import irvine.oeis.LimitedPartCountPartitions;

/**
 * A369917 Number of partitions of n into two distinct arithmetic numbers.
 * @author Gregory Morse
 */
public class A369917 extends LimitedPartCountPartitions {

  /** Construct the sequence. */
  public A369917() {
    super(1, 2, 2, Predicates.ARITHMETIC::is, true);
  }
}
