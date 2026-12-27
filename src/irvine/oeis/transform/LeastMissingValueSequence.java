package irvine.oeis.transform;

import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.Sequence;

/**
 * Least nonnegative integer absent from the source terms seen so far.
 * @author Gregory Morse
 */
public class LeastMissingValueSequence extends AbstractSequence {
  private final Sequence mSource;
  private final Set<Z> mPending = new HashSet<>();
  private Z mLeast = Z.ZERO;

  /**
   * Construct the transform.
   * @param offset first sequence index
   * @param source source sequence
   */
  protected LeastMissingValueSequence(final int offset, final Sequence source) {
    super(offset);
    mSource = source;
  }

  @Override
  public Z next() {
    final Z next = mSource.next();
    if (next == null) {
      return null;
    }
    if (next.compareTo(mLeast) >= 0) {
      mPending.add(next);
      while (mPending.remove(mLeast)) {
        mLeast = mLeast.add(1);
      }
    }
    return mLeast;
  }
}
