package irvine.oeis.a361;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.util.array.DynamicIntArray;

/**
 * A361338 Number of different single-digit numbers that can be reached from n by any permissible sequence of split-and-multiply operations.
 * @author Gregory Morse
 */
public class A361338 extends Sequence0 {

  private final DynamicIntArray mMasks = new DynamicIntArray();
  private int mN = -1;

  @Override
  public Z next() {
    final int n = ++mN;
    int mask = 0;
    if (n < 10) {
      mask = 1 << n;
    } else {
      for (long place = 10; place <= n; place *= 10) {
        final int top = (int) (n / place);
        final int bottom = (int) (n % place);
        if (place == 10 || bottom >= place / 10) {
          // Both parts are legal. The product is strictly smaller than n.
          mask |= mMasks.get(top * bottom);
        }
      }
    }
    mMasks.set(n, mask);
    return Z.valueOf(Integer.bitCount(mask));
  }
}
