package irvine.oeis.a116;

import irvine.oeis.DurfeePartitionStatistics;
import irvine.oeis.DurfeePartitionStatistics.Mode;
import irvine.oeis.DurfeePartitionStatistics.Weight;
import irvine.oeis.LambdaSequence;

/**
 * A116365 Sum of the sizes of the tails below the Durfee squares of all partitions of n.
 * @author Gregory Morse
 */
public class A116365 extends LambdaSequence {

  /** Construct the sequence. */
  public A116365() {
    super(1, new DurfeePartitionStatistics(Mode.ALL, Weight.LEG_AREA)::a);
  }
}
