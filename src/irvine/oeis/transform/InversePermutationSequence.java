package irvine.oeis.transform;

import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.Sequence;

/**
 * Invert a permutation by remembering all as yet unanswered positions.
 * The source must contain each value from the first requested value onward.
 * @author Gregory Morse
 */
public class InversePermutationSequence extends AbstractSequence {
  private final Sequence mSource;
  private final Map<Z, Z> mPositions = new HashMap<>();
  private Z mIndex;
  private Z mValue;
  private boolean mDone;

  /**
   * Invert a permutation with the given first index and value.
   * @param offset first sequence index
   * @param source forward permutation
   */
  protected InversePermutationSequence(final int offset, final Sequence source) {
    this(offset, Z.valueOf(offset), source);
  }

  /**
   * Invert a permutation from the specified value.
   * @param offset first sequence index
   * @param initial first value sought in the forward permutation
   * @param source forward permutation
   */
  protected InversePermutationSequence(final int offset, final Z initial, final Sequence source) {
    super(offset);
    mSource = source;
    mIndex = Z.valueOf(source.getOffset()).subtract(1);
    mValue = initial.subtract(1);
  }

  @Override
  public Z next() {
    if (mDone) {
      return null;
    }
    mValue = mValue.add(1);
    final Z saved = mPositions.remove(mValue);
    if (saved != null) {
      return saved;
    }
    while (true) {
      final Z value = mSource.next();
      if (value == null) {
        mDone = true;
        return null;
      }
      mIndex = mIndex.add(1);
      final int c = value.compareTo(mValue);
      if (c == 0) {
        return mIndex;
      }
      if (c > 0) {
        mPositions.putIfAbsent(value, mIndex);
      }
    }
  }
}
