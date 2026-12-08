package irvine.oeis;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.math.lattice.Hunter;
import irvine.math.lattice.Lattices;
import irvine.math.z.Binomial;
import irvine.math.z.Z;

/** Counts low-energy supports after compressing each run of blank tracks to one. */
final class EqualNeighborEnergyShapes {
  private static final int[] NO_RESCUE = new int[16];

  static {
    for (int sides = 0; sides < 16; ++sides) {
      for (int pads = 0; pads < 16; ++pads) {
        if ((sides & pads) == 0) {
          NO_RESCUE[sides] |= 1 << pads;
        }
      }
    }
  }

  private static final class Shape {
    private final int[] mCells;
    private final int mRows;
    private final int mCols;

    private Shape(final long[] points, final int stride) {
      int lowR = Integer.MAX_VALUE;
      int highR = Integer.MIN_VALUE;
      int lowC = Integer.MAX_VALUE;
      int highC = Integer.MIN_VALUE;
      for (final long p : points) {
        final int r = (int) Lattices.Z2.ordinate(p, 0);
        final int c = (int) Lattices.Z2.ordinate(p, 1);
        lowR = Math.min(lowR, r);
        highR = Math.max(highR, r);
        lowC = Math.min(lowC, c);
        highC = Math.max(highC, c);
      }
      mRows = highR - lowR + 1;
      mCols = highC - lowC + 1;
      mCells = new int[points.length];
      for (int k = 0; k < points.length; ++k) {
        mCells[k] = ((int) Lattices.Z2.ordinate(points[k], 0) - lowR) * stride
          + (int) Lattices.Z2.ordinate(points[k], 1) - lowC;
      }
    }
  }

  private static final class Tile {
    private final Shape mShape;
    private final int mColor;

    private Tile(final Shape shape, final int color) {
      mShape = shape;
      mColor = color;
    }
  }

  private static final class Axis {
    private final int[] mStart;
    private final int mSpan;
    private final int mGaps;
    private final int mDisplacement;

    private Axis(final int[] start, final int span, final int gaps, final int displacement) {
      mStart = start.clone();
      mSpan = span;
      mGaps = gaps;
      mDisplacement = displacement;
    }

    private int compare(final Axis other) {
      if (mSpan != other.mSpan) {
        return Integer.compare(mSpan, other.mSpan);
      }
      if (mGaps != other.mGaps) {
        return Integer.compare(mGaps, other.mGaps);
      }
      return Integer.compare(mDisplacement, other.mDisplacement);
    }
  }

  private final boolean mRequireLarge;
  private final int mStride;
  private final int[] mBoard;
  private final int[] mSites;
  private final int[] mSteps;
  private final Map<Integer, List<Shape>> mAnimals = new HashMap<>();
  private final Map<String, List<Axis>> mAxes = new HashMap<>();
  private final List<Tile> mTiles = new ArrayList<>();
  private final PackedProfileCounts mCounts = new PackedProfileCounts();

  EqualNeighborEnergyShapes(final int energy) {
    this(energy, false);
  }

  EqualNeighborEnergyShapes(final int energy, final boolean requireLarge) {
    mRequireLarge = requireLarge;
    mStride = 2 * energy + 3;
    mBoard = new int[mStride * mStride];
    mSites = new int[energy];
    mSteps = new int[] {-mStride, mStride, -1, 1};
    components(energy, 1, 2, 0, false);
    mAnimals.clear();
    mAxes.clear();
  }

  private List<Shape> animals(final int cells) {
    final List<Shape> shapes = new ArrayList<>();
    final Hunter hunter = new Hunter(Lattices.Z2, true);
    hunter.setKeeper((animal, forbidden) -> shapes.add(new Shape(animal.points(), mStride)));
    hunter.count(cells);
    return shapes;
  }

  private static void placeAxis(final int[] lengths, final int[] positions, final List<Axis> result,
                                final int used, final int prev, final int start, final int end, final int gaps) {
    if (Integer.bitCount(used) == lengths.length) {
      // The midpoint sum changes sign under reflection in this axis.
      int midpoint = -lengths.length * end;
      for (int k = 0; k < lengths.length; ++k) {
        midpoint += 2 * positions[k] + lengths[k] - 1;
      }
      if (midpoint <= 0) {
        result.add(new Axis(positions, end + 1, gaps, -midpoint));
      }
      return;
    }
    for (int k = 0; k < lengths.length; ++k) {
      if ((used & (1 << k)) == 0) {
        final int stop = used == 0 ? 0 : end + 2;
        for (int offset = start + (k < prev ? 1 : 0); offset <= stop; ++offset) {
          positions[k] = offset;
          placeAxis(lengths, positions, result, used | (1 << k), k, offset,
            Math.max(end, offset + lengths[k] - 1), gaps + (used != 0 && offset > end + 1 ? 1 : 0));
        }
      }
    }
  }

  private List<Axis> axes(final int[] lengths) {
    return mAxes.computeIfAbsent(Arrays.toString(lengths), k -> {
      final List<Axis> result = new ArrayList<>();
      placeAxis(lengths, new int[lengths.length], result, 0, -1, 0, -1, 0);
      return result;
    });
  }

  private void erase(final int size) {
    for (int k = 0; k < size; ++k) {
      mBoard[mSites[k]] = 0;
    }
  }

  private int badPads(final int height, final int width, final int size) {
    int bad = 0;
    for (int k = 0; k < size; ++k) {
      for (final int delta : mSteps) {
        final int p = mSites[k] + delta;
        if (mBoard[p] == 0) {
          final int r = p / mStride;
          final int c = p % mStride;
          if (r > 0 && r <= height && c > 0 && c <= width
            && (r == 1 || mBoard[p - mStride] != 0) && (r == height || mBoard[p + mStride] != 0)
            && (c == 1 || mBoard[p - 1] != 0) && (c == width || mBoard[p + 1] != 0)) {
            final int need = (r == 1 ? 8 : 0) | (r == height ? 4 : 0) | (c == 1 ? 2 : 0) | (c == width ? 1 : 0);
            bad |= NO_RESCUE[need];
          }
        }
      }
    }
    return bad;
  }

  private void accumulate(final Axis rows, final Axis cols, final int multiplicity) {
    int size = 0;
    for (int k = 0; k < mTiles.size(); ++k) {
      final Tile tile = mTiles.get(k);
      final int origin = (rows.mStart[k] + 1) * mStride + cols.mStart[k] + 1;
      for (final int c : tile.mShape.mCells) {
        final int p = origin + c;
        if (mBoard[p] != 0 || mBoard[p - 1] == tile.mColor || mBoard[p + 1] == tile.mColor
          || mBoard[p - mStride] == tile.mColor || mBoard[p + mStride] == tile.mColor) {
          erase(size);
          return;
        }
      }
      for (final int c : tile.mShape.mCells) {
        final int p = origin + c;
        mBoard[p] = tile.mColor;
        mSites[size++] = p;
      }
    }
    final int bad = badPads(rows.mSpan, cols.mSpan, size);
    erase(size);
    for (int good = ~bad & 0xffff; good != 0; good &= good - 1) {
      final int pad = Integer.numberOfTrailingZeros(good);
      final int rPads = Integer.bitCount(pad >>> 2);
      final int cPads = Integer.bitCount(pad & 3);
      final int h = rows.mSpan + rPads;
      final int w = cols.mSpan + cPads;
      if (h >= 2 && w >= 2) {
        final long key = ((h * (long) mStride + rows.mGaps + rPads) * mStride + w) * mStride + cols.mGaps + cPads;
        mCounts.add(key, multiplicity, null);
      }
    }
  }

  private boolean ordered(final Axis rows, final Axis cols) {
    for (int k = 1; k < mTiles.size(); ++k) {
      final Tile a = mTiles.get(k - 1);
      final Tile b = mTiles.get(k);
      if (a.mColor == b.mColor && a.mShape == b.mShape
        && (rows.mStart[k - 1] > rows.mStart[k]
        || (cols != null && rows.mStart[k - 1] == rows.mStart[k] && cols.mStart[k - 1] >= cols.mStart[k]))) {
        return false;
      }
    }
    return true;
  }

  private void placements() {
    final List<Axis> rowAxes = axes(mTiles.stream().mapToInt(t -> t.mShape.mRows).toArray());
    final List<Axis> colAxes = axes(mTiles.stream().mapToInt(t -> t.mShape.mCols).toArray());
    for (final Axis rows : rowAxes) {
      if (ordered(rows, null)) {
        for (final Axis cols : colAxes) {
          final int relation = rows.compare(cols);
          if (relation <= 0 && ordered(rows, cols)) {
            // Reflection can exchange unequal midpoint signs; transposition can
            // exchange unequal axis summaries. Zero/equal cases are kept as-is.
            final int orbit = 1 << ((rows.mDisplacement == 0 ? 0 : 1)
              + (cols.mDisplacement == 0 ? 0 : 1) + (relation == 0 ? 0 : 1));
            accumulate(rows, cols, orbit);
          }
        }
      }
    }
  }

  private void components(final int energy, final int minRoot, final int minSize, final int minShape, final boolean large) {
    if (mRequireLarge && !large && energy < 8) {
      return;
    }
    if (energy == 0) {
      placements();
      return;
    }
    for (int root = minRoot; 2 * root * root <= energy; ++root) {
      for (int size = root == minRoot ? minSize : 2; size * root * root <= energy; ++size) {
        final int remaining = energy - size * root * root;
        if (remaining == 0 || remaining >= 2 * root * root) {
          final List<Shape> shapes = mAnimals.computeIfAbsent(size, this::animals);
          for (int k = root == minRoot && size == minSize ? minShape : 0; k < shapes.size(); ++k) {
            mTiles.add(new Tile(shapes.get(k), root));
            components(remaining, root, size, k, large || root > 1);
            mTiles.remove(mTiles.size() - 1);
          }
        }
      }
    }
  }

  private static Z stretch(final int side, final int span, final int gaps) {
    if (side < span) {
      return Z.ZERO;
    }
    // Distribute additional blank tracks among the gaps that are already present.
    return gaps == 0 ? (side == span ? Z.ONE : Z.ZERO)
      : Binomial.binomial((long) side - span + gaps - 1, gaps - 1);
  }

  Z count(final int n) {
    Z total = Z.ZERO;
    for (int k = 0; k < mCounts.capacity(); ++k) {
      final long count = mCounts.count(k);
      if (count != 0) {
        final long key = mCounts.key(k);
        final int cGaps = (int) (key % mStride);
        final int w = (int) (key / mStride % mStride);
        final int rGaps = (int) (key / mStride / mStride % mStride);
        final int h = (int) (key / mStride / mStride / mStride);
        final Z mult = count < 0 ? mCounts.large(key) : Z.valueOf(count);
        total = total.add(mult.multiply(stretch(n, h, rGaps)).multiply(stretch(n, w, cGaps)));
      }
    }
    return total;
  }
}
