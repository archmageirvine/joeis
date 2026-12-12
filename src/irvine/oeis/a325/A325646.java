package irvine.oeis.a325;

import irvine.math.partition.SeparablePartitions;
import irvine.oeis.LambdaSequence;

/**
 * A325646 Number of separable partitions of n in which the number of distinct (repeatable) parts is 2.
 * @author Gregory Morse
 */
public class A325646 extends LambdaSequence {

  /** Construct the sequence. */
  public A325646() {
    this(new SeparablePartitions());
  }

  private A325646(final SeparablePartitions counter) {
    super(1, n -> counter.distinct(n, 2));
  }
}
