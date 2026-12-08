package irvine.oeis.a274;

import irvine.oeis.DurfeePartitionStatistics;
import irvine.oeis.DurfeePartitionStatistics.Mode;
import irvine.oeis.DurfeePartitionStatistics.Weight;
import irvine.oeis.LambdaSequence;

/**
 * A274523 Number of integer partitions of n whose Durfee square has sides of even size.
 * @author Gregory Morse
 */
public class A274523 extends LambdaSequence {

  /** Construct the sequence. */
  public A274523() {
    super(0, new DurfeePartitionStatistics(Mode.ALL, Weight.EVEN_SIDE)::a);
  }
}
