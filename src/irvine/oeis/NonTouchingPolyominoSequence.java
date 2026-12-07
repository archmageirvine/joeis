package irvine.oeis;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Comparator;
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

  private static final class Orbit {
    private final BitSet mOccupied;
    private final BitSet mHalo;

    private Orbit(final BitSet occupied, final BitSet halo) {
      mOccupied = occupied;
      mHalo = halo;
    }

    private int anchor(final int[] ids) {
      int start = Integer.MAX_VALUE;
      for (int c = mOccupied.nextSetBit(0); c >= 0; c = mOccupied.nextSetBit(c + 1)) {
        start = Math.min(start, ids[c]);
      }
      return start;
    }
  }

  private enum Sweep {
    ROW,
    DIAGONAL,
    SNAKE_ROW,
    SNAKE_DIAGONAL,
    SQUARE_SHELL,
    TOWARD_DIAGONAL,
    REVERSE_DIAGONAL;

    private long rank(final int cell, final int n) {
      final int r = cell / n;
      final int c = cell % n;
      switch (this) {
        case DIAGONAL:
          return (r + c) * (long) n + r;
        case SNAKE_ROW:
          return r * (long) n + ((r & 1) == 0 ? c : n - 1 - c);
        case SNAKE_DIAGONAL:
          return (r + c) * (long) n + (((r + c) & 1) == 0 ? r : n - 1 - r);
        case SQUARE_SHELL:
          return Math.max(r, c) * (long) n * n + cell;
        case TOWARD_DIAGONAL:
          return -Math.abs(r - c) * (long) n * n + cell;
        case REVERSE_DIAGONAL:
          return -((r + c) * (long) n + r);
        default:
          return cell;
      }
    }
  }

  private final List<Shape> mShapes = new ArrayList<>();
  private final Symmetry mSymmetry;
  private final boolean mPlacementFrontier;
  private int mN;

  /**
   * Construct the sequence.
   * @param offset first side length
   * @param shape rows of a connected polyomino, with ones occupied and hyphens separating rows
   * @param symmetry symmetry imposed on the array
   */
  public NonTouchingPolyominoSequence(final int offset, final String shape, final Symmetry symmetry) {
    this(offset, shape, symmetry, false);
  }

  /**
   * Choose whether the transfer records blocked cells or excluded placements.
   * @param offset first side length
   * @param shape rows of a connected polyomino
   * @param symmetry symmetry imposed on the array
   * @param placementFrontier true to distinguish only excluded future placements
   */
  public NonTouchingPolyominoSequence(final int offset, final String shape, final Symmetry symmetry, final boolean placementFrontier) {
    super(offset);
    mN = offset - 1;
    mSymmetry = symmetry;
    mPlacementFrontier = placementFrontier;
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

  private Sweep defaultSweep() {
    if (mSymmetry == Symmetry.DIAGONAL || mSymmetry == Symmetry.DIAGONALS || mSymmetry == Symmetry.QUARTER_TURN) {
      return Sweep.DIAGONAL;
    }
    return Sweep.ROW;
  }

  private static int[] quotient(final int[][] transforms, final int n, final int size, final Sweep sweep) {
    return quotient(transforms, n, size, sweep, false);
  }

  private static int[] quotient(final int[][] transforms, final int n, final int size, final Sweep sweep, final boolean mirror) {
    final Integer[] order = new Integer[size];
    final int[] rank = new int[size];
    for (int index = 0; index < size; ++index) {
      order[index] = index;
    }
    if (sweep != Sweep.ROW) {
      Arrays.sort(order, Comparator.comparingLong(c -> sweep.rank(mirror ? c / n * n + n - 1 - c % n : c, n)));
    }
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

  private static double sweepCost(final List<Orbit> orbits, final int[] ids) {
    final int[] first = new int[ids.length];
    final int[] last = new int[ids.length];
    Arrays.fill(first, Integer.MAX_VALUE);
    Arrays.fill(last, -1);
    for (final Orbit orbit : orbits) {
      final int anchor = orbit.anchor(ids);
      for (int c = orbit.mHalo.nextSetBit(0); c >= 0; c = orbit.mHalo.nextSetBit(c + 1)) {
        first[ids[c]] = Math.min(first[ids[c]], anchor);
      }
      for (int c = orbit.mOccupied.nextSetBit(0); c >= 0; c = orbit.mOccupied.nextSetBit(c + 1)) {
        last[ids[c]] = Math.max(last[ids[c]], anchor);
      }
    }
    // At a cut, only cells in a past halo and a future footprint can matter.
    // Sum an upper bound on the number of frontier states at each cut.
    final int[] delta = new int[ids.length + 1];
    for (int c = 0; c < ids.length; ++c) {
      if (first[c] < last[c]) {
        ++delta[first[c] + 1];
        --delta[last[c] + 1];
      }
    }
    double cost = 0;
    int active = 0;
    for (final int change : delta) {
      active += change;
      cost += Math.scalb(1.0, active);
    }
    return cost;
  }

  private List<Orbit> orbits(final int n, final int size, final int[][] transforms) {
    final List<Orbit> result = new ArrayList<>();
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
          for (final BitSet member : orbit) {
            if (member.intersects(halo)) {
              valid = false;
              break;
            }
            occupied.or(member);
            for (int k = member.nextSetBit(0); k >= 0; k = member.nextSetBit(k + 1)) {
              blockNeighbors(halo, k, n, size);
            }
          }
          if (valid) {
            result.add(new Orbit(occupied, halo));
          }
        }
      }
    }
    return result;
  }

  private static Z countPlacementFrontier(final List<Orbit> orbits, final int[] ids) {
    orbits.sort(Comparator.comparingInt(o -> o.anchor(ids)));
    final BitSet[] atCell = new BitSet[ids.length];
    final int size = orbits.size();
    final int[] group = new int[size];
    int last = -1;
    int groups = 0;
    for (int i = 0; i < size; ++i) {
      final Orbit orbit = orbits.get(i);
      final int anchor = orbit.anchor(ids);
      if (anchor != last) {
        ++groups;
        last = anchor;
      }
      group[i] = groups - 1;
      for (int c = orbit.mOccupied.nextSetBit(0); c >= 0; c = orbit.mOccupied.nextSetBit(c + 1)) {
        if (atCell[c] == null) {
          atCell[c] = new BitSet();
        }
        atCell[c].set(i);
      }
    }
    final BitSet[] conflicts = new BitSet[size];
    final int[] first = group.clone();
    for (int i = 0; i < size; ++i) {
      final BitSet halo = orbits.get(i).mHalo;
      final BitSet overlap = new BitSet();
      for (int c = halo.nextSetBit(0); c >= 0; c = halo.nextSetBit(c + 1)) {
        if (atCell[c] != null) {
          overlap.or(atCell[c]);
        }
      }
      overlap.clear(0, i + 1);
      for (int j = overlap.nextSetBit(i + 1); j >= 0; j = overlap.nextSetBit(j + 1)) {
        if (group[j] == group[i]) {
          overlap.clear(j);
        } else {
          first[j] = Math.min(first[j], group[i]);
        }
      }
      conflicts[i] = overlap;
    }
    return countSlotted(group, groups, first, conflicts);
  }

  private static Z countSlotted(final int[] group, final int groups, final int[] first, final BitSet[] conflicts) {
    final int[] slot = new int[group.length];
    final int[] end = new int[group.length + 1];
    Arrays.fill(end, -1);
    final Integer[] order = new Integer[group.length];
    for (int i = 0; i < order.length; ++i) {
      order[i] = i;
    }
    Arrays.sort(order, Comparator.comparingInt(i -> first[i]));
    final Z[] enter = new Z[groups];
    final Z[] leave = new Z[groups];
    Arrays.fill(enter, Z.ZERO);
    Arrays.fill(leave, Z.ZERO);
    for (final int i : order) {
      if (first[i] != group[i]) {
        int s = 1;
        // The retiring placement and a placement admitted in the same
        // step must not share a slot. Their intervals include both ends.
        while (end[s] >= first[i]) {
          ++s;
        }
        end[s] = group[i];
        slot[i] = s;
        enter[first[i]] = enter[first[i]].setBit(s);
        leave[group[i]] = leave[group[i]].setBit(s);
      }
    }
    final Z[] live = new Z[groups];
    Z active = Z.ZERO;
    for (int g = 0; g < groups; ++g) {
      active = active.or(enter[g]).andNot(leave[g]);
      live[g] = active;
    }
    final NonTouchingPlacementCounter transfer = new NonTouchingPlacementCounter();
    for (int i = 0; i < slot.length; ++i) {
      Z excluded = Z.ZERO;
      for (int j = conflicts[i].nextSetBit(0); j >= 0; j = conflicts[i].nextSetBit(j + 1)) {
        excluded = excluded.setBit(slot[j]);
      }
      // Placements with the same anchor overlap. The shared dummy bit
      // is never blocked; only the assigned slot tests this placement.
      transfer.add(group[i], Z.ONE.setBit(slot[i]), excluded);
    }
    return transfer.countFixedSlots(live);
  }

  @Override
  public Z next() {
    final int n = ++mN;
    final int size = Math.multiplyExact(n, n);
    final int[][] transforms = new int[mSymmetry.mTransforms.length][size];
    for (int t = 0; t < transforms.length; ++t) {
      for (int c = 0; c < size; ++c) {
        final int[] p = transform(c / n, c % n, n, mSymmetry.mTransforms[t]);
        transforms[t][c] = p[0] * n + p[1];
      }
    }
    final List<Orbit> orbits = orbits(n, size, transforms);
    if (orbits.isEmpty()) {
      return Z.ONE;
    }
    if (mPlacementFrontier) {
      final boolean diagonal = mSymmetry == Symmetry.DIAGONAL;
      return countPlacementFrontier(orbits, quotient(transforms, n, size, diagonal ? Sweep.DIAGONAL : Sweep.SQUARE_SHELL, diagonal));
    }
    final Sweep baseline = defaultSweep();
    int[] ids = quotient(transforms, n, size, baseline);
    if (mSymmetry == Symmetry.DIAGONAL || mSymmetry == Symmetry.DIAGONALS || mSymmetry == Symmetry.HALF_TURN) {
      double best = sweepCost(orbits, ids);
      for (final Sweep sweep : Sweep.values()) {
        if (sweep != baseline) {
          final int[] alternative = quotient(transforms, n, size, sweep);
          final double cost = sweepCost(orbits, alternative);
          if (cost < best) {
            best = cost;
            ids = alternative;
          }
        }
      }
    }
    // Every nonempty component orbit occupies its first quotient cell.
    // Choose at most one orbit there, forbidding its halo to later ones.
    final NonTouchingPlacementCounter anchors = new NonTouchingPlacementCounter();
    for (final Orbit orbit : orbits) {
      final int start = orbit.anchor(ids);
      anchors.add(start, mask(orbit.mOccupied, ids, start), mask(orbit.mHalo, ids, start));
    }
    return anchors.count();
  }
}
