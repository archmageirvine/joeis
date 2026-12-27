package irvine.oeis.a320;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A320943 Numbers that have exactly 26 representations as a k-gonal number, P(n,k) = n*((k-2)*n - (k-4))/2, k and n &gt;= 3.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A320943 extends LambdaSequence {

  private static final int SMALL = 96;
  private static final int TARGET = 26;
  private static final int SHIFT = 20;
  private static final int SIZE = 1 << SHIFT;

  private static long step(final int n) {
    return n * (n - 1L) / 2;
  }

  // Common values of the progressions i mod T(i-1) require pairwise
  // compatibility. Bound the number of small rows by a maximum clique.
  private static int clique(final int[] rows, final int size, final int depth, final int lower) {
    int best = Math.max(depth, lower);
    final int[] next = new int[size];
    for (int i = 0; depth + size - i > best; ++i) {
      final int u = rows[i];
      int len = 0;
      for (int j = i + 1; j < size; ++j) {
        final int v = rows[j];
        if ((v - u) % Functions.GCD.l(step(u), step(v)) == 0) {
          next[len++] = v;
        }
      }
      best = clique(next, len, depth + 1, best);
    }
    return best;
  }

  private static int threshold() {
    final int[] rows = new int[SMALL - 2];
    for (int i = 0; i < rows.length; ++i) {
      rows[i] = i + 3;
    }
    return TARGET - clique(rows, rows.length, 0, 0);
  }

  private static int smallCount(final long m) {
    int count = 0;
    for (int n = 3; n <= SMALL; ++n) {
      if (m > n && (m - n) % step(n) == 0) {
        ++count;
      }
    }
    return count;
  }

  /**
   * Sieve complete blocks of polygonal numbers without cached results.
   * @param limit exclusive bound
   * @return numbers with exactly 26 representations
   */
  public static List<Z> compute(final long limit) {
    if (limit < 1 || limit > (1L << 43)) {
      throw new IllegalArgumentException();
    }
    final int blocks = Math.toIntExact((limit + SIZE - 1) >>> SHIFT);
    final int rows = (int) Math.sqrt(2L * limit) + 2;
    final int[] head = new int[blocks];
    final int[] link = new int[rows];
    final int[] offset = new int[rows];
    int dense = SMALL + 1;
    while (dense < rows && step(dense) < SIZE) {
      offset[dense] = (int) step(dense) + dense;
      ++dense;
    }
    for (int n = dense; n < rows; ++n) {
      final long first = n + step(n);
      final int index = (int) (first >>> SHIFT);
      if (index < blocks) {
        offset[n] = (int) first & (SIZE - 1);
        link[n] = head[index];
        head[index] = n;
      }
    }
    final byte[] counts = new byte[SIZE];
    final int[] candidates = new int[SIZE];
    final List<Z> res = new ArrayList<>();
    final int needed = threshold();
    for (int b = 0; b < blocks; ++b) {
      Arrays.fill(counts, (byte) 0);
      int len = 0;
      for (int n = SMALL + 1; n < dense; ++n) {
        int j = offset[n];
        final int delta = (int) step(n);
        while (j < SIZE) {
          if (counts[j] <= TARGET && ++counts[j] == needed) {
            candidates[len++] = j;
          }
          j += delta;
        }
        offset[n] = j - SIZE;
      }
      // A sparse row has at most one hit per block. Bucket it by the
      // block of its next hit rather than scanning every row each time.
      for (int n = head[b]; n != 0; ) {
        final int j = offset[n];
        if (counts[j] <= TARGET && ++counts[j] == needed) {
          candidates[len++] = j;
        }
        final int next = link[n];
        final long pos = j + step(n);
        final int index = b + (int) (pos >>> SHIFT);
        if (index < blocks) {
          offset[n] = (int) pos & (SIZE - 1);
          link[n] = head[index];
          head[index] = n;
        }
        n = next;
      }
      Arrays.sort(candidates, 0, len);
      for (int i = 0; i < len; ++i) {
        final int j = candidates[i];
        final long m = ((long) b << SHIFT) + j;
        if (m < limit && counts[j] + smallCount(m) == TARGET) {
          res.add(Z.valueOf(m));
        }
      }
    }
    return res;
  }

  /** Construct the sequence. */
  public A320943() {
    this(true);
  }

  /**
   * Construct the sequence.
   * @param cached use the cached terms instead of sieving through 2^43
   */
  public A320943(final boolean cached) {
    // Even the first hit takes minutes.
    this(cached ? Arrays.asList(Z.valueOf(1559439365121L), Z.valueOf(2468046593376L), Z.valueOf(7760419091425L)) : compute(1L << 43));
  }

  private A320943(final List<Z> terms) {
    super(1, n -> {
      if (n < 1 || n > terms.size()) {
        throw new UnsupportedOperationException("no further terms known");
      }
      return terms.get(n.intValue() - 1);
    });
  }
}
