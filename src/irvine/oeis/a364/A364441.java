package irvine.oeis.a364;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Queue;
import java.util.Set;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A364441 Number of facets of the balanced minimum evolution polytope on n species.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A364441 extends LambdaSequence {

  private static final class Hull {

    private final int[][] mPerm;
    private final List<long[]> mForms = new ArrayList<>();
    private final Set<BitSet> mSeen = new HashSet<>();
    private final Queue<long[]> mQueue = new ArrayDeque<>();

    // Split a leaf into a cherry. With coordinates scaled by 2^(n-2),
    // entries incident to the split leaf stay unchanged and others double.
    private static List<List<Integer>> trees(final int n) {
      if (n == 3) {
        return Collections.singletonList(Collections.nCopies(9, 1));
      }
      final Set<List<Integer>> result = new HashSet<>();
      for (final List<Integer> tree : trees(n - 1)) {
        for (int u = 0; u < n; ++u) {
          for (int v = u + 1; v < n; ++v) {
            final List<Integer> t = new ArrayList<>();
            for (int i = 0; i < n; ++i) {
              final int a = i == v ? u : i < v ? i : i - 1;
              for (int j = 0; j < n; ++j) {
                final int b = j == v ? u : j < v ? j : j - 1;
                t.add(a == b ? 1 << (n - 3) : (a == u || b == u ? 1 : 2) * tree.get((n - 1) * a + b));
              }
            }
            result.add(t);
          }
        }
      }
      return new ArrayList<>(result);
    }

    private Hull(final int n) {
      final List<List<Integer>> trees = trees(n);
      final int size = trees.size();
      final long[] one = new long[size];
      Arrays.fill(one, 1);
      mForms.add(one);
      for (int i = 0; i < n; ++i) {
        for (int j = i + 1; j < n; ++j) {
          final long[] row = new long[size];
          for (int v = 0; v < size; ++v) {
            row[v] = trees.get(v).get(i * n + j);
          }
          mForms.add(row);
        }
      }
      // Adjacent label transpositions generate all permutations.
      mPerm = new int[n - 1][size];
      for (int i = 0; i < n - 1; ++i) {
        for (int v = 0; v < size; ++v) {
          final List<Integer> tree = new ArrayList<>(trees.get(v));
          for (int j = 0; j < n; ++j) {
            Collections.swap(tree, i * n + j, (i + 1) * n + j);
          }
          for (int j = 0; j < n; ++j) {
            Collections.swap(tree, j * n + i, j * n + i + 1);
          }
          mPerm[i][v] = trees.indexOf(tree);
        }
      }
    }

    // A linear form is stored as its values at all vertices.
    private long[] eliminate(final long[] f, final long[] g, final int p) {
      final long[] h = new long[f.length];
      long gcd = 0;
      for (int j = 0; j < h.length; ++j) {
        h[j] = Math.subtractExact(Math.multiplyExact(f[j], g[p]), Math.multiplyExact(g[j], f[p]));
        gcd = Functions.GCD.l(gcd, Math.abs(h[j]));
      }
      if (gcd > 1) {
        for (int j = 0; j < h.length; ++j) {
          h[j] /= gcd;
        }
      }
      return h;
    }

    // Rotate f about its zeros on the facet g until it supports
    // the whole polytope and touches an additional vertex.
    private long[] rotate(final long[] f, final long[] g) {
      int p = -1;
      for (int j = 0; j < f.length; ++j) {
        if (g[j] > 0 && (p < 0 || Math.multiplyExact(f[j], g[p]) < Math.multiplyExact(f[p], g[j]))) {
          p = j;
        }
      }
      return eliminate(f, g, p);
    }

    private BitSet zeros(final long[] f) {
      final BitSet set = new BitSet();
      for (int j = 0; j < f.length; ++j) {
        if (f[j] == 0) {
          set.set(j);
        }
      }
      return set;
    }

    // Enqueue one representative per orbit but count every facet.
    private void add(final long[] f) {
      final BitSet start = zeros(f);
      if (mSeen.add(start)) {
        mQueue.add(f);
        final Queue<BitSet> orbit = new ArrayDeque<>();
        orbit.add(start);
        while (!orbit.isEmpty()) {
          final BitSet s = orbit.remove();
          for (final int[] perm : mPerm) {
            final BitSet next = new BitSet();
            for (int j = s.nextSetBit(0); j >= 0; j = s.nextSetBit(j + 1)) {
              next.set(perm[j]);
            }
            if (mSeen.add(next)) {
              orbit.add(next);
            }
          }
        }
      }
    }

    // Two extreme rays are adjacent if no third ray vanishes on all
    // the constraints tight on both.
    private boolean adjacent(final long[] f, final long[] g, final List<long[]> rays, final BitSet done, final int rank) {
      final BitSet common = (BitSet) done.clone();
      for (int j = common.nextSetBit(0); j >= 0; j = common.nextSetBit(j + 1)) {
        if (f[j] != 0 || g[j] != 0) {
          common.clear(j);
        }
      }
      if (common.cardinality() < rank - 2) {
        return false;
      }
      for (final long[] h : rays) {
        if (h != f && h != g) {
          int j = common.nextSetBit(0);
          while (j >= 0 && h[j] == 0) {
            j = common.nextSetBit(j + 1);
          }
          if (j < 0) {
            return false;
          }
        }
      }
      return true;
    }

    // Double description in the affine span of just this facet.
    private void explore(final long[] facet) {
      final BitSet face = zeros(facet);
      final BitSet done = new BitSet();
      final List<long[]> basis = new ArrayList<>(mForms);
      int rank = 0;
      for (int v = face.nextSetBit(0); v >= 0; v = face.nextSetBit(v + 1)) {
        for (int i = rank; i < basis.size(); ++i) {
          if (basis.get(i)[v] != 0) {
            Collections.swap(basis, i, rank);
            long[] pivot = basis.get(rank);
            if (pivot[v] < 0) {
              pivot = Arrays.stream(pivot).map(x -> -x).toArray();
              basis.set(rank, pivot);
            }
            for (int j = 0; j < basis.size(); ++j) {
              if (j != rank && basis.get(j)[v] != 0) {
                basis.set(j, eliminate(basis.get(j), pivot, v));
              }
            }
            ++rank;
            done.set(v);
            break;
          }
        }
      }
      // During initialization grow a supporting face to a facet.
      for (int i = rank; i < basis.size(); ++i) {
        final long[] next = rotate(basis.get(i), facet);
        if (zeros(next).cardinality() != facet.length) {
          explore(next);
          return;
        }
      }
      if (mSeen.isEmpty()) {
        add(facet);
        return;
      }
      List<long[]> rays = basis.subList(0, rank);
      face.andNot(done);
      for (int v = face.nextSetBit(0); v >= 0; v = face.nextSetBit(v + 1)) {
        final List<long[]> next = new ArrayList<>();
        for (final long[] f : rays) {
          if (f[v] >= 0) {
            next.add(f);
          } else {
            for (final long[] g : rays) {
              if (g[v] > 0 && adjacent(f, g, rays, done, rank)) {
                next.add(eliminate(f, g, v));
              }
            }
          }
        }
        rays = next;
        done.set(v);
      }
      for (final long[] f : rays) {
        add(rotate(f, facet));
      }
    }

    private Z count() {
      explore(mForms.get(0));
      while (!mQueue.isEmpty()) {
        explore(mQueue.remove());
      }
      return Z.valueOf(mSeen.size());
    }
  }

  /** Construct the sequence. */
  public A364441() {
    super(4, n -> {
      if (n < 4 || n > 6) {
        throw new UnsupportedOperationException("no further terms known");
      }
      return new Hull(n.intValue()).count();
    });
  }
}
