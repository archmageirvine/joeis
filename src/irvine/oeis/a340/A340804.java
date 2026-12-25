package irvine.oeis.a340;

import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A340804 Triangle read by rows: T(n, k) = 1 + k*(n - 1) + (2*k - n - 1)*(k mod 2) with 0 &lt; k &lt;= n.
 * @author Gregory Morse
 */
public class A340804 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A340804() {
    super(1, 1, 1, (n, k) -> Z.valueOf(n).subtract(1).multiply(k).add(1).add(Z.TWO.multiply(k).subtract(n).subtract(1).multiply(Z.valueOf(k).mod(Z.TWO))));
  }
}
