package irvine.oeis.a360;

import irvine.math.function.Functions;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A360651 Triangle T(n, m) = (n - m + 1)*C(2*n + 1, m)*C(2*n - m + 2, n - m + 1)/(2*n - m + 2).
 * @author Gregory Morse
 */
public class A360651 extends LambdaTriangle {

  /** Construct the sequence. */
  public A360651() {
    super(0, (n, k) -> Functions.BINOMIAL.z(n, k).multiply(Functions.BINOMIAL.z(2L * n + 1, n)));
  }
}
