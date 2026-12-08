package irvine.oeis.a348;

import irvine.oeis.ConsecutivePartitionRows;
import irvine.oeis.LambdaSequence;

/**
 * A348473 a(n) = Sum_{k=1..A003056(n)} 2^(T(n,k)-1), where T(n,k) = k-th term in row n of A235791.
 * @author Gregory Morse
 */
public class A348473 extends LambdaSequence {

  /** Construct the sequence. */
  public A348473() {
    super(1, n -> ConsecutivePartitionRows.aggregate(n, ConsecutivePartitionRows.Statistic.SUM_POWERS));
  }
}
