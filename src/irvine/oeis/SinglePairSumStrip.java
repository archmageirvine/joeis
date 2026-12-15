package irvine.oeis;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * Rectangles having exactly one or at most one neighboring pair of a given sum.
 * Read cells in row order, keeping the exposed letters and whether the pair
 * has already occurred. Complementary pairs of letters may be renamed together.
 * @author Gregory Morse
 */
public class SinglePairSumStrip extends Sequence1 {

  private final int mWidth;
  private final int mColors;
  private final int mSum;
  private final Directions mDirections;
  private final boolean mExact;
  private final List<Layer> mLayers = new ArrayList<>();
  private Z[] mCounts = {Z.ONE, null};

  /**
   * Construct the sequence.
   * @param width number of columns
   * @param colors number of letters, starting at zero
   * @param sum required sum (maximum letter, or two in the binary case)
   * @param directions undirected neighbor directions
   * @param exact require exactly one pair rather than at most one
   */
  public SinglePairSumStrip(final int width, final int colors, final int sum, final Directions directions, final boolean exact) {
    if (width < 1 || colors < 2 || (sum != colors - 1 && !(colors == 2 && sum == 2))) {
      throw new IllegalArgumentException();
    }
    mWidth = width;
    mColors = colors;
    mSum = sum;
    mDirections = directions;
    mExact = exact;
    for (int k = 0; k < width; ++k) {
      mLayers.add(new Layer());
    }
    mLayers.get(0).index("");
  }

  private String normalize(final String word) {
    if (mColors == 2 && mSum == 2) {
      return word;
    }
    final char[] chars = word.toCharArray();
    final int[] names = new int[mColors];
    Arrays.fill(names, -1);
    int next = 0;
    for (int i = 0; i < chars.length; ++i) {
      final int x = chars[i];
      if (2 * x != mSum) {
        if (names[x] == -1) {
          names[x] = next;
          names[mSum - x] = mSum - next;
          ++next;
        }
        chars[i] = (char) names[x];
      }
    }
    return new String(chars);
  }

  private int hits(final String word, final int col, final int x) {
    final int n = word.length();
    int count = col > 0 && mDirections.includes(0, -1) && word.charAt(n - 1) + x == mSum ? 1 : 0;
    if (n >= mWidth) {
      for (int d = -1; d <= 1; ++d) {
        if (col + d >= 0 && col + d < mWidth && mDirections.includes(-1, d) && word.charAt(n - mWidth + d) + x == mSum) {
          ++count;
        }
      }
    }
    return count;
  }

  private final class Layer {
    private final Map<String, Integer> mIndex = new HashMap<>();
    private final List<String> mWords = new ArrayList<>();
    private final List<int[]> mSteps = new ArrayList<>();

    private int index(final String word) {
      return mIndex.computeIfAbsent(word, key -> {
        mWords.add(key);
        mSteps.add(null);
        return mWords.size() - 1;
      });
    }

    private int[] steps(final int state, final int col, final Layer next) {
      if (mSteps.get(state) == null) {
        final String word = mWords.get(state);
        final int[] dest = new int[mColors];
        int used = 0;
        for (int x = 0; x < mColors; ++x) {
          final int count = hits(word, col, x);
          if (count < 2) {
            final int keep = mWidth - 1 + (col + 1 < mWidth && mDirections.includes(-1, -1) ? 1 : 0);
            final String tail = word.substring(Math.max(0, word.length() - keep)) + (char) x;
            dest[used++] = 2 * next.index(normalize(tail)) + count;
          }
        }
        mSteps.set(state, Arrays.copyOf(dest, used));
      }
      return mSteps.get(state);
    }
  }

  private static void add(final Z[] counts, final int k, final Z value) {
    counts[k] = counts[k] == null ? value : counts[k].add(value);
  }

  @Override
  public Z next() {
    for (int col = 0; col < mWidth; ++col) {
      final Layer layer = mLayers.get(col);
      final Layer next = mLayers.get((col + 1) % mWidth);
      for (int i = 0; i < mCounts.length; i += 2) {
        if (mCounts[i] != null || mCounts[i + 1] != null) {
          layer.steps(i / 2, col, next);
        }
      }
      final Z[] counts = new Z[2 * next.mWords.size()];
      for (int i = 0; i < mCounts.length; i += 2) {
        if (mCounts[i] != null || mCounts[i + 1] != null) {
          for (final int j : layer.mSteps.get(i / 2)) {
            if (mCounts[i] != null) {
              add(counts, j, mCounts[i]);
            }
            if ((j & 1) == 0 && mCounts[i + 1] != null) {
              add(counts, j + 1, mCounts[i + 1]);
            }
          }
        }
      }
      mCounts = counts;
    }
    Z total = Z.ZERO;
    for (int i = mExact ? 1 : 0; i < mCounts.length; i += mExact ? 2 : 1) {
      if (mCounts[i] != null) {
        total = total.add(mCounts[i]);
      }
    }
    return total;
  }
}
