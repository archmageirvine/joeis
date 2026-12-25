package irvine.oeis.a093;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A093850 Triangle T(n,k) = 10^(n-1) -1 + k*floor(9*10^(n-1)/(n+1)), with 1 &lt;= r &lt;= n, read by rows.
 * @author Gregory Morse
 */
public class A093850 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A093850() {
    super(1, 1, 1, (n, k) -> Z.valueOf(10).pow(Z.valueOf(n).subtract(1)).subtract(1).add(new Q(Z.valueOf(10).pow(Z.valueOf(n).subtract(1)).multiply(9), Z.valueOf(n).add(1)).floor().multiply(k)));
  }
}
