package irvine.oeis;

import java.util.ArrayDeque;
import java.util.Queue;

import irvine.math.z.Z;

/**
 * Lists integers whose consecutive right truncations have a fixed coprimality rule.
 * @author Gregory Morse
 */
public class DigitTruncationCoprimality extends Sequence1 {

  private final int mBase;
  private final boolean mCoprime;
  private final Queue<Z> mPending = new ArrayDeque<>();

  /**
   * Construct the sequence.
   * @param base radix for right truncation
   * @param coprime whether every truncation step must have gcd one
   */
  protected DigitTruncationCoprimality(final int base, final boolean coprime) {
    if (base < 2) {
      throw new IllegalArgumentException();
    }
    mBase = base;
    mCoprime = coprime;
    // At a one-digit number the parent is zero and gcd(0, d) = d.
    for (int d = 1; d < base; ++d) {
      if ((d == 1) == mCoprime) {
        mPending.add(Z.valueOf(d));
      }
    }
  }

  @Override
  public Z next() {
    final Z n = mPending.poll();
    if (n == null) {
      return null;
    }
    final Z prefix = n.multiply(mBase);
    // Child blocks are disjoint and ordered by their parents.
    for (int d = 0; d < mBase; ++d) {
      if (n.gcd(Z.valueOf(d)).isOne() == mCoprime) {
        mPending.add(prefix.add(d));
      }
    }
    return n;
  }
}
