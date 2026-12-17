package irvine.oeis.games;

import java.util.ArrayList;
import java.util.BitSet;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.Sequence;

/**
 * Grundy numbers for a heap from which any positive member of a given sequence can be removed.
 * @author Gregory Morse
 */
public class SubtractionGame extends CachedSequence {

  private final Sequence mMoves;
  private final List<Z> mLegal = new ArrayList<>();
  private Z mNext;

  /**
   * Construct the sequence.
   * @param moves nondecreasing nonnegative moves (zeros are ignored)
   */
  public SubtractionGame(final Sequence moves) {
    super(0);
    mMoves = moves;
    mNext = mMoves.next();
  }

  @Override
  protected Z compute(final Z n) {
    // Fill smaller heaps in order even for a first request at a large index.
    final int size = n.intValueExact();
    for (int k = values().size(); k < size; ++k) {
      a(k);
    }
    while (mNext != null && mNext.compareTo(n) <= 0) {
      if (mNext.signum() > 0) {
        mLegal.add(mNext);
      }
      mNext = mMoves.next();
    }
    final BitSet reachable = new BitSet();
    for (final Z move : mLegal) {
      reachable.set(a(n.subtract(move)).intValueExact());
    }
    return Z.valueOf(reachable.nextClearBit(0));
  }
}
