package irvine.oeis.ca;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Conway's Game of Life on a square torus, with exact detection of repeated states.
 * @author Gregory Morse
 */
public final class ToroidalLife {

  private static final int CHECKPOINT = 256;
  private final int mSide;
  private final int mWords;
  private final int mFlags;
  private final int mLastBit;
  private final int mLastFlag;
  private final long mTailMask;
  private final long mFlagMask;
  private final long[] mInitial;

  /**
   * Construct an empty square toroidal board.
   * @param side side length, which must be positive
   */
  public ToroidalLife(final int side) {
    if (side <= 0) {
      throw new IllegalArgumentException("Positive side length expected");
    }
    mSide = side;
    mWords = ((side - 1) >>> 6) + 1;
    mFlags = ((mWords - 1) >>> 6) + 1;
    mLastBit = (side - 1) & 63;
    mLastFlag = (mWords - 1) & 63;
    mTailMask = -1L >>> (63 - mLastBit);
    mFlagMask = -1L >>> (63 - mLastFlag);
    mInitial = new long[Math.multiplyExact(side, mWords)];
  }

  /**
   * Mark a cell alive in the starting state.
   * @param x column from the left
   * @param y row from the top
   */
  public void setAlive(final int x, final int y) {
    if (x < 0 || y < 0 || x >= mSide || y >= mSide) {
      throw new IndexOutOfBoundsException("Cell outside the torus");
    }
    mInitial[y * mWords + (x >>> 6)] |= 1L << (x & 63);
  }

  private static long key(final int i, final long value) {
    if (value == 0) {
      return 0;
    }
    final long h = value + 0x9E3779B97F4A7C15L * i;
    final long mixed = (h ^ (h >>> 30)) * 0xBF58476D1CE4E5B9L;
    return mixed ^ (mixed >>> 27);
  }

  private final class Orbit {

    private long[] mCells;
    private long[] mNext;
    private long[] mChanged = new long[mSide * mFlags];
    private long[] mNextChanged = new long[mChanged.length];
    private long mHash = 0;

    private Orbit(final long[] initial) {
      mCells = initial.clone();
      mNext = initial.clone();
      for (int y = 0; y < mSide; ++y) {
        Arrays.fill(mChanged, y * mFlags, (y + 1) * mFlags, -1L);
        mChanged[(y + 1) * mFlags - 1] = mFlagMask;
      }
      for (int i = 0; i < initial.length; ++i) {
        mHash ^= key(i, initial[i]);
      }
    }

    private long changed(final int up, final int mid, final int down, final int word) {
      return mChanged[up + word] | mChanged[mid + word] | mChanged[down + word];
    }

    private long nextWord(final int top, final int mid, final int bottom, final int j) {
      final int left = j == 0 ? mWords - 1 : j - 1;
      final int right = j == mWords - 1 ? 0 : j + 1;
      final int l = j == 0 ? mLastBit : 63;
      final int r = j == mWords - 1 ? mLastBit : 63;
      final long u = mCells[top + j];
      final long m = mCells[mid + j];
      final long d = mCells[bottom + j];
      final long ul = (u << 1) | (mCells[top + left] >>> l);
      final long ur = (u >>> 1) | ((mCells[top + right] & 1) << r);
      final long ml = (m << 1) | (mCells[mid + left] >>> l);
      final long mr = (m >>> 1) | ((mCells[mid + right] & 1) << r);
      final long dl = (d << 1) | (mCells[bottom + left] >>> l);
      final long dr = (d >>> 1) | ((mCells[bottom + right] & 1) << r);
      // Each row contributes a low bit and a carry to the neighbor count.
      final long up = ul ^ u;
      final long down = dl ^ d;
      final long a = up ^ ur;
      final long b = ml ^ mr;
      final long c = down ^ dr;
      final long ab = a ^ b;
      final long p = (ul & u) | (up & ur);
      final long q = ml & mr;
      final long t = (dl & d) | (down & dr);
      final long s = (a & b) | (ab & c);
      // Counts 2 and 3 have precisely one carry into the twos place.
      final long two = ((p ^ q) & ~(t | s)) | ((t ^ s) & ~(p | q));
      final long result = two & ((ab ^ c) | m);
      return j == mWords - 1 ? result & mTailMask : result;
    }

    private void step() {
      for (int row = 0; row < mSide; ++row) {
        final int top = row == 0 ? mSide - 1 : row - 1;
        final int bottom = row == mSide - 1 ? 0 : row + 1;
        final int a = top * mWords;
        final int b = row * mWords;
        final int c = bottom * mWords;
        final int up = top * mFlags;
        final int mid = row * mFlags;
        final int down = bottom * mFlags;
        for (int f = 0; f < mFlags; ++f) {
          final long mask = changed(up, mid, down, f);
          final int previous = f == 0 ? mFlags - 1 : f - 1;
          final int following = f == mFlags - 1 ? 0 : f + 1;
          long active = mask | (mask << 1) | (mask >>> 1)
            | (changed(up, mid, down, previous) >>> (f == 0 ? mLastFlag : 63))
            | ((changed(up, mid, down, following) & 1) << (f == mFlags - 1 ? mLastFlag : 63));
          if (f == mFlags - 1) {
            active &= mFlagMask;
          }
          long dirty = 0;
          while (active != 0) {
            final int i = Long.numberOfTrailingZeros(active);
            final int j = (f << 6) + i;
            final long m = mCells[b + j];
            final long value = nextWord(a, b, c, j);
            mNext[b + j] = value;
            if (value != m) {
              dirty |= 1L << i;
              mHash ^= key(b + j, m) ^ key(b + j, value);
            }
            active &= active - 1;
          }
          // With no changed input since the previous step, its output is
          // unchanged too; the scratch word already has this value.
          mNextChanged[mid + f] = dirty;
        }
      }
      final long[] cells = mCells;
      mCells = mNext;
      mNext = cells;
      final long[] changed = mChanged;
      mChanged = mNextChanged;
      mNextChanged = changed;
    }
  }

  private boolean same(final Orbit current, final List<long[]> checkpoints, final int term) {
    final Orbit copy = new Orbit(checkpoints.get(term / CHECKPOINT));
    for (int i = term % CHECKPOINT; i > 0; --i) {
      copy.step();
    }
    return Arrays.equals(current.mCells, copy.mCells);
  }

  /**
   * Count distinct states from the initial state through the first repeat.
   * @return the number of distinct states
   */
  public long countDistinct() {
    final Orbit current = new Orbit(mInitial);
    final Map<Long, List<Integer>> seen = new HashMap<>();
    final List<long[]> checkpoints = new ArrayList<>();
    for (int n = 0; ; ++n) {
      // Only equal hashes need reconstruction. Never trust a hash as equality.
      final List<Integer> candidates = seen.computeIfAbsent(current.mHash, h -> new ArrayList<>());
      for (final int term : candidates) {
        if (same(current, checkpoints, term)) {
          return n;
        }
      }
      candidates.add(n);
      if (n % CHECKPOINT == 0) {
        checkpoints.add(current.mCells.clone());
      }
      current.step();
    }
  }
}
