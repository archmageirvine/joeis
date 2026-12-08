package irvine.oeis.a348;

import irvine.oeis.ConsecutivePartitionRows;
import irvine.oeis.LambdaSequence;

/**
 * A348642 a(n) = Product_{k=1..A003056(n)} prime(k)^T(n,k), with row n of T = row n of A237591.
 * @author Gregory Morse
 */
public class A348642 extends LambdaSequence {

  /** Construct the sequence. */
  public A348642() {
    super(1, n -> ConsecutivePartitionRows.aggregate(n, ConsecutivePartitionRows.Statistic.PRIME_POWERS));
  }
}
