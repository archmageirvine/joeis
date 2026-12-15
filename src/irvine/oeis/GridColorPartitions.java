package irvine.oeis;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * Partitions of grid vertices into independent sets. Naming colors in
 * order of first occurrence gives one coloring per partition.
 * @author Gregory Morse
 */
public class GridColorPartitions extends UpperLeftTriangle {

  /** Select the whole grid or a single checkerboard class. */
  public enum Board {
    /** All squares. */
    ALL,
    /** Squares with even coordinate sum. */
    EVEN,
    /** Squares with odd coordinate sum. */
    ODD
  }

  private final Board mBoard;
  private final int[][] mSteps;
  private final Map<Integer, Strip> mStrips = new HashMap<>();

  /**
   * Construct the array using the indicated directions. On one checkerboard
   * class horizontal and vertical neighbors are two units apart.
   * @param board squares to color
   * @param directions neighbor directions
   */
  public GridColorPartitions(final Board board, final Directions directions) {
    super(1, 1, 1, -1);
    hasRAM(true);
    mBoard = board;
    final List<int[]> steps = new ArrayList<>();
    final int stride = board == Board.ALL ? 1 : 2;
    if (directions.includes(0, 1)) {
      steps.add(new int[] {0, stride});
    }
    if (directions.includes(1, 0)) {
      steps.add(new int[] {stride, 0});
    }
    for (final int dc : new int[] {-1, 1}) {
      if (directions.includes(1, dc)) {
        steps.add(new int[] {1, dc});
      }
    }
    mSteps = steps.toArray(new int[0][]);
  }

  /**
   * Construct the array for other moves on the full grid.
   * @param steps one positive row-major displacement per undirected move
   */
  public GridColorPartitions(final int[][] steps) {
    super(1, 1, 1, -1);
    hasRAM(true);
    mBoard = Board.ALL;
    mSteps = steps;
  }

  private static String append(final String colors, final boolean[] keep, final int color) {
    final int[] rename = new int[keep.length + 1];
    final StringBuilder next = new StringBuilder();
    int used = 0;
    for (int j = 0; j < keep.length; ++j) {
      if (keep[j]) {
        final int c = j == colors.length() ? color : colors.charAt(j);
        if (rename[c] == 0) {
          rename[c] = ++used;
        }
        next.append((char) rename[c]);
      }
    }
    return next.toString();
  }

  private final class Strip {
    private final int mWidth;
    private final int[][] mMoves;
    private final List<Integer> mFrontier = new ArrayList<>();
    private final List<Z> mTotals = new ArrayList<>(Collections.singletonList(Z.ONE));
    private Map<String, Z[]> mCounts = Collections.singletonMap("", new Z[] {Z.ONE});
    private int mCells;

    private Strip(final int width) {
      mWidth = Math.abs(width);
      mMoves = new int[mSteps.length][];
      for (int j = 0; j < mMoves.length; ++j) {
        final int[] step = mSteps[j];
        mMoves[j] = width > 0 ? step : step[1] < 0
          ? new int[] {-step[1], -step[0]} : new int[] {step[1], step[0]};
      }
    }

    private boolean adjacent(final int i, final int j) {
      final int dr = j / mWidth - i / mWidth;
      final int dc = j % mWidth - i % mWidth;
      for (final int[] step : mMoves) {
        if (step[0] == dr && step[1] == dc) {
          return true;
        }
      }
      return false;
    }

    private boolean needed(final int cell, final int pos) {
      for (final int[] step : mMoves) {
        final int col = cell % mWidth + step[1];
        if (col >= 0 && col < mWidth && cell + step[0] * mWidth + step[1] > pos) {
          return true;
        }
      }
      return false;
    }

    private void add(final int pos) {
      ++mCells;
      final int size = mFrontier.size();
      final boolean[] check = new boolean[size];
      final boolean[] keep = new boolean[size + 1];
      for (int j = 0; j < size; ++j) {
        check[j] = adjacent(mFrontier.get(j), pos);
        keep[j] = needed(mFrontier.get(j), pos);
      }
      keep[size] = needed(pos, pos);
      final Map<String, Z[]> next = new HashMap<>();
      for (final Map.Entry<String, Z[]> e : mCounts.entrySet()) {
        final String colors = e.getKey();
        final boolean[] blocked = new boolean[size + 2];
        int live = 0;
        for (int j = 0; j < size; ++j) {
          final int c = colors.charAt(j);
          blocked[c] |= check[j];
          live = Math.max(live, c);
        }
        for (int c = 1; c <= live + 1; ++c) {
          if (!blocked[c]) {
            final Z[] counts = next.computeIfAbsent(append(colors, keep, c), k -> new Z[mCells + 1]);
            final Z[] old = e.getValue();
            for (int k = live; k < old.length; ++k) {
              if (old[k] != null) {
                // All k-live forgotten colors and one new color give
                // the same frontier, but only the latter increases k.
                if (c > live) {
                  counts[k + 1] = counts[k + 1] == null ? old[k] : counts[k + 1].add(old[k]);
                }
                final int mult = c > live ? k - live : 1;
                if (mult != 0) {
                  final Z v = old[k].multiply(mult);
                  counts[k] = counts[k] == null ? v : counts[k].add(v);
                }
              }
            }
          }
        }
      }
      mCounts = next;
      mFrontier.add(pos);
      for (int j = size; j >= 0; --j) {
        if (!keep[j]) {
          mFrontier.remove(j);
        }
      }
    }

    private Z count(final int height) {
      while (mTotals.size() <= height) {
        final int row = mTotals.size() - 1;
        for (int j = 0; j < mWidth; ++j) {
          if (mBoard == Board.ALL || ((row + j) % 2 == 0) == (mBoard == Board.EVEN)) {
            add(row * mWidth + j);
          }
        }
        Z sum = Z.ZERO;
        for (final Z[] counts : mCounts.values()) {
          for (final Z v : counts) {
            if (v != null) {
              sum = sum.add(v);
            }
          }
        }
        mTotals.add(sum);
      }
      return mTotals.get(height);
    }
  }

  @Override
  public Z matrixElement(final int rows, final int cols) {
    if (rows == 0 || cols == 0) {
      return Z.ONE;
    }
    return mStrips.computeIfAbsent(rows < cols ? -rows : cols, Strip::new).count(Math.max(rows, cols));
  }
}
