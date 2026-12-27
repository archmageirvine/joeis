package irvine.oeis.a214;

import irvine.math.z.Z;
import irvine.oeis.triangle.DivisorAggregateRows;

/**
 * A214845 Triangle read by rows: T(n,m) =(n/k)^(k-1) mod k, where k is the m-th divisor of n, 1 &lt;= m &lt;= tau(n).
 * @author Gregory Morse
 */
public class A214845 extends DivisorAggregateRows {

  /** Construct the sequence. */
  public A214845() {
    super(1, 1, n -> map(divisors(n), d -> Z.valueOf(n).divide(d).modPow(d.subtract(1), d)));
  }
}
