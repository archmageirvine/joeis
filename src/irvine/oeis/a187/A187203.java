package irvine.oeis.a187;

import irvine.oeis.triangle.DivisorAggregateRows;

/**
 * A187203 The bottom entry in the absolute difference triangle of the divisors of n.
 * @author Gregory Morse
 */
public class A187203 extends DivisorAggregateRows {

  /** Construct the sequence. */
  public A187203() {
    super(1, 1, n -> differenceSummary(n, true, 0));
  }
}
