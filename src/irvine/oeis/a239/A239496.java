package irvine.oeis.a239;

import irvine.math.partition.SeparablePartitions;
import irvine.oeis.LambdaSequence;

/**
 * A239496 Number of (5,1)-separable partitions of n; see Comments.
 * @author Gregory Morse
 */
public class A239496 extends LambdaSequence {

  /** Construct the sequence. */
  public A239496() {
    this(new SeparablePartitions());
  }

  private A239496(final SeparablePartitions counter) {
    super(1, n -> counter.alternating(n, 5, 1));
  }
}
