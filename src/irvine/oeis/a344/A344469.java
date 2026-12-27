package irvine.oeis.a344;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A344469 Triangle read by rows: T(n, k) (0 &lt;= k &lt;= n) = [x^k] x^n * n! * [t^n] x*(1 + t)/(x*exp(-t) - t).
 * @author Gregory Morse
 */
public class A344469 extends LambdaTriangle {

  /** Construct the sequence. */
  public A344469() {
    super(0, (n, k) -> k == 0 ? Functions.FACTORIAL.z(n)
      : Z.valueOf(n - k + 1).pow(k - 1).multiply(Functions.FALLING_FACTORIAL.z(n, n - k)).multiply(n + 1));
  }
}
