package irvine.oeis.a227;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A227342 Expansion of (1 - t)*(1 + t)^x.
 * @author Gregory Morse
 */
public class A227342 extends LambdaTriangle {

  /** Construct the sequence. */
  public A227342() {
    super(0, 0, 0, (n, k) -> n == 0 ? Z.ONE : Functions.STIRLING1.z(n, k).subtract(Functions.STIRLING1.z(n - 1, k).multiply(n)));
  }
}
