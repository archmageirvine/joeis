package irvine.oeis.a239;

import irvine.math.partition.SeparablePartitions;
import irvine.oeis.LambdaSequence;

/**
 * A239485 Number of (5,0)-separable partitions of n; see Comments.
 * @author Gregory Morse
 */
public class A239485 extends LambdaSequence {

  /** Construct the sequence. */
  public A239485() {
    this(new SeparablePartitions());
  }

  private A239485(final SeparablePartitions counter) {
    super(6, n -> counter.alternating(n, 5, 0));
  }
}
