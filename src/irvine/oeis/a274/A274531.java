package irvine.oeis.a274;

import irvine.oeis.triangle.DivisorAggregateRows;

/**
 * A274531 Irregular triangle read by rows: T(n,k) = sum of the elements of the k-th row of the absolute difference table of the divisors of n.
 * @author Gregory Morse
 */
public class A274531 extends DivisorAggregateRows {

  /** Construct the sequence. */
  public A274531() {
    super(1, 1, n -> differenceSummary(n, true, 2));
  }
}
