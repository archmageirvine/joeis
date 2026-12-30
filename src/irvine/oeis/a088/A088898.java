package irvine.oeis.a088;

import irvine.math.z.Z;

/**
 * A088898 T(n,k) = number of ordered pairs of integers (x,y) with x^2/n^2 + y^2/k^2 &lt; 1, 1&lt;=k&lt;=n; triangular array, read by rows.
 * @author Gregory Morse
 */
public class A088898 extends A088897 {

  @Override
  public Z triangleElement(final int n, final int k) {
    return count(n, k, true);
  }
}
