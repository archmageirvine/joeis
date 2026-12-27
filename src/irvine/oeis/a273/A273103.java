package irvine.oeis.a273;

import irvine.oeis.triangle.DivisorAggregateRows;

/**
 * A273103 Sum of the elements of the difference triangle of the divisors of n (including the divisors of n).
 * @author Gregory Morse
 */
public class A273103 extends DivisorAggregateRows {

  /** Construct the sequence. */
  public A273103() {
    super(1, 1, n -> differenceSummary(n, false, 1));
  }
}
