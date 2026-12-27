package irvine.oeis.a360;

import irvine.math.z.Z;
import irvine.oeis.memory.MemoryFunctionInt3Sequence;

/**
 * A360071 Regular tetrangle where T(n,k,i) = number of integer partitions of n of length k with i distinct parts.
 * @author Gregory Morse
 */
public class A360071 extends MemoryFunctionInt3Sequence<Z> {

  private int mN;
  private int mK;
  private int mI;

  /** Construct the sequence. */
  public A360071() {
    super(1);
  }

  @Override
  protected Z compute(final int n, final int k, final int i) {
    if (k == 0) {
      return n == 0 && i == 0 ? Z.ONE : Z.ZERO;
    }
    if (i <= 0 || i > k || n < k + (long) i * (i - 1) / 2) {
      return Z.ZERO;
    }
    // Separate no ones, exactly one 1, and at least two ones.
    return get(n - k, k, i).add(get(n - k, k - 1, i - 1))
      .add(get(n - 1, k - 1, i)).subtract(get(n - k, k - 1, i));
  }

  @Override
  public Z next() {
    if (++mI > mK) {
      mI = 1;
      if (++mK > mN) {
        ++mN;
        mK = 1;
      }
    }
    return get(mN, mK, mI);
  }
}
