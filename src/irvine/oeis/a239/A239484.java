package irvine.oeis.a239;

import irvine.math.partition.SeparablePartitions;
import irvine.oeis.LambdaSequence;

/**
 * A239484 Number of (4,0)-separable partitions of n; see Comments.
 * @author Gregory Morse
 */
public class A239484 extends LambdaSequence {

  /** Construct the sequence. */
  public A239484() {
    this(new SeparablePartitions());
  }

  private A239484(final SeparablePartitions counter) {
    super(5, n -> counter.alternating(n, 4, 0));
  }
}
