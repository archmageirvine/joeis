package irvine.oeis.a279;

import irvine.math.function.Functions;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A279394 Triangle read by rows, T(n,m) = sigma_{n-m}(m) for n &gt;= 1,  m = 1,2, ..., n.
 * @author Gregory Morse
 */
public class A279394 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A279394() {
    super(1, 1, 1, (n, k) -> Functions.SIGMA.z(n - k, k));
  }
}
