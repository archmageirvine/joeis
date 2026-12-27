package irvine.oeis.a323;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A323226 T(n, k) = p(n) - (p(k) - t(k-1)) with t(n) = A000005(|n|) for n != 0 and t(0) = 0, p(n) = A000010(n) for n &gt; 0 and p(0) = 0, for n &gt;= 0 and 0 &lt;= k &lt;= n, triangle read by rows.
 * @author Gregory Morse
 */
public class A323226 extends LambdaTriangle {

  /** Construct the sequence. */
  public A323226() {
    super(0, (n, k) -> (n == 0 ? Z.ZERO : Functions.PHI.z(n)).subtract(k == 0 ? Z.ZERO : Functions.PHI.z(k))
      .add(k == 1 ? Z.ZERO : Functions.SIGMA0.z(Math.abs(k - 1))));
  }
}
