package irvine.oeis.a144;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A144447 Triangle T(n, k) = T(n-1, k) + T(n, k-1) + T(n-1, k-1) + T(n-2, k-1), with T(n, 1) = T(n, n) = 1, read by rows.
 * @author Gregory Morse
 */
public class A144447 extends Triangle {

  /** Construct the sequence. */
  public A144447() {
    setOffset(1);
  }

  @Override
  public Z compute(final int n, final int k) {
    return k == 0 || k == n ? Z.ONE : get(n - 1, k).add(get(n, k - 1))
      .add(get(n - 1, k - 1)).add(get(n - 2, k - 1));
  }
}
