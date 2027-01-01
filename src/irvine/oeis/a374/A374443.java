package irvine.oeis.a374;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A374443 Triangle read by rows: T(n, k) = rad(gcd(n, k)) for n &gt; 0 and 0 &lt;= k &lt;= n, T(0, 0) = 1, where rad = A007947 and gcd = A109004.
 * @author Gregory Morse
 */
public class A374443 extends LambdaTriangle {

  /** Construct the sequence. */
  public A374443() {
    super(0, (n, k) -> n == 0 ? Z.ONE : Functions.RAD.z(Functions.GCD.l(n, k)));
  }
}
