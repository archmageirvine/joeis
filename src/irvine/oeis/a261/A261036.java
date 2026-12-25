package irvine.oeis.a261;

import irvine.math.z.Z;
import irvine.oeis.memory.MemoryFunction2Sequence;

/**
 * A261036 Table read by rows: number of complete partitions of n with largest part = k.
 * @author Gregory Morse
 */
public class A261036 extends MemoryFunction2Sequence<Integer, Z> {

  /** Construct the sequence. */
  public A261036() {
    super(1);
  }

  private int mN = 0;
  private int mK = 0;

  @Override
  protected Z compute(final Integer n, final Integer k) {
    if (k <= 1) {
      return Z.ONE;
    }
    if (n < 2 * k - 1) {
      return get(n, (n + 1) / 2);
    }
    return get(n, k - 1).add(get(n - k, k));
  }

  @Override
  public Z next() {
    if (++mK > (mN + 1) / 2) {
      ++mN;
      mK = 1;
    }
    return mK == 1 ? Z.ONE : get(mN, mK).subtract(get(mN, mK - 1));
  }
}
