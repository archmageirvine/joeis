package irvine.oeis.a119;

import irvine.oeis.triangle.DivisorAggregateRows;

/**
 * A119585 Triangle where n-th row is (1,2,3,...n) arranged first by number of divisors and then numerically (among those integers with the same number of divisors).
 * @author Gregory Morse
 */
public class A119585 extends DivisorAggregateRows {

  /** Construct the sequence. */
  public A119585() {
    super(1, 1, n -> sortedByTau(n));
  }
}
