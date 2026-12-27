package irvine.oeis.a273;

import irvine.oeis.triangle.DivisorAggregateRows;

/**
 * A273262 Irregular triangle read by rows: T(n,k) = sum of the elements of the k-th antidiagonal of the difference table of the divisors of n.
 * @author Gregory Morse
 */
public class A273262 extends DivisorAggregateRows {

  /** Construct the sequence. */
  public A273262() {
    super(1, 1, n -> differenceSummary(n, false, 3));
  }
}
