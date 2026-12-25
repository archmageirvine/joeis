package irvine.oeis.a363;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A363041 Triangle read by rows: T(n,k) = Stirling2(n+1,k)/binomial(k+1,2) if n-k is even, else 0 (1 &lt;= k &lt;= n).
 * @author Gregory Morse
 */
public class A363041 extends LambdaTriangle {

  /** Construct the sequence. */
  public A363041() {
    super(1, 1, 1, (n, k) -> ((n - k) & 1) == 0 ? Functions.STIRLING2.z(n + 1, k).divide(Binomial.binomial(k + 1, 2)) : Z.ZERO);
  }
}
