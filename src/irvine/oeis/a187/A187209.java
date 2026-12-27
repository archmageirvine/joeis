package irvine.oeis.a187;

import irvine.oeis.triangle.DivisorAggregateRows;

/**
 * A187209 Sum of all terms of triangle of absolute differences of the divisors of n.
 * @author Gregory Morse
 */
public class A187209 extends DivisorAggregateRows {

  /** Construct the sequence. */
  public A187209() {
    super(1, 1, n -> differenceSummary(n, true, 1));
  }
}
