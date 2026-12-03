package irvine.oeis;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import irvine.math.z.Z;

/**
 * Counts non-touching copies of a polyhex on a triangular board.
 * @author Gregory Morse
 */
public class NonTouchingPolyhexSequence extends AbstractSequence {

  private static final int[] DR = {1, 0, 1, -1, 0, -1};
  private static final int[] DC = {0, 1, 1, 0, -1, -1};

  private static final class Shape {
    private final int[][] mCells;
    private final int mHeight;
    private final int mSlack;

    private Shape(final int[][] cells) {
      int minR = Integer.MAX_VALUE;
      int minC = Integer.MAX_VALUE;
      for (final int[] cell : cells) {
        minR = Math.min(minR, cell[0]);
        minC = Math.min(minC, cell[1]);
      }
      mCells = new int[cells.length][];
      int maxR = 0;
      int slack = Integer.MAX_VALUE;
      for (int k = 0; k < cells.length; ++k) {
        final int r = cells[k][0] - minR;
        final int c = cells[k][1] - minC;
        mCells[k] = new int[] {r, c};
        maxR = Math.max(maxR, r);
        slack = Math.min(slack, r - c);
      }
      Arrays.sort(mCells, (a, b) -> a[0] == b[0] ? Integer.compare(a[1], b[1]) : Integer.compare(a[0], b[0]));
      mHeight = maxR + 1;
      mSlack = slack;
    }
  }

  private final List<Shape> mShapes = new ArrayList<>();
  private int mN;

  /**
   * Construct the sequence.
   * @param offset first side length
   * @param coordinates space-separated axial coordinate pairs for a connected polyhex
   */
  public NonTouchingPolyhexSequence(final int offset, final String coordinates) {
    super(offset);
    mN = offset - 1;
    final String[] points = coordinates.split(" ");
    final int[][] original = new int[points.length][];
    for (int k = 0; k < points.length; ++k) {
      final String[] point = points[k].split(",");
      original[k] = new int[] {Integer.parseInt(point[0]), Integer.parseInt(point[1])};
    }
    final Set<String> seen = new HashSet<>();
    for (int reflected = 0; reflected < 2; ++reflected) {
      final int[][] cells = new int[original.length][];
      for (int k = 0; k < cells.length; ++k) {
        cells[k] = new int[] {original[k][reflected], original[k][1 - reflected]};
      }
      for (int rotation = 0; rotation < 6; ++rotation) {
        final Shape shape = new Shape(cells);
        if (seen.add(Arrays.deepToString(shape.mCells))) {
          mShapes.add(shape);
        }
        // This 60-degree rotation permutes the six axial neighbor directions.
        for (final int[] cell : cells) {
          final int r = cell[0];
          cell[0] = r - cell[1];
          cell[1] = r;
        }
      }
    }
  }

  private static Z mask(final BitSet bits, final int anchor) {
    Z mask = Z.ZERO;
    for (int index = bits.nextSetBit(anchor); index >= 0; index = bits.nextSetBit(index + 1)) {
      mask = mask.setBit(index - anchor);
    }
    return mask;
  }

  @Override
  public Z next() {
    final int n = ++mN;
    final int[] rowStart = new int[n + 1];
    for (int r = 0; r < n; ++r) {
      rowStart[r + 1] = Math.addExact(rowStart[r], r + 1);
    }
    final NonTouchingPlacementCounter counter = new NonTouchingPlacementCounter();
    for (final Shape shape : mShapes) {
      for (int r = 0; r + shape.mHeight <= n; ++r) {
        // A cell at (r + u, c + v) lies inside when c <= r + u - v.
        for (int c = 0; c <= r + shape.mSlack; ++c) {
          final BitSet occupied = new BitSet();
          final BitSet halo = new BitSet();
          for (final int[] cell : shape.mCells) {
            final int y = r + cell[0];
            final int x = c + cell[1];
            final int index = rowStart[y] + x;
            occupied.set(index);
            halo.set(index);
            for (int k = 0; k < DR.length; ++k) {
              final int s = y + DR[k];
              final int t = x + DC[k];
              if (s >= 0 && s < n && t >= 0 && t <= s) {
                halo.set(rowStart[s] + t);
              }
            }
          }
          final int anchor = occupied.nextSetBit(0);
          counter.add(anchor, mask(occupied, anchor), mask(halo, anchor));
        }
      }
    }
    return counter.count();
  }
}
