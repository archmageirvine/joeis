package irvine.oeis.a142;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A142595 Triangle T(n,k) = 2*T(n-1, k-1) + 2*T(n-1, k), read by rows.
 * @author Gregory Morse
 */
public class A142595 extends Triangle {

  /** Construct the sequence. */
  public A142595() {
    setOffset(1);
    hasRAM(false);
  }

  @Override
  protected Z compute(final int n, final int k) {
    return k == 0 || k == n ? Z.ONE : get(n - 1, k - 1).add(get(n - 1, k)).multiply2();
  }
}
