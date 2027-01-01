package irvine.oeis.a402;

import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A402351 Number of non-equivalent self-avoiding closed routes of length 2*n for an antelope, where equivalence is up to translation, rotation, and reflection.
 * @author Sean A. Irvine
 */
public class A402351 extends Sequence1 {

  private static final int[] DX = {3, 3, -3, -3, 4, 4, -4, -4};
  private static final int[] DY = {4, -4, 4, -4, 3, -3, 3, -3};

  // Dihedral symmetries of the square.
  private static final int[][] SYM = {
    {1, 0, 0, 1},
    {0, -1, 1, 0},
    {-1, 0, 0, -1},
    {0, 1, -1, 0},
    {1, 0, 0, -1},
    {-1, 0, 0, 1},
    {0, 1, 1, 0},
    {0, -1, -1, 0}
  };

  private int mN = 0;
  private int mLength;
  private int[] mPath;
  private Set<Long> mVisited;
  private Set<String> mSeen;

  private static long point(final int x, final int y) {
    return (((long) x) << 32) ^ (y & 0xffffffffL);
  }

  private static int direction(final int x, final int y) {
    for (int k = 0; k < 8; ++k) {
      if (DX[k] == x && DY[k] == y) {
        return k;
      }
    }
    throw new IllegalStateException();
  }

  /**
   * Canonicalize a closed route, fixing its first jump to (3,4).
   * @return canonical representation
   */
  private String canonical() {
    String best = null;
    final char[] candidate = new char[mLength];

    for (int reverse = 0; reverse < 2; ++reverse) {
      for (int shift = 0; shift < mLength; ++shift) {
        final int first = reverse == 0 ? shift : (shift - 1 + mLength) % mLength;
        final int firstSign = reverse == 0 ? 1 : -1;
        final int fx = firstSign * DX[mPath[first]];
        final int fy = firstSign * DY[mPath[first]];
        // Find the unique symmetry mapping the first jump to (3,4).
        for (final int[] s : SYM) {
          if (s[0] * fx + s[1] * fy != 3 || s[2] * fx + s[3] * fy != 4) {
            continue;
          }
          for (int j = 0; j < mLength; ++j) {
            final int k = reverse == 0 ? (shift + j) % mLength : (shift - j - 1 + mLength) % mLength;
            final int sign = reverse == 0 ? 1 : -1;
            final int x = sign * DX[mPath[k]];
            final int y = sign * DY[mPath[k]];
            candidate[j] = (char) direction(s[0] * x + s[1] * y, s[2] * x + s[3] * y);
          }
          final String key = new String(candidate);
          if (best == null || key.compareTo(best) < 0) {
            best = key;
          }
          break;
        }
      }
    }
    return best;
  }

  private void search(final int x, final int y, final int depth) {
    for (int d = 0; d < 8; ++d) {
      final int nx = x + DX[d];
      final int ny = y + DY[d];
      if (nx == 0 && ny == 0) {
        if (depth + 1 == mLength) {
          mPath[depth] = d;
          mSeen.add(canonical());
        }
      } else if (depth + 1 < mLength) {
        final long p = point(nx, ny);
        if (mVisited.add(p)) {
          mPath[depth] = d;
          search(nx, ny, depth + 1);
          mVisited.remove(p);
        }
      }
    }
  }

  @Override
  public Z next() {
    ++mN;
    mLength = 2 * mN;
    mPath = new int[mLength];
    mVisited = new HashSet<>();
    mSeen = new HashSet<>();

    // Fix the first jump by symmetry.
    mPath[0] = 0;
    mVisited.add(point(0, 0));
    mVisited.add(point(3, 4));
    search(3, 4, 1);
    return Z.valueOf(mSeen.size());
  }
}
