package irvine.oeis;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import irvine.math.MemoryFunction2;
import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * Counts color orbits of rectangles by the number of cells having an equal or unequal neighbor.
 * @author Gregory Morse
 */
public class ColorOrbitNeighborArray extends UpperLeftTriangle {

  private static final int MARK = 4;
  private static final int COLOR = MARK - 1;
  private static final int SAFE = 64;
  private static final int MAX_STREAM_WIDTH = 7;
  private static final int MAX_EXCEPTION_STREAM_WIDTH = 9;
  private static final int MAX_CACHED_ROUTES = 1 << 15;
  private final int mPalette;
  private final Directions mDirections;
  private final boolean mEqual;
  private final boolean mExact;
  private final int mExceptions;
  private final int mDegreeLimit;
  private int mCachedRoutes = 0;

  private final MemoryFunction2<Integer, Strip> mStrips = new MemoryFunction2<>() {
    @Override
    protected Strip compute(final Integer directions, final Integer width) {
      return new Strip(Directions.values()[directions], width, 0);
    }
  };

  /**
   * Define the neighborhood and the restriction on the number of marked cells.
   * @param palette maximum number of colors (at most four)
   * @param directions neighbor directions
   * @param equal mark cells with an equal neighbor if true, an unequal neighbor otherwise
   * @param exact require exactly half the area rounded down if true, at most that many otherwise
   */
  public ColorOrbitNeighborArray(final int palette, final Directions directions, final boolean equal, final boolean exact) {
    this(1, 1, palette, directions, equal, exact, -1, -1);
  }

  /**
   * Define a rule on the number of cells having a strict majority of matching neighbors.
   * @param palette maximum number of colors (at most four)
   * @param directions neighbor directions
   * @param equal count equal neighbors if true, unequal neighbors otherwise
   * @param exceptions number of cells at which the strict-majority condition holds
   */
  public ColorOrbitNeighborArray(final int palette, final Directions directions, final boolean equal, final int exceptions) {
    this(1, 1, palette, directions, equal, exceptions);
  }

  /**
   * Define a majority rule on an antidiagonal table with a shifted origin.
   * @param offset first sequence index
   * @param firstDimension dimension of the first square
   * @param palette maximum number of colors (at most four)
   * @param directions neighbor directions
   * @param equal count equal neighbors if true, unequal neighbors otherwise
   * @param exceptions number of cells at which the strict-majority condition holds
   */
  public ColorOrbitNeighborArray(final int offset, final int firstDimension, final int palette, final Directions directions,
                                 final boolean equal, final int exceptions) {
    this(offset, firstDimension, palette, directions, equal, true, exceptions, -1);
    if (exceptions < 0) {
      throw new IllegalArgumentException("Invalid exception count");
    }
  }

  /**
   * Define a rule on the number of cells exceeding a fixed count of matching neighbors.
   * @param offset first sequence index
   * @param firstDimension dimension of the first square
   * @param palette maximum number of colors (at most four)
   * @param directions neighbor directions
   * @param equal count equal neighbors if true, unequal neighbors otherwise
   * @param exceptions number of cells exceeding the limit
   * @param limit allowed maximum number of matching neighbors
   */
  public ColorOrbitNeighborArray(final int offset, final int firstDimension, final int palette, final Directions directions,
                                 final boolean equal, final int exceptions, final int limit) {
    this(offset, firstDimension, palette, directions, equal, true, exceptions, limit);
    if (exceptions < 0 || limit < 0 || limit > 8) {
      throw new IllegalArgumentException("Invalid degree restriction");
    }
  }

  private ColorOrbitNeighborArray(final int offset, final int firstDimension, final int palette, final Directions directions,
                                  final boolean equal, final boolean exact, final int exceptions, final int degreeLimit) {
    super(offset, firstDimension, firstDimension, -1);
    if (palette < 1 || palette > MARK) {
      throw new IllegalArgumentException("Invalid palette");
    }
    mPalette = palette;
    mDirections = directions;
    mEqual = equal;
    mExact = exact;
    mExceptions = exceptions;
    mDegreeLimit = degreeLimit;
    hasRAM(true);
  }

  private static final class State {
    private final String mFrontier;
    private final int mSeen;

    private State(final String frontier, final int seen) {
      mFrontier = frontier;
      mSeen = seen;
    }

    @Override
    public int hashCode() {
      return 31 * mFrontier.hashCode() + mSeen;
    }

    @Override
    public boolean equals(final Object obj) {
      if (!(obj instanceof State)) {
        return false;
      }
      final State other = (State) obj;
      return mSeen == other.mSeen && mFrontier.equals(other.mFrontier);
    }
  }

  private static final class Counts {
    private static final Z TWO_64 = Z.ONE.shiftLeft(64);
    private final long[] mLow;
    private long[] mHigh;
    private Z[] mLarge;
    private final int mOffset;
    private int mLower;
    private int mUpper = -1;

    private Counts(final int lower, final int upper) {
      mOffset = lower;
      mLow = new long[upper - lower + 1];
      mLower = upper + 1;
    }

    private void touch(final int k) {
      mLower = Math.min(mLower, k);
      mUpper = Math.max(mUpper, k);
    }

    private long high(final int i) {
      return mHigh == null ? 0 : mHigh[i];
    }

    private Z large(final int i) {
      return mLarge == null ? null : mLarge[i];
    }

    private static Z unsigned(final long value) {
      return value >= 0 ? Z.valueOf(value) : Z.valueOf(value).add(TWO_64);
    }

    private static Z pair(final long low, final long high) {
      return high == 0 ? unsigned(low) : unsigned(high).shiftLeft(64).add(unsigned(low));
    }

    private Z value(final int k) {
      final int i = k - mOffset;
      final Z large = large(i);
      if (large != null) {
        return large;
      }
      final long hi = high(i);
      return (mLow[i] | hi) == 0 ? null : pair(mLow[i], hi);
    }

    private void addLarge(final int k, final Z count) {
      final int i = k - mOffset;
      final Z old = value(k);
      if (mLarge == null) {
        mLarge = new Z[mLow.length];
      }
      mLarge[i] = old == null ? count : old.add(count);
      touch(k);
    }

    private void addPair(final int k, final long low, final long high) {
      final int i = k - mOffset;
      if (large(i) != null) {
        addLarge(k, pair(low, high));
        return;
      }
      final long oldLow = mLow[i];
      final long oldHigh = high(i);
      final long newLow = oldLow + low;
      final long highBeforeCarry = oldHigh + high;
      final boolean carry = Long.compareUnsigned(newLow, oldLow) < 0;
      final long newHigh = highBeforeCarry + (carry ? 1 : 0);
      if (Long.compareUnsigned(highBeforeCarry, oldHigh) < 0 || carry && newHigh == 0) {
        addLarge(k, pair(low, high));
        return;
      }
      if (mHigh != null || newHigh != 0) {
        if (mHigh == null) {
          mHigh = new long[mLow.length];
        }
        mHigh[i] = newHigh;
      }
      mLow[i] = newLow;
      touch(k);
    }

    private void add(final Counts from, final int shift, final int multiplicity) {
      final int lo = Math.max(from.mLower, mOffset - shift);
      final int hi = Math.min(from.mUpper, mOffset + mLow.length - 1 - shift);
      for (int k = lo; k <= hi; ++k) {
        final int i = k - from.mOffset;
        final Z value = from.large(i);
        if (value != null) {
          addLarge(k + shift, multiplicity == 1 ? value : value.multiply(multiplicity));
        } else {
          final long low = from.mLow[i];
          final long high = from.high(i);
          if ((low | high) != 0) {
            for (int c = 0; c < multiplicity; ++c) {
              addPair(k + shift, low, high);
            }
          }
        }
      }
    }
  }

  private static final class Step {
    private final boolean[] mIncoming;
    private final int[] mKeep;
    private final int[] mDegree;
    private final Possibilities mPossibilities;
    private final int mLower;
    private final int mUpper;
    private final Map<State, Counts> mNext = new HashMap<>();

    private Step(final boolean[] incoming, final int[] keep, final int[] degree, final Possibilities possibilities,
                 final int lower, final int upper) {
      mIncoming = incoming;
      mKeep = keep;
      mDegree = degree;
      mPossibilities = possibilities;
      mLower = lower;
      mUpper = upper;
    }
  }

  private static final class Possibilities {
    private final int[] mFuture;
    private final int[] mStopLimit;
    private final int[] mStopFuture;

    private Possibilities(final int size) {
      mFuture = new int[size];
      mStopLimit = new int[size];
      Arrays.fill(mStopLimit, -1);
      mStopFuture = new int[size];
    }
  }

  private static final class Route {
    private final State mState;
    private final int mClosed;
    private final int mOpen;
    private final int mWeight;

    private Route(final State state, final int closed, final int open, final int weight) {
      mState = state;
      mClosed = closed;
      mOpen = open;
      mWeight = weight;
    }
  }

  private final class Strip {
    private final Directions mDirections;
    private final int mWidth;
    private final int mArea;
    private final int mTarget;
    private final int[] mLast;
    private final int[] mTopDegree;
    private final int[] mInteriorDegree;
    private final ArrayList<Z> mTotals = new ArrayList<>();
    private final ArrayList<Map<State, Route[]>> mRoutes = new ArrayList<>();
    private Map<State, Counts> mCounts = new HashMap<>();
    private int[] mFrontier = new int[0];
    private int mPosition = 0;

    private Strip(final Directions directions, final int width, final int area) {
      mDirections = directions;
      mWidth = width;
      mArea = area;
      mTarget = mExceptions >= 0 ? mExceptions : (area == 0 ? -1 : area / 2);
      mLast = new int[width];
      mTopDegree = new int[width];
      mInteriorDegree = new int[width];
      for (int c = 0; c < width; ++c) {
        mRoutes.add(new HashMap<>());
        for (int dr = 0; dr <= 1; ++dr) {
          for (int dc = -1; dc <= 1; ++dc) {
            if (c + dc >= 0 && c + dc < width && directions.includes(dr, dc)) {
              mLast[c] = Math.max(mLast[c], dr * width + dc);
            }
          }
        }
        mTopDegree[c] = degree(c, 1);
        mInteriorDegree[c] = degree(width + c, 2);
      }
      final Counts start = new Counts(0, 0);
      start.addPair(0, 1, 0);
      mCounts.put(new State("", 0), start);
    }

    private int degree(final int p, final int bottom) {
      final int col = p % mWidth;
      final int row = p / mWidth;
      int total = 0;
      for (int dr = -1; dr <= 1; ++dr) {
        for (int dc = -1; dc <= 1; ++dc) {
          if (row + dr >= 0 && row + dr <= bottom && col + dc >= 0 && col + dc < mWidth
            && mDirections.includes(dr, dc)) {
            ++total;
          }
        }
      }
      return total;
    }

    private int maximumDegree(final int p) {
      if (mArea != 0 && p / mWidth == mArea / mWidth - 1) {
        return degree(p, mArea / mWidth - 1);
      }
      return p < mWidth ? mTopDegree[p] : mInteriorDegree[p % mWidth];
    }

    private int futureNeighbors(final int p, final int bottom) {
      final int row = p / mWidth;
      final int col = p % mWidth;
      int total = 0;
      for (int dr = 0; dr <= 1; ++dr) {
        for (int dc = -1; dc <= 1; ++dc) {
          if (row + dr <= bottom && col + dc >= 0 && col + dc < mWidth && p + dr * mWidth + dc > mPosition
            && mDirections.includes(dr, dc)) {
            ++total;
          }
        }
      }
      return total;
    }

    private void possibilities(final Possibilities profile, final int slot, final int p) {
      final int row = mPosition / mWidth;
      profile.mFuture[slot] = futureNeighbors(p, mArea == 0 ? row + 1 : mArea / mWidth - 1);
      if (mArea == 0 && mDegreeLimit < 0 && p / mWidth == row) {
        // The stream could stop after this row. Its degree at that
        // boundary differs from the degree if another row is added.
        profile.mStopLimit[slot] = degree(p, row) / 2;
        profile.mStopFuture[slot] = futureNeighbors(p, row);
      }
    }

    private int cutoff(final int degree) {
      return mDegreeLimit < 0 ? degree / 2 : mDegreeLimit;
    }

    private boolean marked(final int cell, final int degree) {
      if ((cell & SAFE) != 0) {
        return false;
      }
      final int count = cell / MARK;
      if (mExceptions < 0) {
        return count != 0;
      }
      return count > cutoff(degree);
    }

    private char increment(final char cell, final int degree) {
      if (mExceptions < 0) {
        return (char) (cell | MARK);
      }
      return (cell & SAFE) != 0 || marked(cell, degree) ? cell : (char) (cell + MARK);
    }

    private boolean alwaysSafe(final int cell, final int slot, final Step step) {
      if ((cell & SAFE) != 0) {
        return true;
      }
      if (step.mPossibilities == null) {
        return false;
      }
      final Possibilities p = step.mPossibilities;
      final int count = cell / MARK;
      return count + p.mFuture[slot] <= cutoff(step.mDegree[slot])
        && (p.mStopLimit[slot] < 0 || count + p.mStopFuture[slot] <= p.mStopLimit[slot]);
    }

    private Route route(final State state, final int color, final int seen, final int multiplicity, final Step step) {
      final boolean[] incoming = step.mIncoming;
      final int[] keep = step.mKeep;
      final int[] degree = step.mDegree;
      final char[] full = Arrays.copyOf(state.mFrontier.toCharArray(), incoming.length + 1);
      full[incoming.length] = (char) color;
      for (int j = 0; j < incoming.length; ++j) {
        if (incoming[j] && (((full[j] & COLOR) == color) == mEqual)) {
          full[j] = increment(full[j], degree[j]);
          full[incoming.length] = increment(full[incoming.length], degree[incoming.length]);
        }
      }
      final char[] frontier = new char[keep.length];
      final int[] translate = new int[mPalette];
      Arrays.fill(translate, -1);
      int used = 0;
      int closed = 0;
      int open = 0;
      int k = 0;
      for (int j = 0; j < full.length; ++j) {
        final int flag = full[j] & ~COLOR;
        if (k < keep.length && keep[k] == j) {
          final int u = full[j] & COLOR;
          if (translate[u] < 0) {
            translate[u] = used++;
          }
          // Keep the color, but a count that cannot reach either
          // relevant threshold need not distinguish frontier states.
          frontier[k++] = (char) (translate[u] | (alwaysSafe(full[j], j, step) ? SAFE : flag));
          if (marked(full[j], degree[j])) {
            ++open;
          }
        } else if (marked(full[j], degree[j])) {
          ++closed;
        }
      }
      return new Route(new State(new String(frontier), seen), closed, open, multiplicity);
    }

    private Route[] routes(final State state, final Step step) {
      int live = 0;
      for (int j = 0; j < step.mIncoming.length; ++j) {
        live = Math.max(live, (state.mFrontier.charAt(j) & COLOR) + 1);
      }
      final boolean forgotten = live < state.mSeen;
      final boolean fresh = state.mSeen < mPalette;
      final Route[] routes = new Route[live + (forgotten ? 1 : 0) + (fresh ? 1 : 0)];
      for (int c = 0; c < live; ++c) {
        routes[c] = route(state, c, state.mSeen, 1, step);
      }
      // Forgotten colors agree on the frontier, but every distinct
      // previously used color represents a different continuation.
      if (forgotten) {
        routes[live] = route(state, live, state.mSeen, state.mSeen - live, step);
      }
      if (fresh) {
        routes[routes.length - 1] = route(state, live, state.mSeen + 1, 1, step);
      }
      return routes;
    }

    private void extend(final Counts from, final Route route, final Step step) {
      // Cells already marked at their maximum possible degree cannot
      // become unmarked even if the rectangle stops at the current row.
      final int upper = mTarget < 0 ? step.mUpper : Math.min(step.mUpper, mTarget - route.mOpen);
      if (Math.max(step.mLower, from.mLower + route.mClosed) <= Math.min(upper, from.mUpper + route.mClosed)) {
        step.mNext.computeIfAbsent(route.mState, key -> new Counts(step.mLower, upper))
          .add(from, route.mClosed, route.mWeight);
      }
    }

    private void advance() {
      advance(mPosition + 1);
    }

    private void advance(final int placed) {
      final int col = mPosition % mWidth;
      final int row = mPosition / mWidth;
      final int len = mFrontier.length;
      final int[] indices = new int[len + 1];
      final int[] cells = new int[len + 1];
      final boolean[] incoming = new boolean[len];
      final int[] degree = new int[len + 1];
      final boolean majority = mExceptions >= 0 && mDegreeLimit < 0;
      final Possibilities possible = mExceptions < 0 ? null : new Possibilities(len + 1);
      int kept = 0;
      for (int j = 0; j < len; ++j) {
        final int u = mFrontier[j];
        final int c = u % mWidth;
        final int dr = row - u / mWidth;
        final int dc = col - c;
        if (majority) {
          degree[j] = maximumDegree(u);
        }
        if (possible != null) {
          possibilities(possible, j, u);
        }
        incoming[j] = dr <= 1 && Math.abs(dc) <= 1 && mDirections.includes(dr, dc);
        if (u + mLast[c] > mPosition) {
          indices[kept] = j;
          cells[kept++] = u;
        }
      }
      if (majority) {
        degree[len] = maximumDegree(mPosition);
      }
      if (possible != null) {
        possibilities(possible, len, mPosition);
      }
      if (mLast[col] != 0) {
        indices[kept] = len;
        cells[kept++] = mPosition;
      }
      final int[] keep = Arrays.copyOf(indices, kept);
      final int closed = placed - kept;
      // Even if all unclosed cells ultimately become marked, an exact
      // target cannot be reached below this many already marked cells.
      final int lower = mArea != 0 && mExact ? Math.max(0, mTarget - (mArea - closed)) : 0;
      final Step step = new Step(incoming, keep, degree, possible, lower, closed);
      // Outside the first two rows and the finite bottom row, each
      // column has the same relative neighbors and retention positions.
      final boolean interior = row > 1 && (mArea == 0 || row < mArea / mWidth - 1);
      final Map<State, Route[]> cache = mExceptions >= 0 && interior ? mRoutes.get(col) : null;
      for (final Map.Entry<State, Counts> e : mCounts.entrySet()) {
        final State s = e.getKey();
        Route[] routes = cache == null ? null : cache.get(s);
        if (routes == null) {
          routes = routes(s, step);
          if (cache != null && mCachedRoutes + routes.length <= MAX_CACHED_ROUTES) {
            cache.put(s, routes);
            mCachedRoutes += routes.length;
          }
        }
        for (final Route route : routes) {
          extend(e.getValue(), route, step);
        }
      }
      mFrontier = Arrays.copyOf(cells, kept);
      mCounts = step.mNext;
      ++mPosition;
    }

    private Z[] finish(final boolean byColors) {
      final Z[] totals = new Z[byColors ? mPalette + 1 : 1];
      Arrays.fill(totals, Z.ZERO);
      final int[] degree = new int[mFrontier.length];
      if (mExceptions >= 0 && mDegreeLimit < 0) {
        final int bottom = mPosition / mWidth - 1;
        for (int j = 0; j < degree.length; ++j) {
          degree[j] = degree(mFrontier[j], bottom);
        }
      }
      final int target = mTarget < 0 ? mPosition / 2 : mTarget;
      for (final Map.Entry<State, Counts> e : mCounts.entrySet()) {
        int marked = 0;
        final String word = e.getKey().mFrontier;
        for (int j = 0; j < word.length(); ++j) {
          marked += marked(word.charAt(j), degree[j]) ? 1 : 0;
        }
        final int needed = target - marked;
        final Counts c = e.getValue();
        final int first = mExact ? Math.max(c.mLower, needed) : c.mLower;
        for (int j = first; j <= Math.min(c.mUpper, needed); ++j) {
          final Z value = c.value(j);
          if (value != null) {
            final int index = byColors ? e.getKey().mSeen : 0;
            totals[index] = totals[index].add(value);
          }
        }
      }
      return totals;
    }

    private Z count(final int rows) {
      while (mTotals.size() < rows) {
        for (int c = 0; c < mWidth; ++c) {
          advance();
        }
        mTotals.add(finish(false)[0]);
      }
      return mTotals.get(rows - 1);
    }

    private Z countFinite() {
      while (mPosition < mArea) {
        advance();
      }
      return finish(false)[0];
    }

    private Z[] countParity(final int parity) {
      int placed = 0;
      while (mPosition < mArea) {
        final int r = mPosition / mWidth;
        final int c = mPosition % mWidth;
        if (((r + c) & 1) == parity) {
          advance(++placed);
        } else {
          ++mPosition;
        }
      }
      return finish(true);
    }
  }

  Z countRectangle(final int n, final int k) {
    final Directions directions = n < k ? mDirections.transpose() : mDirections;
    return new Strip(directions, Math.min(n, k), Math.multiplyExact(n, k)).countFinite();
  }

  Z countDiagonalRectangle(final int n, final int k) {
    final int width = Math.min(n, k);
    final int area = Math.multiplyExact(n, k);
    final Z[] even = new Strip(Directions.BOTH_DIAGONALS, width, area).countParity(0);
    final Z[] odd = new Strip(Directions.BOTH_DIAGONALS, width, area).countParity(1);
    Z total = Z.ZERO;
    for (int p = 0; p <= mPalette; ++p) {
      for (int q = 0; q <= mPalette; ++q) {
        final Z product = even[p].multiply(odd[q]);
        if (!product.isZero()) {
          // A global color orbit is a pair of parity orbits together
          // with a partial bijection between the colors they use.
          for (int shared = Math.max(0, p + q - mPalette); shared <= Math.min(p, q); ++shared) {
            total = total.add(product.multiply(Binomial.binomial(p, shared))
              .multiply(Binomial.binomial(q, shared)).multiply(Functions.FACTORIAL.z(shared)));
          }
        }
      }
    }
    return total;
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    if (mDirections == Directions.BOTH_DIAGONALS && mExceptions == 0 && Math.min(n, k) >= 6) {
      return countDiagonalRectangle(n, k);
    }
    final Directions directions = n < k ? mDirections.transpose() : mDirections;
    final int width = Math.min(n, k);
    // Wide table entries are evaluated separately, so a table traversal
    // does not retain several large strip frontiers at the same time.
    final int max = mExceptions < 0 ? MAX_STREAM_WIDTH : MAX_EXCEPTION_STREAM_WIDTH;
    return width > max ? countRectangle(n, k) : mStrips.get(directions.ordinal(), width).count(Math.max(n, k));
  }
}
