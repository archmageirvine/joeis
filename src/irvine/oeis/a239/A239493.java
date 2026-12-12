package irvine.oeis.a239;

import irvine.math.partition.SeparablePartitions;
import irvine.oeis.LambdaSequence;

/**
 * A239493 Number of (2,1)-separable partitions of n; see Comments.
 * @author Gregory Morse
 */
public class A239493 extends LambdaSequence {

  /** Construct the sequence. */
  public A239493() {
    this(new SeparablePartitions());
  }

  private A239493(final SeparablePartitions counter) {
    super(1, n -> counter.alternating(n, 2, 1));
  }
}
