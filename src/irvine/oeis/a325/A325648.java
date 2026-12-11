package irvine.oeis.a325;

import irvine.math.partition.SeparablePartitions;
import irvine.oeis.LambdaSequence;

/**
 * A325648 Number of separable partitions of n in which the number of distinct (repeatable) parts is 4.
 * @author Gregory Morse
 */
public class A325648 extends LambdaSequence {

  /** Construct the sequence. */
  public A325648() {
    this(new SeparablePartitions());
  }

  private A325648(final SeparablePartitions counter) {
    super(1, n -> counter.distinct(n, 4));
  }
}
