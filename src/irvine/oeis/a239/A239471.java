package irvine.oeis.a239;

import irvine.math.partition.SeparablePartitions;
import irvine.oeis.LambdaSequence;

/**
 * A239471 Number of 5-separable partitions of n; see Comments.
 * @author Gregory Morse
 */
public class A239471 extends LambdaSequence {

  /** Construct the sequence. */
  public A239471() {
    this(new SeparablePartitions());
  }

  private A239471(final SeparablePartitions counter) {
    super(1, n -> counter.alternating(n, 5, -1));
  }
}
