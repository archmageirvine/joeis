package irvine.oeis.a118;

import irvine.oeis.DurfeePartitionStatistics;
import irvine.oeis.DurfeePartitionStatistics.Mode;
import irvine.oeis.LambdaSequence;

/**
 * A118199 Number of partitions of n having no parts equal to the size of their Durfee squares.
 * @author Gregory Morse
 */
public class A118199 extends LambdaSequence {

  /** Construct the sequence. */
  public A118199() {
    super(0, new DurfeePartitionStatistics(Mode.NO_SIDE_PART)::a);
  }
}
