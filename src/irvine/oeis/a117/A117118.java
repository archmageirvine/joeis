package irvine.oeis.a117;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.ProgressionPartitionRows;

/**
 * A117118 Number of partitions of n into consecutive parts containing no binary powers.
 * @author Gregory Morse
 */
public class A117118 extends LambdaSequence {

  /** Construct the sequence. */
  public A117118() {
    super(1, n -> Z.valueOf(ProgressionPartitionRows.sum(n, (p, k) -> Long.highestOneBit(p + k - 1) < p ? 1 : 0)));
  }
}
