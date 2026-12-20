package irvine.oeis.a000;

import irvine.math.z.Z;
import irvine.oeis.memory.MemoryFunctionInt3Sequence;

/**
 * A000200 Number of bicentered hydrocarbons with n atoms.
 * @author Sean A. Irvine
 */
public class A000200 extends MemoryFunctionInt3Sequence<Z> {

  private final int mBranches;
  private int mN = -1;

  protected A000200(final int branches) {
    super(0);
    mBranches = branches;
  }

  /** Construct the sequence. */
  public A000200() {
    this(3);
  }

  // Multisets of k rooted trees of height at most h, padded by empty trees.
  @Override
  protected Z compute(final int n, final int h, final int k) {
    if (n == 0) {
      return Z.ONE;
    }
    if (k == 0 || h == 0) {
      return Z.ZERO;
    }
    // Mark one branch and group by the length j of its cycle.
    Z sum = Z.ZERO;
    for (int j = 1; j <= k; ++j) {
      sum = sum.add(get(n, h, k - j));
      for (int s = 1; s <= n / j; ++s) {
        sum = sum.add(get(s - 1, h - 1, mBranches).multiply(get(n - j * s, h, k - j)));
      }
    }
    return sum.divide(k);
  }

  private Z rooted(final int n, final int h) {
    return get(n - 1, h - 1, mBranches).subtract(h == 1 ? Z.ZERO : get(n - 1, h - 2, mBranches));
  }

  @Override
  public Z next() {
    ++mN;
    // Cutting the central edge leaves an unordered pair of equal-height rooted trees.
    Z count = Z.ZERO;
    for (int h = 1; h <= mN / 2; ++h) {
      for (int s = h; s <= mN - h; ++s) {
        count = count.add(rooted(s, h).multiply(rooted(mN - s, h)));
      }
      if ((mN & 1) == 0) {
        count = count.add(rooted(mN / 2, h));
      }
    }
    return count.divide2();
  }
}
