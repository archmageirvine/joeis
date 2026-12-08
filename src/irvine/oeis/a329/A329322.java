package irvine.oeis.a329;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.ProgressionPartitionRows;

/**
 * A329322 a(n) is the total number of even parts in all partitions of n into consecutive parts.
 * @author Gregory Morse
 */
public class A329322 extends LambdaSequence {

  /** Construct the sequence. */
  public A329322() {
    super(1, n -> Z.valueOf(ProgressionPartitionRows.sum(n, (p, k) -> (k + 1 - (p & 1)) / 2)));
  }
}
