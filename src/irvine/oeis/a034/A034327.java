package irvine.oeis.a034;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import irvine.math.MemoryFunctionInt2;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A034327 Triangle of numbers of connected regular (k X n)-matrix matroids of dimension k.
 * @author Gregory Morse
 */
public class A034327 extends Sequence0 {

  // A connected binary matroid has a representation [I | A]. Nonzero
  // extra columns extend it without disconnecting it. Generate both
  // extensions and dual extensions: for each element at least one of
  // deletion and contraction preserves connectivity.
  private static int[] transpose(final int[] a, final int rows) {
    final int[] t = new int[rows];
    for (int j = 0; j < a.length; ++j) {
      for (int v = a[j]; v != 0; v &= v - 1) {
        t[Integer.numberOfTrailingZeros(v)] |= 1 << j;
      }
    }
    return t;
  }

  private static final class Binary {
    private final int[] mColumns;
    private final int[] mMultiplicity;
    private final int[] mSignature;
    private final int mHash;

    private Binary(final int[] a, final int rank) {
      mColumns = a;
      mMultiplicity = new int[1 << rank];
      mSignature = new int[1 << rank];
      for (int j = 0; j < rank; ++j) {
        mMultiplicity[1 << j] = 1;
      }
      for (final int v : a) {
        ++mMultiplicity[v];
      }
      // Partition the points by the weights of the codewords containing
      // them. Hashes only prune the search, not decide isomorphism.
      final int[] words = new int[1 << rank];
      for (int j = 0; j < a.length; ++j) {
        for (int v = a[j]; v != 0; v &= v - 1) {
          words[Integer.lowestOneBit(v)] |= 1 << (rank + j);
        }
      }
      int hash = 0;
      for (int i = 1; i < words.length; ++i) {
        final int bit = Integer.lowestOneBit(i);
        words[i] = words[i ^ bit] ^ (words[bit] | bit);
        final int weight = Integer.bitCount(words[i]);
        hash += 1 << (weight * 5 % 31);
        for (int w = words[i]; w != 0; w &= w - 1) {
          final int j = Integer.numberOfTrailingZeros(w);
          mSignature[j < rank ? 1 << j : a[j - rank]] += 1 << (weight * 5 % 31);
        }
      }
      mHash = hash;
    }

    // Extend an invertible linear map one basis vector at a time.
    private boolean matches(final Binary other, final int[] image, final boolean[] used, final int bit) {
      if (bit == image.length) {
        return true;
      }
      for (int v = 1; v < image.length; ++v) {
        if (!used[v] && mSignature[bit] == other.mSignature[v]) {
          int i = 0;
          while (i < bit && mMultiplicity[bit + i] == other.mMultiplicity[v ^ image[i]]) {
            image[bit + i] = v ^ image[i];
            ++i;
          }
          if (i == bit) {
            for (int k = bit; k < 2 * bit; ++k) {
              used[image[k]] = true;
            }
            if (matches(other, image, used, 2 * bit)) {
              return true;
            }
            for (int k = bit; k < 2 * bit; ++k) {
              used[image[k]] = false;
            }
          }
        }
      }
      return false;
    }

    @Override
    public boolean equals(final Object obj) {
      if (!(obj instanceof Binary)) {
        return false;
      }
      final Binary other = (Binary) obj;
      final int n = mMultiplicity.length;
      return n == other.mMultiplicity.length && mHash == other.mHash && matches(other, new int[n], new boolean[n], 1);
    }

    @Override
    public int hashCode() {
      return mHash;
    }
  }

  // Tutte's excluded minors for binary matroids are the Fano plane
  // and its dual. Contract independent sets down to ranks 3 and 4;
  // after restriction these are the seven nonzero triples, or seven
  // points of an affine hyperplane not containing zero, respectively.
  private static boolean regular(final int[] points, final int rank, final int start) {
    if (rank <= 4) {
      int present = 0;
      for (final int p : points) {
        present |= 1 << p;
      }
      present &= ~1;
      if (Integer.bitCount(present) < 7) {
        return true;
      }
      if (rank == 3) {
        return false;
      }
      for (int h = 1; h < 16; ++h) {
        int count = 0;
        for (int m = present; m != 0; m &= m - 1) {
          count += Integer.bitCount(Integer.numberOfTrailingZeros(m) & h) & 1;
        }
        if (count >= 7) {
          return false;
        }
      }
    }
    final int[] reduced = new int[points.length];
    final int top = 1 << (rank - 1);
    for (int i = start; i < points.length; ++i) {
      final int v = points[i];
      if (v != 0) {
        final int bit = Integer.highestOneBit(v);
        for (int j = 0; j < points.length; ++j) {
          final int u = (points[j] & bit) == 0 ? points[j] : points[j] ^ v;
          reduced[j] = (u & top) == 0 ? u : (u ^ top) | bit;
        }
        if (!regular(reduced, rank - 1, i + 1)) {
          return false;
        }
      }
    }
    return true;
  }

  private final MemoryFunctionInt2<List<int[]>> mConnected = new MemoryFunctionInt2<>() {
    @Override
    protected List<int[]> compute(final int n, final int k) {
      if (n > 30) {
        throw new UnsupportedOperationException();
      }
      final List<int[]> result = new ArrayList<>();
      if (k == 1) {
        final int[] a = new int[n - 1];
        Arrays.fill(a, 1);
        result.add(a);
      } else if (2 * k > n) {
        for (final int[] a : get(n, n - k)) {
          result.add(transpose(a, n - k));
        }
      } else {
        final Set<Binary> seen = new HashSet<>();
        for (int pass = 0; pass < 2; ++pass) {
          final int r = pass == 0 ? k : n - k;
          for (final int[] a : get(n - 1, r)) {
            for (int v = 1; v < 1 << r; ++v) {
              final int[] x = Arrays.copyOf(a, a.length + 1);
              x[a.length] = v;
              final Binary matroid = new Binary(pass == 0 ? x : transpose(x, r), k);
              if (seen.add(matroid)) {
                final int[] points = Arrays.copyOf(matroid.mColumns, n);
                for (int j = 0; j < k; ++j) {
                  points[n - k + j] = 1 << j;
                }
                if (regular(points, k, 0)) {
                  result.add(matroid.mColumns);
                }
              }
            }
          }
        }
      }
      return result;
    }
  };

  protected Z connected(final int n, final int k) {
    return n == 1 && k == 1 ? Z.ONE : k < 1 || k >= n ? Z.ZERO : Z.valueOf(mConnected.get(n, Math.min(k, n - k)).size());
  }

  private final int mColumn;
  private int mN = 0;
  private int mK = 0;

  /**
   * Construct the triangle or one of its columns.
   * @param column fixed rank, or zero for the triangle
   */
  protected A034327(final int column) {
    mColumn = column;
  }

  /** Construct the sequence. */
  public A034327() {
    this(0);
  }

  protected int width(final int n) {
    return Math.max(1, n - 1);
  }

  protected Z count(final int n, final int k) {
    return connected(n, k);
  }

  @Override
  public Z next() {
    if (mColumn != 0) {
      return count(++mN, mColumn);
    }
    if (mK >= width(mN) || mN == 0) {
      ++mN;
      mK = 0;
    }
    return count(mN, ++mK);
  }
}
