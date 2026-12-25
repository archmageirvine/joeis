package irvine.oeis.a323;

import irvine.math.partition.PartitionDiagramCounts;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A323437 Number of semistandard Young tableaux whose entries are the prime indices of n.
 * @author Gregory Morse
 */
public class A323437 extends LambdaSequence {
  /** Construct the sequence. */
  public A323437() {
    super(0, n -> n == 0 ? Z.ONE : PartitionDiagramCounts.fillings(n, false, false, true));
  }
}
