package irvine.oeis;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * Strips where each letter must be adjacent to its predecessor and successor
 * whenever these belong to the alphabet.
 * @author Gregory Morse
 */
public class ConsecutiveNeighborStrip extends Sequence1 {

  private final int mWidth;
  private final int mMax;
  private final Directions mDirections;
  private final boolean mProper;
  private final List<Layer> mLayers = new ArrayList<>();
  private Z[] mCounts = {Z.ONE};

  /**
   * Construct the sequence, starting with two rows.
   * @param width number of columns
   * @param max largest letter, starting at zero
   * @param directions undirected neighbor directions
   * @param proper forbid equal neighbors
   */
  public ConsecutiveNeighborStrip(final int width, final int max, final Directions directions, final boolean proper) {
    mWidth = width;
    mMax = max;
    mDirections = directions;
    mProper = proper;
    for (int i = 0; i < width; ++i) {
      mLayers.add(new Layer());
    }
    mLayers.get(0).index("");
    advance();
  }

  // The two low bits indicate which neighbors are still missing:
  // bit 0 for the predecessor, bit 1 for the successor.
  private static char meet(final char cell, final int neighbor) {
    final int delta = neighbor - (cell >> 2);
    return (char) (cell & ~(delta == -1 ? 1 : delta == 1 ? 2 : 0));
  }

  private String append(final String state, final int col, final int x) {
    final int n = state.length();
    final char[] cells = Arrays.copyOf(state.toCharArray(), n + 1);
    cells[n] = (char) ((x << 2) + (x > 0 ? 1 : 0) + (x < mMax ? 2 : 0));
    for (int dy = -1; dy <= 0; ++dy) {
      for (int dx = -1; dx <= (dy == 0 ? -1 : 1); ++dx) {
        final int i = n + dy * mWidth + dx;
        if (i >= 0 && col + dx >= 0 && col + dx < mWidth && mDirections.includes(dy, dx)) {
          final int y = cells[i] >> 2;
          if (mProper && x == y) {
            return null;
          }
          cells[i] = meet(cells[i], x);
          cells[n] = meet(cells[n], y);
        }
      }
    }
    // The upper cell stays for one extra step if it can meet the next
    // letter diagonally. Reject unmet requirements as cells leave.
    final int keep = mWidth + (col + 1 < mWidth && mDirections.includes(-1, -1) ? 1 : 0);
    final int start = Math.max(0, n + 1 - keep);
    for (int i = 0; i < start; ++i) {
      if ((cells[i] & 3) != 0) {
        return null;
      }
    }
    // Reversing the alphabet exchanges the two requirements.
    boolean reverse = false;
    for (int i = start; i <= n; ++i) {
      final int c = cells[i];
      final int other = ((mMax - (c >> 2)) << 2) + ((c & 1) << 1) + ((c & 2) >> 1);
      if (reverse || other < c) {
        reverse = true;
        cells[i] = (char) other;
      } else if (other > c) {
        break;
      }
    }
    return new String(cells, start, n + 1 - start);
  }

  private final class Layer {
    private final Map<String, Integer> mIndex = new HashMap<>();
    private final List<String> mStates = new ArrayList<>();
    private final List<int[]> mSteps = new ArrayList<>();

    private int index(final String state) {
      return mIndex.computeIfAbsent(state, key -> {
        mStates.add(key);
        return mStates.size() - 1;
      });
    }

    private Z[] transfer(final int col, final Layer next, final Z[] counts) {
      while (mSteps.size() < counts.length) {
        final String state = mStates.get(mSteps.size());
        final int[] dest = new int[mMax + 1];
        int used = 0;
        for (int x = 0; x <= mMax; ++x) {
          final String word = append(state, col, x);
          if (word != null) {
            dest[used++] = next.index(word);
          }
        }
        mSteps.add(Arrays.copyOf(dest, used));
      }
      final Z[] result = new Z[next.mStates.size()];
      for (int i = 0; i < counts.length; ++i) {
        if (counts[i] != null) {
          for (final int j : mSteps.get(i)) {
            result[j] = result[j] == null ? counts[i] : result[j].add(counts[i]);
          }
        }
      }
      return result;
    }
  }

  private void advance() {
    for (int col = 0; col < mWidth; ++col) {
      mCounts = mLayers.get(col).transfer(col, mLayers.get((col + 1) % mWidth), mCounts);
    }
  }

  @Override
  public Z next() {
    advance();
    Z total = Z.ZERO;
    final List<String> states = mLayers.get(0).mStates;
    for (int i = 0; i < mCounts.length; ++i) {
      if (mCounts[i] != null && states.get(i).chars().allMatch(c -> (c & 3) == 0)) {
        total = total.add(mCounts[i]);
      }
    }
    return total;
  }
}
