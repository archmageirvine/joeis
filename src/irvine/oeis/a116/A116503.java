package irvine.oeis.a116;

import irvine.oeis.DurfeePartitionStatistics;
import irvine.oeis.DurfeePartitionStatistics.Mode;
import irvine.oeis.DurfeePartitionStatistics.Weight;
import irvine.oeis.LambdaSequence;

/**
 * A116503 Sum of the areas of the Durfee squares of all partitions of n.
 * @author Gregory Morse
 */
public class A116503 extends LambdaSequence {

  /** Construct the sequence. */
  public A116503() {
    super(1, new DurfeePartitionStatistics(Mode.ALL, Weight.SQUARE_AREA)::a);
  }
}
