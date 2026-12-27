package irvine.oeis.a360;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A360205 Triangle read by rows. T(n, k) = (-1)^(n-k)*(k+1)*binomial(n, k)*pochhammer(1-n, n-k).
 * @author Gregory Morse
 */
public class A360205 extends LambdaTriangle {

  /** Construct the sequence. */
  public A360205() {
    super(0, (n, k) -> k == 0 ? (n == 0 ? Z.ONE : Z.ZERO)
      : Functions.BINOMIAL.z(n, k).multiply(k + 1).multiply(Functions.FALLING_FACTORIAL.z(n - 1, n - k)));
  }
}
