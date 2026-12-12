package irvine.oeis.a325;

import irvine.math.partition.SeparablePartitions;
import irvine.oeis.LambdaSequence;

/**
 * A325535 Number of inseparable partitions of n; see Comments.
 * @author Gregory Morse
 */
public class A325535 extends LambdaSequence {

  /** Construct the sequence. */
  public A325535() {
    super(0, new SeparablePartitions()::inseparable);
  }
}
