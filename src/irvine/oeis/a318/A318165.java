package irvine.oeis.a318;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence1;

/**
 * A318165 The n^n dots problem: minimal number of straight lines (connected at their endpoints) required to pass through n^n dots arranged in an n X n X ... X n grid.
 * @author Georg Fischer
 */
public class A318165 extends Sequence1 implements DirectSequence {

  private int mN;

  // A directed segment specified by the first and last new points assigned to it.
  private static final class Link {
    private final int[] mStart;
    private final int[] mEnd;
    private final int mPair;
    private final int mMiddle;
    private final List<Link> mNext = new ArrayList<>();

    private Link(final int[][] points, final int a, final int b) {
      mStart = points[a];
      mEnd = points[b];
      mPair = (1 << a) | (1 << b);
      int middle = 0;
      for (int i = 0; i < points.length; ++i) {
        boolean ok = true;
        for (int j = 0; j < mStart.length; ++j) {
          if (2 * points[i][j] != mStart[j] + mEnd[j]) {
            ok = false;
            break;
          }
        }
        if (ok) {
          middle = 1 << i;
          break;
        }
      }
      mMiddle = middle;
    }

    private int step(final int i) {
      return mEnd[i] - mStart[i];
    }

    // The forward ray after this pair must meet the backward ray before the next.
    // Solve two independent coordinates by Cramer's rule, then check every coordinate.
    private boolean joins(final Link next) {
      for (int i = 1; i < mStart.length; ++i) {
        for (int j = 0; j < i; ++j) {
          final int det = step(i) * next.step(j) - step(j) * next.step(i);
          if (det != 0) {
            final int x = next.mStart[i] - mEnd[i];
            final int y = next.mStart[j] - mEnd[j];
            final int t = x * next.step(j) - y * next.step(i);
            final int u = step(i) * y - step(j) * x;
            if (t * det < 0 || u * det < 0) {
              return false;
            }
            for (int k = 0; k < mStart.length; ++k) {
              if (t * step(k) + u * next.step(k) != det * (next.mStart[k] - mEnd[k])) {
                return false;
              }
            }
            return true;
          }
        }
      }
      return false; // Collinear consecutive segments can be merged.
    }

    private int longest(final int used) {
      int best = 1;
      for (final Link next : mNext) {
        if ((used & next.mPair) == 0) {
          if (next.mMiddle != 0 && (used & next.mMiddle) == 0) {
            throw new IllegalStateException("Two triples in one run");
          }
          best = Math.max(best, 1 + next.longest(used | next.mPair));
        }
      }
      return best;
    }
  }

  private static int solve(final int n) {
    final int size = Z.valueOf(n).pow(n).intValueExact();
    final int[][] points = new int[size][n];
    for (int i = 0; i < size; ++i) {
      int v = i;
      for (int j = 0; j < n; ++j) {
        points[i][j] = v % n;
        v /= n;
      }
    }
    final List<Link> links = new ArrayList<>();
    for (int a = 0; a < size; ++a) {
      for (int b = 0; b < size; ++b) {
        if (a != b) {
          links.add(new Link(points, a, b));
        }
      }
    }
    for (final Link first : links) {
      for (final Link second : links) {
        if ((first.mPair & second.mPair) == 0 && first.joins(second)) {
          first.mNext.add(second);
        }
      }
    }
    // In the square two disjoint pairs cannot be joined. Three sides suffice.
    if (n == 2 && links.stream().allMatch(link -> link.mNext.isEmpty())) {
      return size - 1;
    }
    // Assign each dot to its first visit. A run of segments adding at least two
    // dots contains at most one triple (checked exhaustively by longest).
    // Between runs at most one dot is added, so s segments cover at most 2s+1.
    int best = 0;
    for (final Link link : links) {
      if (link.mMiddle != 0) {
        best = Math.max(best, link.longest(link.mPair | link.mMiddle));
      }
    }
    if (2 * best + 1 != size) {
      throw new IllegalStateException("No matching covering path");
    }
    return best;
  }

  @Override
  public Z a(final long n) {
    if (n == 1) {
      return Z.ONE;
    }
    if (n < 2 || n > 3) {
      throw new UnsupportedOperationException("no further terms known");
    }
    return Z.valueOf(solve((int) n));
  }

  @Override
  public Z a(final Z n) {
    return a(n.longValueExact());
  }

  @Override
  public Z next() {
    return a(++mN);
  }
}
