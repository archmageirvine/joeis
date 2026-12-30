package irvine.oeis.a101;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A101224 Triangle, read by rows, where T(n,1) = n^2-n+1 for n&gt;=1 and T(n,k) = (n-k+1)*floor( (T(n,k-1)-1)/(n-k+1) ) for 1&lt;k&lt;=n; related to the Flavius sieve (A000960).
 * @author Gregory Morse
 */
public class A101224 extends Triangle {

  /** Construct the sequence. */
  public A101224() {
    setOffset(1);
  }

  @Override
  protected Z compute(final int n, final int k) {
    if (k == 0) {
      return Z.valueOf(n * (n + 1L) + 1);
    }
    final long d = n - k + 1;
    return get(n, k - 1).subtract(1).divide(d).multiply(d);
  }
}
