package irvine.oeis.a215;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A215559 Smallest n-digit noncomposite number (written in base 2) with maximum base-2 digit sum.
 * @author Gregory Morse
 */
public class A215559 extends Sequence1 {

  private int mN = 0;

  private Z search(final Z prefix, final int left, final int zeros) {
    if (left == 0) {
      final Z p = prefix.multiply2().add(1);
      return p.isProbablePrime() ? p : null;
    }
    if (zeros > 0) {
      final Z p = search(prefix.multiply2(), left - 1, zeros - 1);
      if (p != null) {
        return p;
      }
    }
    return left > zeros ? search(prefix.multiply2().add(1), left - 1, zeros) : null;
  }

  @Override
  public Z next() {
    if (++mN == 1) {
      return Z.ONE;
    }
    for (int zeros = 0; zeros <= mN - 2; ++zeros) {
      final Z p = search(Z.ONE, mN - 2, zeros);
      if (p != null) {
        return new Z(p.toString(2));
      }
    }
    throw new UnsupportedOperationException();
  }
}
