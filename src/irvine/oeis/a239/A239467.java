package irvine.oeis.a239;

import irvine.math.partition.SeparablePartitions;
import irvine.oeis.LambdaSequence;

/**
 * A239467 Number of 1-separable partitions of n; see Comments.
 * @author Gregory Morse
 */
public class A239467 extends LambdaSequence {

  /** Construct the sequence. */
  public A239467() {
    this(new SeparablePartitions());
  }

  private A239467(final SeparablePartitions counter) {
    super(1, n -> counter.alternating(n, 1, -1));
  }
}
