package irvine.oeis.a334;

import irvine.math.q.Q;
import irvine.oeis.triangle.ExponentialSeriesArray;

/**
 * A334561 Square array A(n,k), n &gt;= 0, k &gt;= 1, read by antidiagonals downwards, where column k is the expansion of e.g.f. exp(-Sum_{j=1..k} x^j).
 * @author Gregory Morse
 */
public class A334561 extends ExponentialSeriesArray {

  /** Construct the sequence. */
  public A334561() {
    super(0, 0, 1, k -> exp(n -> n == 0 || n > k ? Q.ZERO : Q.NEG_ONE));
  }
}
