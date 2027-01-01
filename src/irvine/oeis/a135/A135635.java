package irvine.oeis.a135;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A135635 Triangle read by rows, constructed by the Pascal rule, with top entry 2, left edge = odd numbers, right edge = squares plus 1.
 * @author Gregory Morse
 */
public class A135635 extends Triangle {

  /** Construct the sequence. */
  public A135635() {
    setOffset(1);
    hasRAM(false);
  }

  @Override
  protected Z compute(final int n, final int k) {
    if (k == n) {
      return Z.valueOf(n + 1).square().add(1);
    }
    return k == 0 ? Z.valueOf(2L * n + 1) : get(n - 1, k - 1).add(get(n - 1, k));
  }
}
