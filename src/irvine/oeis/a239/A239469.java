package irvine.oeis.a239;

import irvine.math.partition.SeparablePartitions;
import irvine.oeis.LambdaSequence;

/**
 * A239469 Number of 3-separable partitions of n; see Comments.
 * @author Gregory Morse
 */
public class A239469 extends LambdaSequence {

  /** Construct the sequence. */
  public A239469() {
    this(new SeparablePartitions());
  }

  private A239469(final SeparablePartitions counter) {
    super(1, n -> counter.alternating(n, 3, -1));
  }
}
