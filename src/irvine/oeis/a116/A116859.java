package irvine.oeis.a116;

import irvine.oeis.DurfeePartitionStatistics;
import irvine.oeis.DurfeePartitionStatistics.Mode;
import irvine.oeis.DurfeePartitionStatistics.Weight;
import irvine.oeis.LambdaSequence;

/**
 * A116859 Sum of the sizes of the Durfee squares of all partitions of n into distinct parts.
 * @author Gregory Morse
 */
public class A116859 extends LambdaSequence {

  /** Construct the sequence. */
  public A116859() {
    super(1, new DurfeePartitionStatistics(Mode.DISTINCT, Weight.SIDE)::a);
  }
}
