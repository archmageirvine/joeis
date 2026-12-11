package irvine.oeis.a239;

import irvine.math.partition.SeparablePartitions;
import irvine.oeis.LambdaSequence;

/**
 * A239482 Number of (2,0)-separable partitions of n; see Comments.
 * @author Gregory Morse
 */
public class A239482 extends LambdaSequence {

  /** Construct the sequence. */
  public A239482() {
    this(new SeparablePartitions());
  }

  private A239482(final SeparablePartitions counter) {
    super(3, n -> counter.alternating(n, 2, 0));
  }
}
