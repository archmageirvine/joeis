package irvine.oeis.a160;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A160464 The Eta triangle.
 * @author Gregory Morse
 */
public class A160464 extends Triangle {

  private final A160465 mFirst = new A160465();
  private Z mScale = Z.ONE;

  /** Construct the sequence. */
  public A160464() {
    setOffset(2);
    hasRAM(false);
  }

  @Override
  protected Z compute(final int n, final int k) {
    if (k == 0) {
      if (n > 0) {
        mScale = Integer.bitCount(n + 1) == 1 ? Z.TWO : Z.ONE;
      }
      return mFirst.next();
    }
    final long b = n + 1L;
    return get(n - 1, k).multiply(b * b).subtract(get(n - 1, k - 1)).multiply(mScale);
  }
}
