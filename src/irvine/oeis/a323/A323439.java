package irvine.oeis.a323;

import irvine.math.partition.PartitionDiagramCounts;
import irvine.oeis.LambdaSequence;

/**
 * A323439 Number of ways to fill a Young diagram with the prime indices of n such that all rows and columns are strictly increasing.
 * @author Gregory Morse
 */
public class A323439 extends LambdaSequence {
  /** Construct the sequence. */
  public A323439() {
    super(1, n -> PartitionDiagramCounts.fillings(n, false, true, true));
  }
}
