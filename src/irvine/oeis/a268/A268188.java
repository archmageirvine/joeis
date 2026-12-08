package irvine.oeis.a268;

import irvine.oeis.DurfeePartitionStatistics;
import irvine.oeis.DurfeePartitionStatistics.Mode;
import irvine.oeis.DurfeePartitionStatistics.Weight;
import irvine.oeis.LambdaSequence;

/**
 * A268188 Sum of the sizes of the Durfee squares of all no-leg partitions of n (or of all no-arm partitions of n).
 * @author Gregory Morse
 */
public class A268188 extends LambdaSequence {

  /** Construct the sequence. */
  public A268188() {
    super(1, new DurfeePartitionStatistics(Mode.NO_LEG, Weight.SIDE)::a);
  }
}
