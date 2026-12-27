package irvine.oeis.a348;

import irvine.oeis.triangle.DivisorAggregateRows;

/**
 * A348390 Irregular triangle read by rows: for n &gt;= 2 the row members a(n, m) give the proper divisors of k, followed by the multiples of k larger than k and not exceeding n, for k = 1, 2, ..., n.
 * @author Gregory Morse
 */
public class A348390 extends DivisorAggregateRows {

  /** Construct the sequence. */
  public A348390() {
    super(2, 2, n -> divisorMultipleRow(n));
  }
}
