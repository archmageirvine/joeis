package irvine.oeis.a403;

import irvine.math.z.Z;
import irvine.oeis.memory.MemoryFunctionInt2Sequence;

/**
 * A403988 Number of integer partitions of n in which the sum of each part and its multiplicity is a perfect square.
 * @author Gregory Morse
 */
public class A403988 extends MemoryFunctionInt2Sequence<Z> {

  private int mN = -1;

  protected boolean accept(final int part, final int copies) {
    return Z.valueOf((long) part + copies).isSquare();
  }

  @Override
  protected Z compute(final int n, final int k) {
    if (n == 0) {
      return Z.ONE;
    }
    if (k == 0) {
      return Z.ZERO;
    }
    Z sum = get(n, k - 1);
    for (int j = 1; j <= n / k; ++j) {
      if (accept(k, j)) {
        final int r = n - j * k;
        sum = sum.add(get(r, Math.min(k - 1, r)));
      }
    }
    return sum;
  }

  @Override
  public Z next() {
    return get(++mN, mN);
  }

  /** Construct the sequence. */
  public A403988() {
    super(0);
  }
}
