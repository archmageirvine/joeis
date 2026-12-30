package irvine.oeis.a357;

import irvine.math.predicate.Predicates;
import irvine.oeis.LimitedPartCountPartitions;

/**
 * A357069 Number of partitions of n into at most 4 distinct positive squares.
 * @author Gregory Morse
 */
public class A357069 extends LimitedPartCountPartitions {

  /** Construct the sequence. */
  public A357069() {
    super(0, 0, 4, Predicates.SQUARE::is, true);
  }
}
