package irvine.oeis.a216;

import irvine.math.MemoryFunction2;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A216273
 * @author Gregory Morse
 */
public class A216273 extends Triangle {

  private final MemoryFunction2<Integer, Z> mPowers = new MemoryFunction2<>() {
    @Override
    protected Z compute(final Integer n, final Integer k) {
      if (k == 0) {
        return n == 0 ? Z.ONE : Z.ZERO;
      }
      if (n < k) {
        return Z.ZERO;
      }
      Z total = Z.ZERO;
      for (int j = 1; j <= (n - k + 1) / j; ++j) {
        total = total.add(get(n - j * j, k - 1));
      }
      return total;
    }
  };

  /** Construct the sequence. */
  public A216273() {
    super(1);
    hasRAM(true);
  }

  @Override
  protected Z compute(final int n, final int k) {
    final Z value = mPowers.get(n + 1, k + 1).multiply(n + 1).divide(k + 1);
    return (k & 1) == 0 ? value : value.negate();
  }
}
