package irvine.oeis;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import irvine.math.z.Z;

/**
 * Counts binary square arrays whose connected components are copies of one polyomino.
 * @author Gregory Morse
 */
public class NonTouchingPolyominoSequence extends AbstractSequence {

  /** Symmetries imposed on the entire array. */
  public enum Symmetry {
    /** No imposed symmetry. */
    NONE(0),
    /** Reflection in the horizontal axis, counted after transposing the board. */
    HORIZONTAL(0, 4),
    /** Both axis reflections. */
    AXES(0, 2, 4, 6),
    /** Reflection in the main diagonal. */
    DIAGONAL(0, 5),
    /** Both diagonal reflections. */
    DIAGONALS(0, 2, 5, 7),
    /** All square symmetries. */
    DIHEDRAL(0, 1, 2, 3, 4, 5, 6, 7),
    /** Rotation through 90 degrees. */
    QUARTER_TURN(0, 1, 2, 3),
    /** Rotation through 180 degrees. */
    HALF_TURN(0, 2);

    private final int[] mTransforms;

    Symmetry(final int... transforms) {
      mTransforms = transforms;
    }
  }

  private static final class Shape {
    private final int mHeight;
    private final int mWidth;
    private final int[] mCells;

    private Shape(final List<int[]> coordinates, final int variant) {
      final int[][] rotated = new int[coordinates.size()][];
      int minR = Integer.MAX_VALUE;
      int minC = Integer.MAX_VALUE;
      int maxR = Integer.MIN_VALUE;
      int maxC = Integer.MIN_VALUE;
      for (int k = 0; k < rotated.length; ++k) {
        final int[] p = coordinates.get(k);
        rotated[k] = transform(p[0], p[1], 0, variant);
        minR = Math.min(minR, rotated[k][0]);
        minC = Math.min(minC, rotated[k][1]);
        maxR = Math.max(maxR, rotated[k][0]);
        maxC = Math.max(maxC, rotated[k][1]);
      }
      mHeight = maxR - minR + 1;
      mWidth = maxC - minC + 1;
      mCells = new int[rotated.length];
      for (int k = 0; k < mCells.length; ++k) {
        mCells[k] = (rotated[k][0] - minR) * mWidth + rotated[k][1] - minC;
      }
      Arrays.sort(mCells);
    }
  }

  private final List<Shape> mShapes = new ArrayList<>();
  private final Symmetry mSymmetry;
  private int mN;

  /**
   * Construct the sequence.
   * @param offset first side length
   * @param shape rows of a connected polyomino, with ones occupied and hyphens separating rows
   * @param symmetry symmetry imposed on the array
   */
  public NonTouchingPolyominoSequence(final int offset, final String shape, final Symmetry symmetry) {
    super(offset);
    mN = offset - 1;
    mSymmetry = symmetry;
    final List<int[]> cells = new ArrayList<>();
    final String[] rows = shape.split("-");
    for (int r = 0; r < rows.length; ++r) {
      for (int c = 0; c < rows[r].length(); ++c) {
        if (rows[r].charAt(c) == '1') {
          cells.add(new int[] {r, c});
        } else if (rows[r].charAt(c) != '0') {
          throw new IllegalArgumentException(shape);
        }
      }
    }
    if (cells.isEmpty()) {
      throw new IllegalArgumentException(shape);
    }
    final Set<String> seen = new HashSet<>();
    for (int t = 0; t < 8; ++t) {
      final Shape oriented = new Shape(cells, t);
      if (seen.add(oriented.mWidth + ":" + Arrays.toString(oriented.mCells))) {
        mShapes.add(oriented);
      }
    }
  }

  private static int[] transform(final int row, final int col, final int n, final int variant) {
    int r = row;
    int c = variant >= 4 ? n - 1 - col : col;
    for (int k = 0; k < (variant & 3); ++k) {
      final int previous = r;
      r = c;
      c = n - 1 - previous;
    }
    return new int[] {r, c};
  }

  private static void blockNeighbors(final BitSet halo, final int cell, final int n, final int size) {
    halo.set(cell);
    if (cell >= n) {
      halo.set(cell - n);
    }
    if (cell + n < size) {
      halo.set(cell + n);
    }
    if (cell % n > 0) {
      halo.set(cell - 1);
    }
    if (cell % n + 1 < n) {
      halo.set(cell + 1);
    }
  }

  private static Z mask(final BitSet cells, final int[] quotient, final int start) {
    Z mask = Z.ZERO;
    for (int c = cells.nextSetBit(0); c >= 0; c = cells.nextSetBit(c + 1)) {
      if (quotient[c] >= start) {
        mask = mask.setBit(quotient[c] - start);
      }
    }
    return mask;
  }

  private int[] quotient(final int[][] transforms, final int n, final int size) {
    final int[] order = new int[size];
    if (mSymmetry == Symmetry.DIAGONAL || mSymmetry == Symmetry.DIAGONALS || mSymmetry == Symmetry.QUARTER_TURN) {
      // The diagonal cuts are narrower on these folded boards.
      int index = 0;
      for (int d = 0; d < 2 * n - 1; ++d) {
        for (int r = Math.max(0, d - n + 1); r <= Math.min(d, n - 1); ++r) {
          order[index++] = r * n + d - r;
        }
      }
    } else {
      for (int index = 0; index < size; ++index) {
        order[index] = index;
      }
    }
    final int[] rank = new int[size];
    for (int index = 0; index < size; ++index) {
      rank[order[index]] = index;
    }
    final int[] ids = new int[size];
    int distinct = 0;
    for (int index = 0; index < size; ++index) {
      final int c = order[index];
      int first = index;
      for (final int[] map : transforms) {
        first = Math.min(first, rank[map[c]]);
      }
      ids[c] = first == index ? distinct++ : ids[order[first]];
    }
    return ids;
  }

  private NonTouchingPlacementCounter orbits(final int n) {
    final int size = Math.multiplyExact(n, n);
    final int[][] transforms = new int[mSymmetry.mTransforms.length][size];
    for (int t = 0; t < transforms.length; ++t) {
      for (int c = 0; c < size; ++c) {
        final int[] p = transform(c / n, c % n, n, mSymmetry.mTransforms[t]);
        transforms[t][c] = p[0] * n + p[1];
      }
    }
    final int[] ids = quotient(transforms, n, size);
    final NonTouchingPlacementCounter anchors = new NonTouchingPlacementCounter();
    final Set<BitSet> seen = new HashSet<>();
    for (final Shape shape : mShapes) {
      for (int r = 0; r + shape.mHeight <= n; ++r) {
        for (int c = 0; c + shape.mWidth <= n; ++c) {
          final BitSet piece = new BitSet(size);
          for (final int cell : shape.mCells) {
            piece.set((r + cell / shape.mWidth) * n + c + cell % shape.mWidth);
          }
          if (!seen.add(piece)) {
            continue;
          }
          final List<BitSet> orbit = new ArrayList<>();
          orbit.add(piece);
          for (int t = 1; t < transforms.length; ++t) {
            final BitSet image = new BitSet(size);
            for (int k = piece.nextSetBit(0); k >= 0; k = piece.nextSetBit(k + 1)) {
              image.set(transforms[t][k]);
            }
            if (seen.add(image)) {
              orbit.add(image);
            }
          }
          final BitSet occupied = new BitSet(size);
          final BitSet halo = new BitSet(size);
          boolean valid = true;
          int start = Integer.MAX_VALUE;
          for (final BitSet member : orbit) {
            if (member.intersects(halo)) {
              valid = false;
              break;
            }
            occupied.or(member);
            for (int k = member.nextSetBit(0); k >= 0; k = member.nextSetBit(k + 1)) {
              blockNeighbors(halo, k, n, size);
              start = Math.min(start, ids[k]);
            }
          }
          if (valid) {
            anchors.add(start, mask(occupied, ids, start), mask(halo, ids, start));
          }
        }
      }
    }
    return anchors;
  }

  @Override
  public Z next() {
    // Every nonempty component orbit occupies its first quotient cell.
    // Choose at most one orbit there, forbidding its halo to later ones.
    return orbits(++mN).count();
  }
}
