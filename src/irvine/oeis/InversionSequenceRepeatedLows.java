package irvine.oeis;

import irvine.math.z.Z;

/**
 * Counts inversion sequences avoiding 100, optionally also 000.
 * The two-pattern rule is Testart's Theorem 2, arXiv:2407.07701.
 * @author Gregory Morse
 */
public class InversionSequenceRepeatedLows extends Sequence0 {

  private final boolean mNoTriple;
  private Z[][] mCounts = {{Z.ZERO}, {Z.ONE}};
  private int mN = -1;

  /**
   * Construct the series.
   * @param noTriple also forbid 000
   */
  protected InversionSequenceRepeatedLows(final boolean noTriple) {
    mNoTriple = noTriple;
  }

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    if (mN == 1 && !mNoTriple) {
      // With no earlier maximum, the first 0 adds no lower choice.
      mCounts = new Z[][] { {}, {Z.ONE}, {Z.ZERO, Z.ZERO} };
      return Z.ONE;
    }
    // d = a+b, where a counts available new maxima and b counts the
    // remaining available values. A new maximum takes a suffix sum
    // of the parent states on the preceding diagonal.
    final Z[][] next = new Z[mN + 2][];
    Z total = Z.ZERO;
    for (int d = 1; d <= mN + 1; ++d) {
      next[d] = new Z[d];
      Z suffix = Z.ZERO;
      for (int a = d; a >= 1; --a) {
        final int b = d - a;
        if (d > 1 && a < d) {
          suffix = suffix.add(mCounts[d - 1][a - 1]);
        }
        Z value = suffix;
        if (a > 1 && d < mCounts.length) {
          value = value.add(mCounts[d][a - 2].multiply(b + 1L));
        }
        // Avoiding only 100, a copy of the current maximum is always
        // legal; it does not consume any strictly lower available value.
        if (!mNoTriple && mN > 1 && a > 1 && d > 1) {
          value = value.add(mCounts[d - 1][a - 2]);
        }
        next[d][a - 1] = value;
        total = total.add(value);
      }
    }
    mCounts = next;
    return total;
  }
}
