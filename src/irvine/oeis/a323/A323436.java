package irvine.oeis.a323;

import irvine.math.partition.PartitionDiagramCounts;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A323436 Number of plane partitions whose parts are the prime indices of n.
 * @author Gregory Morse
 */
public class A323436 extends LambdaSequence {
  /** Construct the sequence. */
  public A323436() {
    super(0, n -> n == 0 ? Z.ONE : PartitionDiagramCounts.fillings(n, true, false, false));
  }
}
