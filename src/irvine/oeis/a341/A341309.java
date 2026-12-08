package irvine.oeis.a341;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.ProgressionPartitionRows;

/**
 * A341309 Sum of odd divisors of n that are &lt;= A003056(n).
 * @author Gregory Morse
 */
public class A341309 extends LambdaSequence {

  /** Construct the sequence. */
  public A341309() {
    super(1, n -> Z.valueOf(ProgressionPartitionRows.sum(n, (p, k) -> (k & 1) == 1 ? k : 0)));
  }
}
