package irvine.oeis.a114;

import irvine.oeis.DurfeePartitionStatistics;
import irvine.oeis.DurfeePartitionStatistics.Mode;
import irvine.oeis.LambdaSequence;

/**
 * A114424 Number of partitions of n such that the size of the tail below the Durfee square is equal to the size of the tail to the right of the Durfee square.
 * the tail to the right of the Durfee square.
 * @author Gregory Morse
 */
public class A114424 extends LambdaSequence {

  /** Construct the sequence. */
  public A114424() {
    super(1, new DurfeePartitionStatistics(Mode.BALANCED_TAILS)::a);
  }
}
