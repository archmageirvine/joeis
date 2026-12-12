package irvine.oeis.a325;

import irvine.math.partition.SeparablePartitions;
import irvine.oeis.LambdaSequence;

/**
 * A325647 Number of separable partitions of n in which the number of distinct (repeatable) parts is 3.
 * @author Gregory Morse
 */
public class A325647 extends LambdaSequence {

  /** Construct the sequence. */
  public A325647() {
    this(new SeparablePartitions());
  }

  private A325647(final SeparablePartitions counter) {
    super(1, n -> counter.distinct(n, 3));
  }
}
