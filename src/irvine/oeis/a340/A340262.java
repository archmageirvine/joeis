package irvine.oeis.a340;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A340262 T(n, k) = multinomial(n + k/2; n, k/2) if k is even else 0. Triangle read by rows, for 0 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A340262 extends LambdaTriangle {

  /** Construct the sequence. */
  public A340262() {
    super(0, (n, k) -> (k & 1) == 0 ? Functions.BINOMIAL.z(n + k / 2, k / 2) : Z.ZERO);
  }
}
