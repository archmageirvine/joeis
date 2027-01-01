package irvine.oeis.recur;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * Greedily choose unused numbers avoiding specified binary positions.
 * @author Gregory Morse
 */
public abstract class GreedyDisjointBits extends AbstractSequence {

  private final List<Z> mTerms = new ArrayList<>();
  private final Set<Z> mUsed = new HashSet<>();
  private Z mLeast;

  protected GreedyDisjointBits(final int offset, final int first) {
    super(offset);
    mLeast = Z.valueOf(first);
  }

  protected final Z term(final int n) {
    return mTerms.get(n - getOffset());
  }

  protected abstract Z forbidden(int n);

  @Override
  public Z next() {
    final Z mask = forbidden(getOffset() + mTerms.size());
    Z k = mLeast;
    while (true) {
      final int bad = k.and(mask).getLowestSetBit();
      if (bad >= 0) {
        // Every remaining number in this block shares the forbidden bit.
        k = k.shiftRight(bad).add(1).shiftLeft(bad);
      } else if (mUsed.add(k)) {
        mTerms.add(k);
        while (mUsed.contains(mLeast)) {
          mLeast = mLeast.add(1);
        }
        return k;
      } else {
        k = k.add(1);
      }
    }
  }
}
