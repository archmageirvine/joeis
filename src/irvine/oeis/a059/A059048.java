package irvine.oeis.a059;

import java.util.HashMap;
import java.util.Map;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A059048 Triangle A(n,m) of numbers of n-element ordered T_0-antichains on an unlabeled m-set or numbers of T_1-hypergraphs on n labeled nodes with m (not necessarily empty) distinct hyperedges (m=0,1,...,2^n).
 * @author Gregory Morse
 */
public class A059048 extends Sequence0 {

  private int mN = -1;
  private int mM = 0;
  private Map<Integer, Z> mWeights;

  // Enumerate the nonempty upper neighborhoods of the lower vertices
  // as a multiset. The number of upsets equals the number of independent
  // sets: choose upper vertices, then any nonadjacent lower vertices.
  private static void enumerate(final Map<Integer, Z> counts, final int[] rows, final int width, final int used, final int pos, final int run, final Z weight) {
    if (pos == rows.length) {
      if (used == (1 << width) - 1) {
        int sets = 0;
        for (int mask = 0; mask <= used; ++mask) {
          int free = 0;
          for (final int row : rows) {
            if ((row & mask) == 0) {
              ++free;
            }
          }
          sets += 1 << free;
        }
        counts.merge(sets, weight, Z::add);
      }
      return;
    }
    final int last = pos == 0 ? 0 : rows[pos - 1];
    for (int row = Math.max(1, last); row < 1 << width; ++row) {
      rows[pos] = row;
      final int mult = row == last ? run + 1 : 1;
      final Z w = weight.divide(mult);
      enumerate(counts, rows, width, used | row, pos + 1, mult, (Integer.bitCount(row) & 1) == 0 ? w : w.negate());
    }
  }

  /**
   * Inclusion-exclusion over forbidden containments among n labeled sets.
   * Strong components identify equal sets (unsigned Stirling weights).
   * A transitive edge cancels with its omission, leaving height at most two.
   * @param n number of sets
   * @return signed weights indexed by the number of possible columns
   */
  public static Map<Integer, Z> weights(final int n) {
    if (n >= Integer.SIZE - 1) {
      throw new UnsupportedOperationException();
    }
    final Map<Integer, Z> res = new HashMap<>();
    for (int h = 0; h <= n; ++h) {
      final Map<Integer, Z> counts = new HashMap<>();
      if (h == 0) {
        counts.put(1, Z.ONE);
      }
      for (int b = 1; 2 * b <= h; ++b) {
        final Z w = Binomial.binomial(h, b).multiply(Functions.FACTORIAL.z(h - b));
        enumerate(counts, new int[h - b], b, 0, 0, 0, 2 * b == h ? w : w.multiply2());
      }
      // Add the isolated vertices, each doubling the number of upsets.
      for (int k = h; k <= n; ++k) {
        final Z w = Functions.STIRLING1.z(n, k).abs().multiply(Binomial.binomial(k, h));
        for (final Map.Entry<Integer, Z> e : counts.entrySet()) {
          res.merge(e.getKey() << (k - h), w.multiply(e.getValue()), Z::add);
        }
      }
    }
    return res;
  }

  protected Z scale(final Z count, final int n, final int m) {
    return count;
  }

  @Override
  public Z next() {
    if (mN < 0 || mM > 1 << mN) {
      mWeights = weights(++mN);
      mM = 0;
    }
    Z sum = Z.ZERO;
    for (final Map.Entry<Integer, Z> e : mWeights.entrySet()) {
      if (e.getKey() >= mM) {
        sum = sum.add(e.getValue().multiply(Binomial.binomial(e.getKey(), mM)));
      }
    }
    return scale(sum, mN, mM++);
  }
}
