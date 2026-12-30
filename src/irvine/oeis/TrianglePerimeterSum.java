package irvine.oeis;

import irvine.math.z.Z;

/**
 * Sum a weight over unordered integer triangles of each perimeter.
 * @author Gregory Morse
 */
public abstract class TrianglePerimeterSum extends Sequence1 {

  private long mN = 0;

  /**
   * Weight of one triangle, with sides in nondecreasing order.
   * @param a shortest side
   * @param b middle side
   * @param c longest side
   * @return contribution
   */
  protected abstract Z weight(long a, long b, long c);

  @Override
  public Z next() {
    ++mN;
    Z sum = Z.ZERO;
    for (long a = 1; a <= mN / 3; ++a) {
      for (long b = Math.max(a, mN / 2 + 1 - a); b <= (mN - a) / 2; ++b) {
        sum = sum.add(weight(a, b, mN - a - b));
      }
    }
    return sum;
  }
}
