package irvine.oeis.a273;

import irvine.oeis.triangle.DivisorAggregateRows;

/**
 * A273263 Irregular triangle read by rows: T(n,k) is the sum of the elements of the k-th column of the difference table of the divisors of n.
 * @author Gregory Morse
 */
public class A273263 extends DivisorAggregateRows {

  /** Construct the sequence. */
  public A273263() {
    super(1, 1, n -> differenceSummary(n, false, 4));
  }
}
