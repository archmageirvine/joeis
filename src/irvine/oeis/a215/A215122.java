package irvine.oeis.a215;

import irvine.oeis.a214.A214775;

/**
 * A215122 Number T(n,k) of solid standard Young tableaux of shape [[(n-k)*k,k],[n-k]]; triangle T(n,k), n&gt;=0, 0&lt;=k&lt;=n, read by rows.
 * @author Gregory Morse
 */
public class A215122 extends A214775 {

  @Override
  protected long height(final int b, final int c) {
    return (long) b * c;
  }
}
