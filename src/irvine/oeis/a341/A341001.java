package irvine.oeis.a341;

import irvine.math.predicate.Predicates;
import irvine.oeis.LimitedPartCountPartitions;

/**
 * A341001 Number of partitions of n into 10 distinct nonzero squares.
 * @author Gregory Morse
 */
public class A341001 extends LimitedPartCountPartitions {

  /** Construct the sequence. */
  public A341001() {
    super(385, 10, 10, Predicates.SQUARE::is, true);
  }
}
