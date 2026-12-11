package irvine.oeis.a295;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.ExponentialSeriesArray;

/**
 * A295343 Square array A(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals, where column k is the expansion of e.g.f. exp(-Sum_{j=1..k} x^j/j!).
 * @author Gregory Morse
 */
public class A295343 extends ExponentialSeriesArray {

  /** Construct the sequence. */
  public A295343() {
    super(0, 0, 0,
      k -> exp(n -> n == 0 || n > k ? Q.ZERO : new Q(Z.NEG_ONE, Functions.FACTORIAL.z(n))));
  }
}
