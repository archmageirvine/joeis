package irvine.oeis.a281;

import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A281334 Triangle read by rows: T(n, k) = (n - k)*(k + 1)^3 + k, 0 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A281334 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A281334() {
    super(1, 0, 0, (n, k) -> Z.valueOf(n).subtract(k).multiply(Z.valueOf(k).add(1).pow(3)).add(k));
  }
}
