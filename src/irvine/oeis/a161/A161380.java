package irvine.oeis.a161;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A161380 Triangle read by rows: T(n,k) = 2*k*T(n-1,n-1) + 1 (n &gt;= 0, 0 &lt;= k &lt;= n), with T(0,0) = 1.
 * @author Gregory Morse
 */
public class A161380 extends Triangle {

  /** Construct the sequence. */
  public A161380() {
    setOffset(0);
  }

  @Override
  public Z compute(final int n, final int k) {
    return Z.TWO.multiply(k).multiply(get(Math.toIntExact(Z.valueOf(n).subtract(1).longValueExact()),
      Math.toIntExact(Z.valueOf(n).subtract(1).longValueExact()))).add(1);
  }
}
