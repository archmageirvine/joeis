package irvine.oeis.a325;

import irvine.math.partition.SeparablePartitions;
import irvine.oeis.LambdaSequence;

/**
 * A325650 Number of separable partitions of n in which the number of distinct (repeatable) parts is 6.
 * @author Gregory Morse
 */
public class A325650 extends LambdaSequence {

  /** Construct the sequence. */
  public A325650() {
    this(new SeparablePartitions());
  }

  private A325650(final SeparablePartitions counter) {
    super(1, n -> counter.distinct(n, 6));
  }
}
