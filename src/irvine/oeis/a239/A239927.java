package irvine.oeis.a239;

import irvine.math.MemoryFunctionInt3;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A239927 Triangle read by rows: T(n,k) is the number of Dyck paths of semilength k such that the area between the x-axis and the path is n (n&gt;=0; 0&lt;=k&lt;=n).
 * @author Gregory Morse
 */
public class A239927 extends Triangle {

  private final MemoryFunctionInt3<Z> mCounts = new MemoryFunctionInt3<>() {
    @Override
    protected Z compute(final int area, final int k, final int h) {
      if (k == 0) {
        return area == 0 && h == 0 ? Z.ONE : Z.ZERO;
      }
      if (h > k || area < k + h * (h - 1) || ((area ^ k) & 1) != 0) {
        return Z.ZERO;
      }
      final Z fall = get(area, k, h + 1);
      return h == 0 ? fall : fall.add(get(area - 2 * h + 1, k - 1, h - 1));
    }
  };

  @Override
  protected Z compute(final int n, final int k) {
    return mCounts.get(n, k, 0);
  }
}
