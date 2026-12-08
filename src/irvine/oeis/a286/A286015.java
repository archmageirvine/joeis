package irvine.oeis.a286;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.ProgressionPartitionRows;

/**
 * A286015 Sum of largest parts of all partitions of n into consecutive parts.
 * @author Gregory Morse
 */
public class A286015 extends LambdaSequence {

  /** Construct the sequence. */
  public A286015() {
    super(1, n -> Z.valueOf(ProgressionPartitionRows.sum(n, (p, k) -> p + k - 1)));
  }
}
