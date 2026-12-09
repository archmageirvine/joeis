package irvine.oeis;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import irvine.math.z.Z;

/**
 * Counts strips as wide as their square windows, with nondecreasing window sums.
 * @author Gregory Morse
 */
public class MonotoneSquareSumStrip extends AbstractSequence {

  private final int mSide;
  private final Z[] mWeights;
  private final Z[] mEnds;
  private final List<Z> mChains = new ArrayList<>();
  private int mHeight;

  /**
   * Construct the sequence.
   * @param offset sequence offset
   * @param height height of the first rectangle
   * @param side width of the rectangle and side of the window
   * @param alphabet number of values starting with zero
   */
  public MonotoneSquareSumStrip(final int offset, final int height, final int side, final int alphabet) {
    super(offset);
    if (side < 1 || height < 1 || alphabet < 1) {
      throw new IllegalArgumentException();
    }
    mSide = side;
    mHeight = height - 1;
    Z[] weights = {Z.ONE};
    for (int j = 0; j < side; ++j) {
      final Z[] next = new Z[weights.length + alphabet - 1];
      Arrays.fill(next, Z.ZERO);
      for (int k = 0; k < weights.length; ++k) {
        for (int c = 0; c < alphabet; ++c) {
          next[k + c] = next[k + c].add(weights[k]);
        }
      }
      weights = next;
    }
    mWeights = weights;
    mEnds = new Z[weights.length];
    Arrays.fill(mEnds, Z.ZERO);
    mEnds[0] = Z.ONE;
    mChains.add(Z.ONE);
  }

  private Z chains(final int length) {
    while (mChains.size() <= length) {
      Z prefix = Z.ZERO;
      Z total = Z.ZERO;
      for (int s = 0; s < mEnds.length; ++s) {
        prefix = prefix.add(mEnds[s]);
        mEnds[s] = prefix.multiply(mWeights[s]);
        total = total.add(mEnds[s]);
      }
      mChains.add(total);
    }
    return mChains.get(length);
  }

  @Override
  public Z next() {
    final int q = ++mHeight / mSide;
    final int r = mHeight % mSide;
    // Consecutive windows differ only in their first and last rows.
    // The row-sum conditions separate by row index modulo the side.
    final Z first = chains(q).pow(mSide - r);
    return r == 0 ? first : first.multiply(chains(q + 1).pow(r));
  }
}
