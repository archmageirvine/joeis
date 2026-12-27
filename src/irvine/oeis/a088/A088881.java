package irvine.oeis.a088;

import irvine.math.MemoryFunction2;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A088881 If A056239(m) = n, then a(n) is the maximum value of A000005(m).
 * @author Gregory Morse
 */
public class A088881 extends Sequence0 {

  private int mN = -1;
  private final MemoryFunction2<Integer, Z> mMax = new MemoryFunction2<>() {
    @Override
    protected Z compute(final Integer n, final Integer k) {
      if (k <= 1) {
        return Z.valueOf(n + 1);
      }
      Z max = Z.ZERO;
      for (int j = 0; j <= n / k; ++j) {
        max = max.max(get(n - j * k, k - 1).multiply(j + 1));
      }
      return max;
    }
  };

  @Override
  public Z next() {
    // At a maximum the multiplicities may be taken in decreasing order.
    return mMax.get(++mN, (int) Math.sqrt(2L * mN));
  }
}
