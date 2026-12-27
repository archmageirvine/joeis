package irvine.oeis.a294;

import irvine.oeis.triangle.DivisorAggregateRows;

/**
 * A294721 Irregular triangle read by rows: T(n,k) = n if k is the largest divisor of n &lt;= sqrt(n), otherwise T(n,k) = 0. The first element of column k is in row k^2, n&gt;=1, k&gt;=1.
 * @author Gregory Morse
 */
public class A294721 extends DivisorAggregateRows {

  /** Construct the sequence. */
  public A294721() {
    super(1, 1, n -> markNearSquare(n, n));
  }
}
