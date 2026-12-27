package irvine.oeis.a112;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A112682
 * @author Gregory Morse
 */
public class A112682 extends Triangle {

  /** Construct the sequence. */
  public A112682() {
    super(1);
  }

  @Override
  protected Z compute(final int n, final int k) {
    if (n == 0) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    for (int j = Math.max(0, k - 1); j < n; j += k + 1) {
      sum = sum.add(get(n - 1, j));
    }
    return sum;
  }
}
