package irvine.oeis.a293;

import irvine.math.q.Q;
import irvine.oeis.triangle.ExponentialSeriesArray;

/**
 * A293530 Square array A(n,k), n &gt;= 0, k &gt;= 1, read by antidiagonals, where column k is the expansion of e.g.f. 1/Product_{j &gt; 0, j mod k &gt; 0} exp(x^j).
 * @author Gregory Morse
 */
public class A293530 extends ExponentialSeriesArray {

  /** Construct the sequence. */
  public A293530() {
    super(0, 0, 1, k -> exp(n -> n % k == 0 ? Q.ZERO : Q.NEG_ONE));
  }
}
