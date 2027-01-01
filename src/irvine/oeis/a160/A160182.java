package irvine.oeis.a160;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A160182 Triangle read by rows, 1 / ((-1)*A129184 * A051731 + I), I = Identity matrix.
 * @author Gregory Morse
 */
public class A160182 extends Triangle {

  /** Construct the sequence. */
  public A160182() {
    setOffset(1);
    hasRAM(false);
  }

  @Override
  protected Z compute(final int n, final int k) {
    if (n == k) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    for (int j = k; j < n; ++j) {
      if (n % (j + 1) == 0) {
        sum = sum.add(get(j, k));
      }
    }
    return sum;
  }
}
