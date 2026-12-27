package irvine.oeis.a274;

import irvine.oeis.triangle.DivisorAggregateRows;

/**
 * A274533 Irregular triangle read by rows: T(n,k) = sum of the elements of the k-th column of the absolute difference table of the divisors of n.
 * @author Gregory Morse
 */
public class A274533 extends DivisorAggregateRows {

  /** Construct the sequence. */
  public A274533() {
    super(1, 1, n -> differenceSummary(n, true, 4));
  }
}
