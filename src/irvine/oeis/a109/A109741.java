package irvine.oeis.a109;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a107.A107739;
import irvine.util.Permutation;

/**
 * A109741 Number of inequivalent (completed) n^2 X n^2 sudokus (or Sudokus).
 * @author Georg Fischer
 */
public class A109741 extends Sequence0 {

  private final A107739 mGrids = new A107739();
  private int mN = -1;
  private int mSize;
  private final List<int[]> mPatterns = new ArrayList<>();
  private final List<List<long[]>> mChoices = new ArrayList<>();
  private long[][][] mOptions;
  private int[][] mLimit;

  // A permutation describes either a legal row rearrangement (preserving
  // bands) or the columns of a symbol that occurs once per block.
  private void prepare(final List<int[]> group) {
    mPatterns.clear();
    mChoices.clear();
    for (int i = 0; i < mSize; ++i) {
      mChoices.add(new ArrayList<>());
    }
    final Permutation perm = new Permutation(mSize);
    int[] p;
    while ((p = perm.next()) != null) {
      int blocks = 0;
      boolean valid = true;
      for (int i = 0; i < mSize; ++i) {
        blocks |= 1 << (i / mN * mN + p[i] / mN);
        if (p[i] / mN != p[i / mN * mN] / mN) {
          valid = false;
        }
      }
      if (valid) {
        group.add(p.clone());
      }
      if (Integer.bitCount(blocks) == mSize) {
        mPatterns.add(p.clone());
      }
    }
  }

  // Conjugating p by every group element gives its class and multiplicity.
  private Map<int[], Integer> classes(final List<int[]> group) {
    final Set<String> seen = new HashSet<>();
    final Map<int[], Integer> res = new LinkedHashMap<>();
    for (final int[] p : group) {
      if (!seen.contains(Arrays.toString(p))) {
        final int before = seen.size();
        final int[] image = new int[mSize];
        for (final int[] q : group) {
          for (int i = 0; i < mSize; ++i) {
            image[q[i]] = q[p[i]];
          }
          seen.add(Arrays.toString(image));
        }
        res.put(p, seen.size() - before);
      }
    }
    return res;
  }

  // Each pair of longs encodes one compatible orbit. Filter the lists for
  // the remaining cells at each depth, branching on the first free cell.
  private long cover(final long lo, final int depth) {
    final int cell = Long.numberOfTrailingZeros(~lo);
    if (cell >= mSize) {
      return 1;
    }
    long sum = 0;
    outer:
    for (int i = 0; i < mLimit[depth][cell]; ++i) {
      final long a = mOptions[depth][cell][2 * i];
      final long b = mOptions[depth][cell][2 * i + 1];
      for (int j = cell + 1; j < mSize; ++j) {
        if (((lo | a) & (1L << j)) == 0) {
          final long[] from = mOptions[depth][j];
          final long[] to = mOptions[depth + 1][j];
          int t = 0;
          for (int k = 0; k < 2 * mLimit[depth][j]; k += 2) {
            if (((from[k] & a) | (from[k + 1] & b)) == 0) {
              to[t++] = from[k];
              to[t++] = from[k + 1];
            }
          }
          mLimit[depth + 1][j] = t / 2;
          if (t == 0 && j == Long.numberOfTrailingZeros(~(lo | a))) {
            continue outer;
          }
        }
      }
      sum += cover(lo | a, depth + 1);
    }
    return sum;
  }

  // An unlabeled grid is an exact cover by single-symbol patterns.
  // An invariant cover must contain each chosen pattern's entire orbit.
  private long fixed(final int[] r, final int[] c) {
    for (final List<long[]> list : mChoices) {
      list.clear();
    }
    final int[] x = new int[mSize];
    final int[] y = new int[mSize];
    // Every pattern meets the first row once. With transposition use
    // the first block instead, prioritizing the diagonal cells.
    final int[] rank = new int[mSize * mSize];
    for (int i = 0; i < rank.length; ++i) {
      rank[i] = i;
    }
    if (c == null) {
      for (int i = 0; i < mSize; ++i) {
        final int cell = (i / mN) * mSize + (i % mN + i / mN) % mN;
        rank[cell] = i;
        if (cell >= mSize) {
          rank[i] = cell;
        }
      }
    }
    outer:
    for (final int[] p : mPatterns) {
      int start = mSize;
      for (int i = 0; i < mSize; ++i) {
        start = Math.min(start, rank[i * mSize + p[i]]);
      }
      long lo = 0;
      long hi = 0;
      for (int i = 0; i < mSize; ++i) {
        x[i] = i;
        y[i] = p[i];
      }
      while (true) {
        boolean same = true;
        for (int i = 0; i < mSize; ++i) {
          final int t = rank[x[i] * mSize + y[i]];
          // Only start at the member containing the earliest cell.
          if (t < start) {
            continue outer;
          }
          if (t < Long.SIZE) {
            if ((lo & (1L << t)) != 0) {
              continue outer;
            }
            lo |= 1L << t;
          } else {
            if ((hi & (1L << (t - Long.SIZE))) != 0) {
              continue outer;
            }
            hi |= 1L << (t - Long.SIZE);
          }
          final int a = r[x[i]];
          x[i] = c == null ? y[i] : a;
          y[i] = c == null ? a : c[y[i]];
          same &= p[x[i]] == y[i];
        }
        if (same) {
          break;
        }
      }
      mChoices.get(start).add(new long[]{lo, hi});
    }
    mOptions = new long[mSize + 1][mSize][];
    mLimit = new int[mSize + 1][mSize];
    for (int j = 0; j < mSize; ++j) {
      final List<long[]> opts = mChoices.get(j);
      mLimit[0][j] = opts.size();
      for (int i = 0; i <= mSize; ++i) {
        mOptions[i][j] = new long[opts.size() * 2];
      }
      int t = 0;
      for (final long[] opt : opts) {
        mOptions[0][j][t++] = opt[0];
        mOptions[0][j][t++] = opt[1];
      }
    }
    return cover(0, 0);
  }

  @Override
  public Z next() {
    final Z grids = mGrids.next();
    if (++mN <= 1) {
      return grids;
    }
    mSize = mN * mN;
    final List<int[]> group = new ArrayList<>();
    prepare(group);
    final Map<int[], Integer> types = classes(group);
    Z sum = grids.divide(Functions.FACTORIAL.z(mSize));
    final int[] identity = group.get(0);
    for (final Map.Entry<int[], Integer> r : types.entrySet()) {
      // With transposition the product of the two permutations determines
      // the conjugacy class; either factor can be chosen freely.
      sum = sum.add(Z.valueOf(fixed(r.getKey(), null)).multiply(group.size()).multiply(r.getValue()));
      // Interchanging the row and column actions preserves the fixed count.
      for (final Map.Entry<int[], Integer> c : types.entrySet()) {
        if (r.getKey() != identity || c.getKey() != identity) {
          final int weight = r.getKey() == c.getKey() ? 1 : 2;
          sum = sum.add(Z.valueOf(fixed(r.getKey(), c.getKey())).multiply(r.getValue()).multiply(c.getValue()).multiply(weight));
        }
        if (r.getKey() == c.getKey()) {
          break;
        }
      }
    }
    final Z[] qr = sum.divideAndRemainder(2L * group.size() * group.size());
    if (!qr[1].isZero()) {
      throw new ArithmeticException();
    }
    return qr[0];
  }
}
