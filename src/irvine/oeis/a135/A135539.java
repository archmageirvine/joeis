package irvine.oeis.a135;

import irvine.oeis.triangle.DivisorAggregateRows;

/**
 * A135539 Triangle read by rows: T(n,k) = number of divisors of n that are &gt;= k.
 * @author Gregory Morse
 */
public class A135539 extends DivisorAggregateRows {

  /** Construct the sequence. */
  public A135539() {
    super(1, 1, n -> divisorThresholds(n));
  }
}
