package irvine.oeis.a355;

import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A355564 Triangle read by rows: T(n,k) = n*(1+2*k) - k*(1+k), n &gt;= 1, 0 &lt;= k &lt;= n-1.
 * @author Gregory Morse
 */
public class A355564 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A355564() {
    super(1, 1, 0, (n, k) -> Z.TWO.multiply(k).add(1).multiply(n).subtract(Z.ONE.add(k).multiply(k)));
  }
}
