package irvine.oeis;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import irvine.math.z.Z;

/**
 * Apply the least XOR mask that leads to an unused term.
 * @author Gregory Morse
 */
public class GreedyXorMaskSequence extends Sequence0 {

  private final Sequence mSource;
  private final List<Z> mMasks = new ArrayList<>();
  private final Set<Z> mUsed = new HashSet<>();
  private Z mLast = Z.ZERO;

  /**
   * Construct the sequence.
   * @param masks masks in increasing order
   */
  protected GreedyXorMaskSequence(final Sequence masks) {
    mSource = masks;
  }

  @Override
  public Z next() {
    if (mUsed.isEmpty()) {
      mUsed.add(Z.ZERO);
      return Z.ZERO;
    }
    for (int k = 0; ; ++k) {
      if (k == mMasks.size()) {
        mMasks.add(mSource.next());
      }
      final Z candidate = mLast.xor(mMasks.get(k));
      if (mUsed.add(candidate)) {
        mLast = candidate;
        return candidate;
      }
    }
  }
}
