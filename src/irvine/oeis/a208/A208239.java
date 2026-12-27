package irvine.oeis.a208;

import irvine.oeis.triangle.DivisorAggregateRows;

/**
 * A208239 Triangle read by rows: T(n,m) = n + k - n/k, where k is the m-th divisor of n; 1 &lt;= m &lt;= tau(n).
 * @author Gregory Morse
 */
public class A208239 extends DivisorAggregateRows {

  /** Construct the sequence. */
  public A208239() {
    super(1, 1, n -> map(divisors(n), d -> d.add(n - n / d.longValueExact())));
  }
}
