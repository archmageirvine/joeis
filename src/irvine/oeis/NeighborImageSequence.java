package irvine.oeis;

import java.util.ArrayList;
import java.util.BitSet;
import java.util.List;
import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * Distinct binary images of colored strips under a local neighbor test.
 * Each output prefix determines a set of possible pairs of last input rows.
 * Group extensions by their output row before counting, since different
 * colorings with the same image must contribute only once.
 * @author Gregory Morse
 */
public class NeighborImageSequence extends Sequence1 {

  private final int mSize;
  private final int[][] mRows;
  private final Directions mDirections;
  private final int mTarget;
  private final int[][] mOutput;
  private final int[][] mNext;
  private final Map<BitSet, Map<BitSet, Integer>> mTransitions = new HashMap<>();
  private final Map<BitSet, Integer> mEnds = new HashMap<>();
  private Map<BitSet, Z> mCounts = new HashMap<>();

  /**
   * Construct the sequence.
   * @param width strip width
   * @param colors number of input colors
   * @param directions neighbor directions
   * @param target exact number of equal neighbors, or -1 for at least half
   */
  public NeighborImageSequence(final int width, final int colors, final Directions directions, final int target) {
    mDirections = directions;
    mTarget = target;
    mSize = Z.valueOf(colors).pow(width).intValueExact();
    mRows = new int[mSize][width];
    for (int k = 0; k < mSize; ++k) {
      int v = k;
      for (int j = 0; j < width; ++j) {
        mRows[k][j] = v % colors;
        v /= colors;
      }
    }
    // Normalize the center row by first occurrence of each color. Two upper
    // rows are interchangeable if every possible extension gives the same
    // output, including the case where the strip ends at the center row.
    final Map<List<Integer>, Integer> states = new HashMap<>();
    final int[] index = new int[(mSize + 1) * mSize];
    final List<Integer> representatives = new ArrayList<>();
    for (int p = 0; p < index.length; ++p) {
      final int pair = normalize(p, colors);
      final List<Integer> key = new ArrayList<>();
      key.add(pair % mSize);
      for (int r = 0; r <= mSize; ++r) {
        key.add(image(pair, r));
      }
      index[p] = states.computeIfAbsent(key, k -> {
        representatives.add(pair);
        return representatives.size() - 1;
      });
    }
    mOutput = new int[states.size()][mSize + 1];
    mNext = new int[states.size()][mSize];
    for (int s = 0; s < states.size(); ++s) {
      final int pair = representatives.get(s);
      for (int r = 0; r < mSize; ++r) {
        mOutput[s][r] = image(pair, r);
        mNext[s][r] = index[pair % mSize * mSize + r];
      }
      mOutput[s][mSize] = image(pair, mSize);
    }
    final BitSet start = new BitSet();
    for (int k = 0; k < mSize; ++k) {
      start.set(index[mSize * mSize + k]);
    }
    mCounts.put(start, Z.ONE);
  }

  private int normalize(final int pair, final int colors) {
    final int[] names = new int[colors];
    int used = 0;
    int result = 0;
    int place = 1;
    for (int k = 0; k < 2; ++k) {
      final int r = k == 0 ? pair % mSize : pair / mSize;
      if (r == mSize) {
        return result + mSize * mSize;
      }
      for (final int c : mRows[r]) {
        if (names[c] == 0) {
          names[c] = ++used;
        }
        result += (names[c] - 1) * place;
        place *= colors;
      }
    }
    return result;
  }

  private int image(final int pair, final int below) {
    final int center = pair % mSize;
    final int[] row = mRows[center];
    int mask = 0;
    for (int j = 0; j < row.length; ++j) {
      int degree = 0;
      int equal = 0;
      for (int dr = -1; dr <= 1; ++dr) {
        final int r = dr < 0 ? pair / mSize : dr == 0 ? center : below;
        if (r != mSize) {
          for (int k = Math.max(0, j - 1); k <= Math.min(j + 1, row.length - 1); ++k) {
            if (mDirections.includes(dr, k - j)) {
              ++degree;
              if (mRows[r][k] == row[j]) {
                ++equal;
              }
            }
          }
        }
      }
      if (mTarget < 0 ? 2 * equal >= degree : equal == mTarget) {
        mask |= 1 << j;
      }
    }
    return mask;
  }

  private int ends(final BitSet state) {
    final BitSet last = new BitSet();
    for (int p = state.nextSetBit(0); p >= 0; p = state.nextSetBit(p + 1)) {
      last.set(mOutput[p][mSize]);
    }
    return last.cardinality();
  }

  private Map<BitSet, Integer> transitions(final BitSet state) {
    final Map<Integer, BitSet> byImage = new HashMap<>();
    for (int p = state.nextSetBit(0); p >= 0; p = state.nextSetBit(p + 1)) {
      for (int r = 0; r < mSize; ++r) {
        byImage.computeIfAbsent(mOutput[p][r], k -> new BitSet()).set(mNext[p][r]);
      }
    }
    final Map<BitSet, Integer> result = new HashMap<>();
    for (final BitSet next : byImage.values()) {
      result.merge(next, 1, Integer::sum);
    }
    return result;
  }

  private boolean mFirst = true;

  @Override
  public Z next() {
    if (!mFirst) {
      final Map<BitSet, Z> counts = new HashMap<>();
      mCounts.forEach((state, count) -> mTransitions.computeIfAbsent(state, this::transitions)
        .forEach((next, mult) -> counts.merge(next, count.multiply(mult), Z::add)));
      mCounts = counts;
    }
    mFirst = false;
    Z sum = Z.ZERO;
    for (final Map.Entry<BitSet, Z> e : mCounts.entrySet()) {
      sum = sum.add(e.getValue().multiply(mEnds.computeIfAbsent(e.getKey(), this::ends)));
    }
    return sum;
  }
}
