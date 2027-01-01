package irvine.oeis.a382;

import irvine.math.z.Z;
import irvine.oeis.a102.A102365;
import irvine.oeis.triangle.Triangle;

/**
 * A382629 Triangle T(n,k), n &gt;= 0, 0 &lt;= k &lt;= n, read by rows, where T(n,k) = (n-k)*T(n-1,k-1) + 2*(k+1)*T(n-1,k) + A102365(n,k) with T(n,k) = 0 if k &lt; 0 or k &gt; n.
 * @author Gregory Morse
 */
public class A382629 extends Triangle {

  private final A102365 mA = new A102365();

  /** Construct the sequence. */
  public A382629() {
    hasRAM(false);
  }

  @Override
  protected Z compute(final int n, final int k) {
    return get(n - 1, k - 1).multiply(n - k).add(get(n - 1, k).multiply(2L * (k + 1))).add(mA.next());
  }
}
