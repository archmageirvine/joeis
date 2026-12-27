package irvine.oeis.a273;

import irvine.oeis.triangle.DivisorAggregateRows;

/**
 * A273261 Irregular triangle read by rows: T(n,k) = sum of the elements of the k-th row of the difference table of the divisors of n.
 * @author Gregory Morse
 */
public class A273261 extends DivisorAggregateRows {

  /** Construct the sequence. */
  public A273261() {
    super(1, 1, n -> differenceSummary(n, false, 2));
  }
}
