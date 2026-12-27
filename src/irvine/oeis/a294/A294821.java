package irvine.oeis.a294;

import irvine.oeis.triangle.DivisorAggregateRows;

/**
 * A294821 Irregular triangle read by rows: T(n,k) = 1 if k is the largest divisor of n &lt;= sqrt(n), otherwise T(n,k) = 0. With n &gt;= 1, and 1 &lt;= k &lt;= A000196(n).
 * @author Gregory Morse
 */
public class A294821 extends DivisorAggregateRows {

  /** Construct the sequence. */
  public A294821() {
    super(1, 1, n -> markNearSquare(n, 1));
  }
}
