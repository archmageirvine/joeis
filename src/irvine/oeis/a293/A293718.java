package irvine.oeis.a293;

import irvine.math.q.Q;
import irvine.oeis.triangle.ExponentialSeriesArray;

/**
 * A293718 Square array A(n,k), n &gt;= 0, k &gt;= 1, read by antidiagonals, where column k is the expansion of e.g.f. exp(Sum_{j=1..k} j*x^j).
 * @author Gregory Morse
 */
public class A293718 extends ExponentialSeriesArray {

  /** Construct the sequence. */
  public A293718() {
    super(0, 0, 1, k -> exp(n -> n == 0 || n > k ? Q.ZERO : new Q(n)));
  }
}
