package irvine.oeis.a338;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.ProgressionPartitionRows;

/**
 * A338616 a(n) is twice the number of parts in all partitions of n into consecutive parts.
 * @author Gregory Morse
 */
public class A338616 extends LambdaSequence {

  /** Construct the sequence. */
  public A338616() {
    super(1, n -> Z.valueOf(ProgressionPartitionRows.sum(n, (p, k) -> 2 * k)));
  }
}
