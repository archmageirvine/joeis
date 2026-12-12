package irvine.math.group;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BiFunction;
import java.util.function.IntFunction;

import irvine.math.z.Z;

/**
 * Necklaces with zero label sum and bounded total squared label.
 * @author Gregory Morse
 */
public final class EnergyNecklaces {

  private final int mK;
  private final boolean mReversal;
  private final int mLimit;
  private final List<Z> mCycles = new ArrayList<>();
  private final List<Z> mVertex = new ArrayList<>();
  private Z[][] mWords = {{Z.ONE}};
  private int mN = 0;

  /**
   * Prepare counts with fixed label radius.
   * @param k greatest absolute label
   * @param reversal whether reflections are included
   */
  public EnergyNecklaces(final int k, final boolean reversal) {
    this(k, reversal, Integer.MAX_VALUE);
  }

  private EnergyNecklaces(final int k, final boolean reversal, final int limit) {
    mK = k;
    mReversal = reversal;
    mLimit = limit;
    mCycles.add(Z.ONE);
    if (reversal) {
      mVertex.add(Z.ZERO);
      addReflections();
    }
  }

  private int cap(final int n) {
    return Math.toIntExact((long) n * mK * (mK + 1) / 3);
  }

  private Z bounded(final int sum, final int energy) {
    final int s = Math.abs(sum);
    Z result = Z.ZERO;
    if (s < mWords.length) {
      final Z[] row = mWords[s];
      if (row != null) {
        final int top = Math.min(row.length - 1, (energy - (s & 1)) >> 1);
        for (int j = 0; j <= top; ++j) {
          if (row[j] != null) {
            result = result.add(row[j]);
          }
        }
      }
    }
    return result;
  }

  private void addReflections() {
    final int odd = cap(2 * mN + 1);
    final int even = cap(2 * mN + 2);
    Z a = Z.ZERO;
    Z b = Z.ZERO;
    for (int x = -mK; x <= mK; ++x) {
      if ((x & 1) == 0) {
        a = a.add(bounded(x / 2, (odd - x * x) >> 1));
      }
      for (int y = -mK; y <= mK; ++y) {
        if (((x + y) & 1) == 0) {
          b = b.add(bounded((x + y) / 2, (even - x * x - y * y) >> 1));
        }
      }
    }
    mVertex.add(a);
    mVertex.add(b);
  }

  private void extend() {
    final int max = Math.min(mLimit, Math.multiplyExact(++mN, mK * mK));
    final Z[][] next = new Z[mN * mK + 1][];
    for (int s = 0; s < next.length; ++s) {
      final int q = s / mN;
      final int min = mN * q * q + (s % mN) * (2 * q + 1);
      if (min > max) {
        continue;
      }
      // Negating all labels preserves energy; also, energy and sum have the same parity.
      final Z[] row = new Z[((max - (s & 1)) >> 1) + 1];
      next[s] = row;
      for (int x = -mK; x <= mK; ++x) {
        final int prior = Math.abs(s - x);
        if (prior < mWords.length && mWords[prior] != null) {
          final Z[] before = mWords[prior];
          final int shift = (x * x + (prior & 1) - (s & 1)) / 2;
          final int limit = Math.min(before.length, row.length - shift);
          for (int j = 0; j < limit; ++j) {
            if (before[j] != null) {
              final int dest = j + shift;
              row[dest] = row[dest] == null ? before[j] : row[dest].add(before[j]);
            }
          }
        }
      }
    }
    mWords = next;
    mCycles.add(bounded(0, cap(mN)));
    if (mReversal) {
      addReflections();
    }
  }

  /**
   * Count orbits of length n with sum zero and squared sum at most n*k*(k+1)/3.
   * @param n number of beads
   * @return orbit count
   */
  public Z count(final long n) {
    final int length = Math.toIntExact(n);
    while (mN < length) {
      extend();
    }
    final IntFunction<Z> cycles = mCycles::get;
    if (!mReversal) {
      return NecklaceOrbits.necklaces(length, cycles);
    }
    return NecklaceOrbits.bracelets(length, cycles, mVertex.get(length), mCycles.get(length / 2));
  }

  private Z[][] prefixes() {
    final Z[][] result = new Z[mWords.length][];
    for (int s = 0; s < mWords.length; ++s) {
      if (mWords[s] != null) {
        final Z[] counts = mWords[s];
        final Z[] cumulative = new Z[counts.length];
        Z sum = Z.ZERO;
        for (int j = 0; j < counts.length; ++j) {
          if (counts[j] != null) {
            sum = sum.add(counts[j]);
          }
          cumulative[j] = sum;
        }
        result[s] = cumulative;
      }
    }
    return result;
  }

  private Z splitCount(final int n) {
    final int max = cap(n);
    final Z[][] cumulative = prefixes();
    Z total = Z.ZERO;
    for (int x = 0; x <= ((n & 1) == 1 ? mK : 0); ++x) {
      Z withCenter = Z.ZERO;
      for (int s = -x / 2; s < mWords.length; ++s) {
        // Interchange the two halves; negation has already compressed the table.
        final int a = Math.abs(s);
        final int b = Math.abs(s + x);
        if (b < cumulative.length && a < mWords.length && mWords[a] != null && cumulative[b] != null) {
          final Z[] first = mWords[a];
          final Z[] second = cumulative[b];
          final int top = (max - x * x - (a & 1) - (b & 1)) >> 1;
          Z sameSums = Z.ZERO;
          for (int j = 0; j <= top && j < first.length; ++j) {
            if (first[j] != null) {
              final Z v = second[Math.min(top - j, second.length - 1)];
              if (!v.isZero()) {
                sameSums = sameSums.add(first[j].multiply(v));
              }
            }
          }
          withCenter = withCenter.add(2 * s == -x ? sameSums : sameSums.multiply2());
        }
      }
      total = total.add(x == 0 ? withCenter : withCenter.multiply2());
    }
    return total;
  }

  /**
   * Count at equal length and label radius.
   * @param n number of beads and greatest absolute label
   * @param reversal whether reflections are included
   * @return orbit count
   */
  public static Z diagonal(final int n, final boolean reversal) {
    final EnergyNecklaces words = new EnergyNecklaces(n, reversal, Math.toIntExact((long) n * n * (n + 1) / 3));
    final Map<Integer, Z> counts = new HashMap<>();
    for (int d = 1; d <= n; ++d) {
      if (n % d == 0) {
        while (words.mN < d / 2) {
          words.extend();
        }
        counts.put(d, words.splitCount(d));
      }
    }
    return reversal ? NecklaceOrbits.bracelets(n, counts::get, words.mVertex.get(n), words.mCycles.get(n / 2))
                    : NecklaceOrbits.necklaces(n, counts::get);
  }

  /**
   * Supply an array indexed by length and radius.
   * @param reversal whether reflections are included
   * @return array term function
   */
  public static BiFunction<Integer, Integer, Z> array(final boolean reversal) {
    final Map<Integer, EnergyNecklaces> byRadius = new HashMap<>();
    return (n, k) -> byRadius.computeIfAbsent(k, r -> new EnergyNecklaces(r, reversal)).count(n);
  }
}
