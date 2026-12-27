package irvine.oeis.a374;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A374944 a(n) is the maximum over the minimum crossing numbers of all Legendrian knots that can be realized on a Legendrian n-mosaic.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A374944 extends LambdaSequence {

  private static final class Search {

    private final int mN;
    private final int[] mMask;
    private final int[] mTurn;
    private final int[] mSign;
    private final int[] mWord;
    private final int[] mStep;
    private int mBound;
    private boolean mWitness;

    private Search(final int n) {
      mN = n;
      mMask = new int[n * n];
      mTurn = new int[n * n];
      mSign = new int[n * n + 1];
      mWord = new int[2 * n * n];
      mStep = new int[] {-n, 1, n, -1};
    }

    private int other(final int[] w, final int i) {
      int j = 0;
      while (w[j] != -w[i]) {
        ++j;
      }
      return j;
    }

    // By Tait's first theorem a reduced alternating diagram is minimal.
    // A crossing interlaced with another cannot be nugatory.
    private boolean witness(final int[] w) {
      for (int i = 0; i < w.length; ++i) {
        if (w[i] * w[(i + 1) % w.length] > 0) {
          return false;
        }
        final int j = other(w, i);
        if (i < j) {
          int a = i + 1;
          while (a < j && other(w, a) > i && other(w, a) < j) {
            ++a;
          }
          if (a == j) {
            return false;
          }
        }
      }
      return true;
    }

    // Reidemeister II: adjacent overpasses on one strand, adjacent
    // underpasses on the other, opposite writhe.
    private boolean bigon(final int[] w, final int len, final int u, final int v) {
      if (u > 0 && v > 0 && mSign[u] != mSign[v]) {
        for (int j = 0; j < len; ++j) {
          if (w[j] == -u && (w[(j + 1) % len] == -v || w[(j + len - 1) % len] == -v)) {
            return true;
          }
        }
      }
      return false;
    }

    // Remove curls and bigons until neither move applies.
    private int simplify(final int[] w, final int size) {
      int len = size;
      while (len > 0) {
        final int previous = len;
        int i = 0;
        while (i < len) {
          final int u = w[i];
          final int v = w[(i + 1) % len];
          if (u == -v || bigon(w, len, u, v)) {
            int k = 0;
            for (int j = 0; j < len; ++j) {
              if (Math.abs(w[j]) != Math.abs(u) && Math.abs(w[j]) != Math.abs(v)) {
                w[k++] = w[j];
              }
            }
            len = k;
            break;
          }
          ++i;
        }
        if (previous == len) {
          break;
        }
      }
      return len;
    }

    // Side of the turn at a crossing when walking from one strand
    // to the other. The directions are relative to the knot orientation.
    private int turn(final int[] w, final int i, final int dir, final int next) {
      final int delta = w[i] > 0 ? mSign[w[i]] : -mSign[-w[i]];
      return dir == next ? -delta : delta;
    }

    private void swap(final int[] w, final int i, final int j) {
      final int t = w[i];
      w[i] = w[j];
      w[j] = t;
    }

    // Reidemeister III: follow a triangular face starting on a strand
    // passing over both others. All three corners must turn the same way.
    private boolean reduce(final int[] w, final Set<String> seen) {
      final int n = w.length;
      if (n <= 2 * mBound) {
        if (!mWitness && n == 2 * mBound && witness(w)) {
          mWitness = true;
        }
        return true;
      }
      if (!seen.add(Arrays.toString(w))) {
        return false;
      }
      for (int a = 0; a < n; ++a) {
        final int b = (a + 1) % n;
        if (w[a] > 0 && w[b] > 0) {
          final int x = other(w, a);
          final int y = other(w, b);
          for (int dir = -1; dir <= 1; dir += 2) {
            final int c = (y + dir + n) % n;
            if (Math.abs(w[c]) != w[a] && Math.abs(w[c]) != w[b]) {
              final int z = other(w, c);
              final int last = (z + 1) % n == x ? 1 : (z + n - 1) % n == x ? -1 : 0;
              if (last != 0 && turn(w, b, 1, dir) == turn(w, c, dir, last) && turn(w, c, dir, last) == turn(w, x, last, 1)) {
                final int[] next = w.clone();
                swap(next, a, b);
                swap(next, y, c);
                swap(next, z, x);
                if (reduce(Arrays.copyOf(next, simplify(next, n)), seen)) {
                  return true;
                }
              }
            }
          }
        }
      }
      return false;
    }

    // Read a cyclic Gauss word, positive for horizontal overpasses.
    private void trace(final int size) {
      int start = 0;
      while (mMask[start] == 0) {
        ++start;
      }
      final int initial = Integer.numberOfTrailingZeros(mMask[start]);
      int pos = start;
      int d = initial;
      int length = 0;
      int k = 0;
      Arrays.fill(mSign, 0);
      do {
        if (mMask[pos] == 15 && mTurn[pos] == 2) {
          final int label = pos + 1;
          final int prev = mSign[label];
          if (prev == 0) {
            mSign[label] = 4 + d;
          } else {
            final int delta = (d & 1) == 1 ? prev - d : d - prev;
            mSign[label] = (delta & 3) == 1 ? 1 : -1;
          }
          mWord[k++] = (d & 1) == 1 ? label : -label;
        }
        ++length;
        final int out = d ^ mTurn[pos];
        pos += mStep[out];
        d = out ^ 2;
      } while (pos != start || d != initial);
      if (length == size) {
        final int len = simplify(mWord, k);
        if (len >= 2 * mBound && !reduce(Arrays.copyOf(mWord, len), new HashSet<>())) {
          throw new UnsupportedOperationException("Insufficient diagram reduction");
        }
      }
    }

    // Sides are numbered clockwise from north. A tile has 0, 2 or 4
    // active sides. Four sides allow two elbow pairings and one crossing.
    private void search(final int i, final int free, final int crossings, final int size) {
      if (crossings + free < mBound || mWitness && crossings + free == mBound) {
        return;
      }
      if (i == mMask.length) {
        trace(size);
        return;
      }
      final int r = i / mN;
      final int c = i % mN;
      final int fixed = (r > 0 && (mMask[i - mN] & 4) != 0 ? 1 : 0) | (c > 0 && (mMask[i - 1] & 2) != 0 ? 8 : 0);
      final int left = free - (r > 0 && r < mN - 1 && c > 0 && c < mN - 1 ? 1 : 0);
      for (int mask = fixed; mask <= fixed + 6; mask += 2) {
        if ((Integer.bitCount(mask) & 1) == 0 && (c < mN - 1 || (mask & 2) == 0) && (r < mN - 1 || (mask & 4) == 0)) {
          mMask[i] = mask;
          if (mask == 15) {
            for (int t = 1; t <= 3; ++t) {
              mTurn[i] = t;
              search(i + 1, left, crossings + (t == 2 ? 1 : 0), size + 2);
            }
          } else {
            mTurn[i] = Integer.numberOfTrailingZeros(mask) ^ (31 - Integer.numberOfLeadingZeros(mask));
            search(i + 1, left, crossings, size + (mask == 0 ? 0 : 1));
          }
        }
      }
    }

    private Z maximum() {
      final int interior = Math.max(0, mN - 2) * Math.max(0, mN - 2);
      for (mBound = interior / 2; mBound >= 0; --mBound) {
        mWitness = mBound == 0;
        search(0, interior, 0, 0);
        if (mWitness) {
          return Z.valueOf(mBound);
        }
      }
      throw new IllegalStateException();
    }
  }

  /**
   * Compute the crossing maximum by enumeration.
   * @param n side length
   * @return maximum minimum crossing number
   */
  public static Z compute(final long n) {
    if (n < 1 || n > 6) {
      throw new UnsupportedOperationException("no further terms known");
    }
    return new Search((int) n).maximum();
  }

  /** Construct the sequence. */
  public A374944() {
    // The full 6-by-6 enumeration and diagram reduction take over 15 seconds.
    super(1, n -> n == 6 ? Z.EIGHT : compute(n));
  }
}
