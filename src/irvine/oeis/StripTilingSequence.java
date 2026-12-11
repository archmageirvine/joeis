package irvine.oeis;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import irvine.math.function.Functions;
import irvine.math.lattice.Animal;
import irvine.math.lattice.Lattice;
import irvine.math.lattice.Lattices;
import irvine.math.lattice.PolyominoCode;
import irvine.math.z.Z;

/**
 * Tiling counts for a fixed-width rectangle, by length.
 * @author Gregory Morse
 */
public class StripTilingSequence extends Sequence0 {

  private static final Lattice GRID = Lattices.Z2;
  private static final long MARKED = Long.MIN_VALUE;
  private static final Animal MONOMINO = animal(0, 0);
  private static final Animal DOMINO = animal(0, 0, 1, 0);
  private static final Animal STRAIGHT = animal(0, 0, 1, 0, 2, 0);
  private static final Animal RIGHT = animal(0, 0, 1, 0, 0, 1);
  private static final Animal SQUARE = animal(0, 0, 1, 0, 0, 1, 1, 1);

  /** Tile sets in the rectangle-count families. */
  public enum Tiles {
    /** Dominoes and straight trominoes. */
    DOMINO_STRAIGHT(DOMINO, STRAIGHT),
    /** Dominoes and right trominoes. */
    DOMINO_RIGHT(DOMINO, RIGHT),
    /** Dominoes and both trominoes. */
    DOMINO_TROMINO(DOMINO, STRAIGHT, RIGHT),
    /** Monominoes and both trominoes. */
    MONOMINO_TROMINO(MONOMINO, STRAIGHT, RIGHT),
    /** Monominoes and right trominoes. */
    MONOMINO_RIGHT(MONOMINO, RIGHT),
    /** Straight trominoes and squares of side two. */
    SQUARE_STRAIGHT(SQUARE, STRAIGHT),
    /** Right trominoes and squares of side two. */
    SQUARE_RIGHT(SQUARE, RIGHT);

    private final Animal[] mTiles;

    Tiles(final Animal... tiles) {
      mTiles = tiles;
    }
  }

  private final int mWidth;
  private final boolean mRequireMarked;
  private final List<Set<Long>> mPlacements;
  private final int mArea;
  private final long mColumn;
  private final long mWindow;
  private final long mRight;
  private final long mEnds;
  private final long mStarts;
  private final boolean mReflect;
  private Map<Long, Z> mCounts = Map.of(0L, Z.ONE);
  private boolean mEmpty = true;

  protected static Animal animal(final int... pairs) {
    final long[] points = new long[pairs.length / 2];
    for (int k = 0; k < points.length; ++k) {
      points[k] = GRID.toPoint(pairs[2 * k], pairs[2 * k + 1]);
    }
    return new Animal(points);
  }

  /**
   * Choose the width and free polyominoes; rotations and reflections are allowed.
   * @param width strip width
   * @param tiles tiles allowed in the strip
   */
  public StripTilingSequence(final int width, final Tiles tiles) {
    this(width, tiles.mTiles, null);
  }

  /**
   * Choose the connected free tiles, with a distinguished tile to be used once if supplied.
   * @param width strip width
   * @param tiles tiles allowed without a multiplicity restriction
   * @param marked tile required exactly once, or null if not required
   */
  protected StripTilingSequence(final int width, final Animal[] tiles, final Animal marked) {
    if (width < 1 || width >= Long.SIZE) {
      throw new IllegalArgumentException("Invalid strip width for the occupancy mask");
    }
    mWidth = width;
    mColumn = (1L << width) - 1;
    mRequireMarked = marked != null;
    mPlacements = new ArrayList<>(width);
    for (int r = 0; r < width; ++r) {
      mPlacements.add(new HashSet<>());
    }
    int area = 0;
    for (final Animal tile : tiles) {
      addOrientations(tile, 0);
      area = Functions.GCD.i(area, tile.size());
    }
    if (marked != null) {
      addOrientations(marked, MARKED);
      area = Functions.GCD.i(area, marked.size());
    }
    mArea = area;
    long occupied = 0;
    for (final Set<Long> row : mPlacements) {
      for (final long tile : row) {
        occupied |= tile & ~MARKED;
      }
    }
    final int span = Math.max(1, (Long.SIZE - Long.numberOfLeadingZeros(occupied) + width - 1) / width);
    final int cells = span * width;
    mReflect = width >= 7 && cells < Long.SIZE;
    mWindow = cells < Long.SIZE ? (1L << cells) - 1 : 0;
    mRight = cells < Long.SIZE ? mColumn << (cells - width) : 0;
    mStarts = mWindow / mColumn;
    mEnds = mStarts << (width - 1);
  }

  private long connected(long reached, final long within) {
    while (true) {
      final long adjacent = (reached & ~mEnds) << 1 | (reached & ~mStarts) >>> 1
        | reached << mWidth | reached >>> mWidth;
      final long next = reached | (adjacent & within);
      if (next == reached) {
        return reached;
      }
      reached = next;
    }
  }

  private boolean canFinish(final long profile) {
    if (mArea > 1 && mWindow != 0 && mWidth >= 7) {
      final long free = mWindow & ~profile;
      // No previously placed tile reaches the rightmost column after
      // shifting. Each empty component disconnected from it must be
      // tiled on its own, so its area is a multiple of the tile gcd.
      long pockets = free ^ connected(free & mRight, free);
      while (pockets != 0) {
        final long component = connected(pockets & -pockets, pockets);
        if (Long.bitCount(component) % mArea != 0) {
          return false;
        }
        pockets ^= component;
      }
    }
    return true;
  }

  private long representative(final long profile) {
    if (!mReflect) {
      return profile;
    }
    long reflected = profile & MARKED;
    int start = 0;
    for (long cols = profile & ~MARKED; cols != 0; cols >>>= mWidth) {
      reflected |= (Long.reverse(cols & mColumn) >>> (Long.SIZE - mWidth)) << start;
      start += mWidth;
    }
    return Math.min(profile, reflected);
  }

  private void addOrientations(final Animal tile, final long marked) {
    for (final Z oriented : PolyominoCode.orientations(tile)) {
      add(PolyominoCode.decode(oriented), marked);
    }
  }

  private void add(final Animal tile, final long marked) {
    final long[] points = tile.points();
    int anchor = Integer.MAX_VALUE;
    for (final long p : points) {
      if (GRID.ordinate(p, 0) == 0) {
        anchor = Math.min(anchor, Math.toIntExact(GRID.ordinate(p, 1)));
      }
    }
    for (int r = 0; r < mWidth; ++r) {
      long mask = 0;
      for (final long p : points) {
        final int y = r + Math.toIntExact(GRID.ordinate(p, 1)) - anchor;
        if (y < 0 || y >= mWidth) {
          mask = 0;
          break;
        }
        final long bit = GRID.ordinate(p, 0) * mWidth + y;
        if (bit >= Long.SIZE - 1) {
          throw new IllegalArgumentException("Tile exceeds the occupancy mask");
        }
        mask |= 1L << bit;
      }
      if (mask != 0) {
        mPlacements.get(r).add(mask | marked);
      }
    }
  }

  @Override
  public Z next() {
    if (mEmpty) {
      mEmpty = false;
      return mRequireMarked ? Z.ZERO : Z.ONE;
    }
    for (int r = 0; r < mWidth; ++r) {
      final long bit = 1L << r;
      final Map<Long, Z> next = new HashMap<>();
      for (final Map.Entry<Long, Z> e : mCounts.entrySet()) {
        final long occupied = e.getKey();
        if ((occupied & bit) != 0) {
          next.merge(occupied, e.getValue(), Z::add);
        } else {
          // A new tile must be anchored at this first unoccupied cell.
          for (final long tile : mPlacements.get(r)) {
            if ((occupied & tile) == 0) {
              next.merge(occupied | tile, e.getValue(), Z::add);
            }
          }
        }
      }
      mCounts = next;
    }
    final Map<Long, Z> next = new HashMap<>();
    for (final Map.Entry<Long, Z> e : mCounts.entrySet()) {
      // Remove the full column but keep the one-use tile flag.
      final long mark = e.getKey() & MARKED;
      final long profile = (e.getKey() & ~MARKED) >>> mWidth;
      if (!mReflect) {
        if (canFinish(profile)) {
          next.put(profile | mark, e.getValue());
        }
      } else if (canFinish(profile)) {
        next.merge(representative(profile | mark), e.getValue(), Z::add);
      }
    }
    mCounts = next;
    return mCounts.getOrDefault(mRequireMarked ? MARKED : 0L, Z.ZERO);
  }
}
