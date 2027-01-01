package irvine.oeis.a140;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A140946 Triangle T(n,k) = (-2)^n*(-1)^k if k&lt;n; T(n,n) = (-1)^(n+1)*A001045(n+1).
 * @author Gregory Morse
 */
public class A140946 extends LambdaTriangle {

  /** Construct the sequence. */
  public A140946() {
    super(0, 0, 0, (n, k) -> n.equals(k) ? Functions.JACOBSTHAL.z(n + 1).multiply((n & 1) == 0 ? 1 : -1) : Z.ONE.shiftLeft(n).multiply(((n + k) & 1) == 0 ? 1 : -1));
  }
}
