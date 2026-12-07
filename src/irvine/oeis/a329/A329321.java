package irvine.oeis.a329;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.ProgressionPartitionRows;

/**
 * A329321 a(n) is the total number of odd parts in all partitions of n into consecutive parts.
 * @author Gregory Morse
 */
public class A329321 extends LambdaSequence {

  /** Construct the sequence. */
  public A329321() {
    super(1, n -> Z.valueOf(ProgressionPartitionRows.sum(n, (p, k) -> (k + (p & 1)) / 2)));
  }
}
