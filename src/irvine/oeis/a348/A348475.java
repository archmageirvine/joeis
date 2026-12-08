package irvine.oeis.a348;

import irvine.oeis.ConsecutivePartitionRows;
import irvine.oeis.LambdaSequence;

/**
 * A348475 a(n) = Product_{k=1..A003056(n)} prime(T(n,k)), where T(n,k) = k-th term in row n of A235791.
 * @author Gregory Morse
 */
public class A348475 extends LambdaSequence {

  /** Construct the sequence. */
  public A348475() {
    super(1, n -> ConsecutivePartitionRows.aggregate(n, ConsecutivePartitionRows.Statistic.PRODUCT_PRIMES));
  }
}
