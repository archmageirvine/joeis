package irvine.oeis.a352;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.ProgressionPartitionRows;

/**
 * A352446 Total number of parts in all partitions of n into an even number of consecutive parts.
 * @author Gregory Morse
 */
public class A352446 extends LambdaSequence {

  /** Construct the sequence. */
  public A352446() {
    super(1, n -> Z.valueOf(ProgressionPartitionRows.sum(n, (p, k) -> (k & 1) == 0 ? k : 0)));
  }
}
