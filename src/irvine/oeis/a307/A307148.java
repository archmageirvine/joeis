package irvine.oeis.a307;

import irvine.math.MemoryFunctionInt2;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A307148 Number of binary partitions of n in which exactly one of the powers of 2 is used an odd number of times.
 * @author Gregory Morse
 */
public class A307148 extends Sequence0 {
  private final int mOddParts;
  private final MemoryFunctionInt2<Z> mCounts = new MemoryFunctionInt2<>() {
    @Override
    protected Z compute(final int n, final int k) {
      if (n == 0) {
        return k == 0 ? Z.ONE : Z.ZERO;
      }
      if ((n & 1) != 0) {
        return k == 0 ? Z.ZERO : get(n - 1, k - 1);
      }
      return get(n - 2, k).add(get(n / 2, k));
    }
  };
  private int mN = -1;

  /** Construct the sequence. */
  public A307148() {
    this(1);
  }

  /**
   * Choose the number of powers occurring with odd multiplicity.
   * @param oddParts number of powers with odd multiplicity
   */
  protected A307148(final int oddParts) {
    mOddParts = oddParts;
  }

  @Override
  public Z next() {
    return mCounts.get(++mN, mOddParts);
  }
}
