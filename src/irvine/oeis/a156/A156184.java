package irvine.oeis.a156;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A156184 A generalized recursion triangle sequence : m=1; t(n,k)=(k + m - 1)*t(n - 1, k, m) + (m*n - k + 1 - m)*t(n - 1, k - 1, m).
 * @author Gregory Morse
 */
public class A156184 extends Triangle {

  @Override
  protected Z compute(final int n, final int k) {
    return k == 0 || n == k ? Z.ONE : get(n - 1, k).multiply(k).add(get(n - 1, k - 1).multiply(n - k));
  }
}
