package irvine.oeis.a326;

import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A326747 Number of graceful labelings of the n-crown graph.
 * @author Georg Fischer
 */
public class A326747 extends LambdaSequence {

  private static final class Search {
    private final int mN;
    private final int mEdges;
    private final int[] mLabel;

    private Search(final int n) {
      if (n > 8) {
        throw new UnsupportedOperationException("Too many differences for a long");
      }
      mN = n;
      mEdges = n * (n - 1);
      mLabel = new int[2 * n];
      Arrays.fill(mLabel, -1);
    }

    private long place(final int v, final int x, final long used) {
      if (mLabel[v] >= 0) {
        return mLabel[v] == x ? used : -1;
      }
      long mask = used;
      for (int w = 1 - (v & 1); w < mLabel.length; w += 2) {
        if (w != (v ^ 1) && mLabel[w] >= 0) {
          final long bit = 1L << Math.abs(x - mLabel[w]);
          if ((mask & bit) != 0) {
            return -1;
          }
          mask |= bit;
        }
      }
      return mask;
    }

    private long search(final int pairs, final long labels, final long used) {
      final int d = mEdges - Long.numberOfLeadingZeros(~used << (63 - mEdges));
      if (d <= 0) {
        return 1;
      }
      long count = 0;
      // The next largest missing difference occurs on exactly one edge.
      // Endpoints 2i and 2i+1 form the deleted matching. Introduce
      // previously untouched pairs in order of first use.
      for (int x = 0; x + d <= mEdges; ++x) {
        final long lo = 1L << x;
        final long hi = 1L << (x + d);
        if ((labels & lo) != 0 && (labels & hi) != 0) {
          continue;
        }
        for (int v = 0; v < 2 * Math.min(mN, pairs + 1); ++v) {
          final int a = mLabel[v];
          if (a < 0 && (labels & lo) != 0) {
            continue;
          }
          final long mask = place(v, x, used);
          if (mask < 0) {
            continue;
          }
          mLabel[v] = x;
          final int size = Math.max(pairs, v / 2 + 1);
          for (int w = 1 - (v & 1); w < 2 * Math.min(mN, size + 1); w += 2) {
            final int b = mLabel[w];
            if (w == (v ^ 1) || (b < 0 && (labels & hi) != 0)) {
              continue;
            }
            final long next = place(w, x + d, mask);
            if (next >= 0) {
              mLabel[w] = x + d;
              count = Math.addExact(count, search(Math.max(size, w / 2 + 1), labels | lo | hi, next));
              mLabel[w] = b;
            }
          }
          mLabel[v] = a;
        }
      }
      return count;
    }

    private Z count() {
      if (mEdges + 1 < 2 * mN) {
        return Z.ZERO;
      }
      // Fix the side of label zero, then restore both sides and all pair permutations.
      mLabel[0] = 0;
      mLabel[3] = mEdges;
      final long initial = 1L << mEdges;
      return Functions.FACTORIAL.z(mN).multiply2().multiply(search(2, 1 | initial, initial));
    }
  }

  /** Construct the sequence. */
  public A326747() {
    super(1, n -> new Search(Math.toIntExact(n)).count());
  }
}
