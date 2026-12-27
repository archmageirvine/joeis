package irvine.oeis.a272;

import irvine.oeis.triangle.DivisorAggregateRows;

/**
 * A272025 Irregular triangle read by rows, n &gt;= 1, 1 &lt;= k &lt;= A038548(n), in which T(n,k) is the sum of the k-th pair of conjugate divisors of n, or T(n,k) is the central divisor of n if such a pair does not exist.
 * @author Gregory Morse
 */
public class A272025 extends DivisorAggregateRows {

  /** Construct the sequence. */
  public A272025() {
    super(1, 1, n -> pairedSums(n, false));
  }
}
