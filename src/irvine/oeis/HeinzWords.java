package irvine.oeis;

import java.util.Arrays;
import java.util.function.Function;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;

/**
 * Words with prescribed letter multiplicities given by the prime indices of n.
 * @author Gregory Morse
 */
public class HeinzWords extends AbstractSequence {

  private final Function<int[], Z[]> mFunction;
  private long mN = 0;
  private Z[] mRow = new Z[0];
  private int mK = 0;

  /**
   * Construct an irregular array from the multiplicities in decreasing order.
   * @param offset sequence offset
   * @param function row generator
   */
  protected HeinzWords(final int offset, final Function<int[], Z[]> function) {
    super(offset);
    mFunction = function;
  }

  /**
   * Construct a sequence with one value per multiset.
   * @param function statistic on the multiplicities
   */
  protected HeinzWords(final Function<int[], Z> function) {
    this(1, p -> new Z[] {function.apply(p)});
  }

  @Override
  public Z next() {
    while (mK == mRow.length) {
      mRow = mFunction.apply(HeinzPartitionSequence.partition(++mN));
      mK = 0;
    }
    return mRow[mK++];
  }

  private static int size(final int[] p) {
    return Arrays.stream(p).sum();
  }

  /** The multiset as a weakly increasing word. */
  protected static Z[] word(final int[] p) {
    final Z[] row = new Z[size(p)];
    int k = 0;
    for (int i = 0; i < p.length; ++i) {
      Arrays.fill(row, k, k + p[i], Z.valueOf(i + 1));
      k += p[i];
    }
    return row;
  }

  /** Number of distinct words. */
  protected static Z words(final int[] p) {
    return Binomial.multinomial(size(p), p);
  }

  /** Number of arrangements in a square. */
  protected static Z square(final int[] p) {
    return Z.valueOf(size(p)).isSquare() ? words(p) : Z.ZERO;
  }

  /** Distribute all letters except the peak between the two slopes. */
  protected static Z unimodal(final int[] p, final boolean negated) {
    Z count = Z.ONE;
    for (int i = 1; i < p.length; ++i) {
      count = count.multiply(1L + p[negated ? i : i - 1]);
    }
    return count;
  }

  /** Insert each smaller letter with its first copy at the start. */
  protected static Z restrictedGrowth(final int[] p) {
    int length = 0;
    Z count = Z.ONE;
    for (int i = p.length - 1; i >= 0; --i) {
      length += p[i];
      count = count.multiply(Binomial.binomial(length - 1, p[i] - 1));
    }
    return count;
  }

  private static int gcd(final int[] p) {
    int g = 0;
    for (final int v : p) {
      g = Functions.GCD.i(g, v);
    }
    return g;
  }

  private static int[] divide(final int[] p, final int d) {
    return Arrays.stream(p).map(v -> v / d).toArray();
  }

  /** Necklaces, or primitive necklaces for Lyndon words. */
  protected static Z necklaces(final int[] p, final boolean primitive) {
    if (p.length == 0) {
      return Z.ONE;
    }
    final int g = gcd(p);
    Z count = Z.ZERO;
    for (int d = 1; d <= g; ++d) {
      if (g % d == 0) {
        count = count.add(words(divide(p, d)).multiply(primitive ? Functions.MOBIUS.z(d) : Functions.PHI.z(d)));
      }
    }
    return count.divide(size(p));
  }

  private static Z[] blocks(final int[] p) {
    Z[] blocks = {Z.ONE};
    int used = 0;
    // Split each letter into ordered nonempty blocks and interleave them.
    for (final int v : p) {
      final Z[] next = new Z[used + v + 1];
      Arrays.fill(next, Z.ZERO);
      for (int j = 1; j <= v; ++j) {
        final Z split = Binomial.binomial(v - 1, j - 1);
        Z ways = split;
        for (int k = 0; k <= used; ++k) {
          if (k > 0) {
            // Update binomial(k + j, j) from the preceding interleaving count.
            ways = ways.multiply(k + j).divide(k);
          }
          next[k + j] = next[k + j].add(blocks[k].multiply(ways));
        }
      }
      used += v;
      blocks = next;
    }
    return blocks;
  }

  /** Distribution by equal (or unequal) adjacent pairs. */
  protected static Z[] pairs(final int[] p, final boolean equal) {
    final int n = size(p);
    final Z[] blocks = blocks(p);
    // A word with r equal adjacencies admits binomial(r, k) choices
    // of k joins. Invert these binomial moments.
    final Z[] row = new Z[n];
    for (int k = n - 1; k >= 0; --k) {
      final Z c = blocks[n - k];
      row[equal ? k : n - 1 - k] = c;
      for (int j = 0; j < k; ++j) {
        blocks[n - j] = blocks[n - j].subtract(c.multiply(Binomial.binomial(k, j)));
      }
    }
    return row;
  }

  /** Words with no equal neighbors. */
  protected static Z separated(final int[] p) {
    if (p.length == 0) {
      return Z.ONE;
    }
    if (2L * p[0] > size(p) + 1L) {
      return Z.ZERO;
    }
    // Only the zero-join term of the inversion is needed.
    Z sum = Z.ZERO;
    for (final Z b : blocks(p)) {
      sum = b.subtract(sum);
    }
    return sum;
  }

  /** Contract the runs of each possible common length. */
  protected static Z equalRuns(final int[] p) {
    if (p.length == 0) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    final int g = gcd(p);
    for (int d = 1; d <= g; ++d) {
      if (g % d == 0) {
        sum = sum.add(separated(divide(p, d)));
      }
    }
    return sum;
  }
}
