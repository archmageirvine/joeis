package irvine.oeis.a323;

import irvine.math.partition.PartitionDiagramCounts;
import irvine.oeis.LambdaSequence;

/**
 * A323438 Number of ways to fill a Young diagram with the prime indices of n such that all rows and columns are weakly increasing.
 * @author Gregory Morse
 */
public class A323438 extends LambdaSequence {
  /** Construct the sequence. */
  public A323438() {
    super(1, n -> PartitionDiagramCounts.fillings(n, false, false, false));
  }
}
