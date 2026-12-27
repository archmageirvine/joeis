package irvine.oeis.a213;

import irvine.math.z.Z;
import irvine.oeis.triangle.DivisorAggregateRows;

/**
 * A213919 Triangle read by rows: T(n,m) = (n/k)^(k-1), where k is the m-th divisor of n, 1 &lt;= m &lt;= tau(n).
 * @author Gregory Morse
 */
public class A213919 extends DivisorAggregateRows {

  /** Construct the sequence. */
  public A213919() {
    super(1, 1, n -> map(divisors(n), d -> Z.valueOf(n).divide(d).pow(d.intValueExact() - 1)));
  }
}
