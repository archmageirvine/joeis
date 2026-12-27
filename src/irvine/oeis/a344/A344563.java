package irvine.oeis.a344;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A344563 T(n, k) = binomial(n - 1, k - 1) * binomial(n, k) * 2^k, T(0, 0) = 1. Triangle read by rows, T(n, k) for 0 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A344563 extends LambdaTriangle {

  /** Construct the sequence. */
  public A344563() {
    super(0, (n, k) -> n == 0 ? Z.ONE : Binomial.binomial(n - 1, k - 1).multiply(Binomial.binomial(n, k)).shiftLeft(k));
  }
}
