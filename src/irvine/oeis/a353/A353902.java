package irvine.oeis.a353;

import irvine.math.z.Z;
import irvine.oeis.memory.MemoryFunctionInt3Sequence;

/**
 * A353902 Number of partitions of n in which exactly one even part is repeated and odd parts are unrestricted.
 * @author Gregory Morse
 */
public class A353902 extends MemoryFunctionInt3Sequence<Z> {

  private final int mParity;
  private int mN = 0;

  protected A353902(final int parity) {
    super(1);
    mParity = parity;
  }

  // Count partitions with parts at most k and exactly t repeated sizes of the selected parity.
  @Override
  protected Z compute(final int n, final int k, final int t) {
    if (n == 0) {
      return t == 0 ? Z.ONE : Z.ZERO;
    }
    if (k == 0) {
      return Z.ZERO;
    }
    Z sum = get(n, k - 1, t);
    for (int j = 1; j <= n / k; ++j) {
      final int u = (k & 1) == mParity && j > 1 ? t - 1 : t;
      if (u < 0) {
        break;
      }
      final int r = n - j * k;
      sum = sum.add(get(r, Math.min(k - 1, r), u));
    }
    return sum;
  }

  @Override
  public Z next() {
    return get(++mN, mN, 1);
  }

  /** Construct the sequence. */
  public A353902() {
    this(0);
  }
}
