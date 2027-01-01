package irvine.oeis.a332;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A332963 Number triangle where T(2n,0)=T(2n,2n)=1, T(2n+1,0)=T(2n+1,2n+1)=2 for all n &gt;= 0, and the interior numbers are defined recursively by T(n,k) = (T(n-1,k-1)*T(n-1,k)+1)/T(n-2,k-1) for n &gt; 2, 0 &lt; k &lt;= n.
 * @author Gregory Morse
 */
public class A332963 extends Triangle {

  /** Construct the sequence. */
  public A332963() {
    hasRAM(false);
  }

  @Override
  protected Z compute(final int n, final int k) {
    return k == 0 || k == n ? Z.valueOf(1 + (n & 1)) : get(n - 1, k - 1).multiply(get(n - 1, k)).add(1).divide(get(n - 2, k - 1));
  }
}
