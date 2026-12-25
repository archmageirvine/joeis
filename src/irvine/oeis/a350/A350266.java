package irvine.oeis.a350;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A350266 Triangle read by rows. T(n, k) = binomial(n, k) * n! / (n - k + 1)! if k &gt;= 1, if k = 0 then T(n, k) = k^n. T(n, k) for 0 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A350266 extends LambdaTriangle {

  /** Construct the sequence. */
  public A350266() {
    super(0, (n, k) -> k == 0 ? (n == 0 ? Z.ONE : Z.ZERO) : Binomial.binomial(n, k).multiply(Functions.FACTORIAL.z(n)).divide(Functions.FACTORIAL.z(n - k + 1)));
  }
}
