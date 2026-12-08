package irvine.oeis.a319;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.ProgressionPartitionRows;

/**
 * A319895 a(n) is the number of partitions of n into consecutive parts, plus the total number of parts in those partitions.
 * partitions.
 * @author Gregory Morse
 */
public class A319895 extends LambdaSequence {

  /** Construct the sequence. */
  public A319895() {
    super(1, n -> Z.valueOf(ProgressionPartitionRows.sum(n, (p, k) -> k + 1)));
  }
}
