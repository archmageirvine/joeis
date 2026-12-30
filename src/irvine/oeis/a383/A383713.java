package irvine.oeis.a383;

import irvine.math.z.Z;
import irvine.oeis.memory.MemoryFunctionInt3Sequence;

/**
 * A383713 Triangle read by rows: T(n,k) is the number of compositions of n with k parts all in standard order.
 * @author Gregory Morse
 */
public class A383713 extends MemoryFunctionInt3Sequence<Z> {

  private final boolean mColored;
  private int mN = -1;
  private int mK = 0;

  protected A383713(final boolean colored) {
    super(0);
    mColored = colored;
  }

  /** Construct the sequence. */
  public A383713() {
    this(false);
  }

  @Override
  protected Z compute(final int n, final int k, final int m) {
    // Compositions of n into k parts with maximum exactly m.
    if (m == 0) {
      return n == 0 && k == 0 ? Z.ONE : Z.ZERO;
    }
    if (k < m || n < k + (long) m * (m - 1) / 2 || n > (long) k * m) {
      return Z.ZERO;
    }
    Z sum = get(n - m, k - 1, m - 1).multiply(mColored ? m : 1);
    for (int j = 1; j <= m; ++j) {
      sum = sum.add(get(n - j, k - 1, m).multiply(mColored ? j : 1));
    }
    return sum;
  }

  @Override
  public Z next() {
    if (++mK > mN) {
      ++mN;
      mK = 0;
    }
    Z sum = Z.ZERO;
    for (int m = 0; m <= mK && (long) m * (m - 1) <= 2L * (mN - mK); ++m) {
      sum = sum.add(get(mN, mK, m));
    }
    return sum;
  }
}
