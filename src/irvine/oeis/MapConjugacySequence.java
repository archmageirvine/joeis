package irvine.oeis;

import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;

/**
 * Sets and multisets of maps under simultaneous conjugation by the symmetric group.
 * @author Gregory Morse
 */
public class MapConjugacySequence extends AbstractSequence {

  /** Allowed maps. */
  public enum Maps {
    /** Permutations. */
    PERMUTATIONS,
    /** Involutions. */
    INVOLUTIONS,
    /** Derangements. */
    DERANGEMENTS,
    /** All maps. */
    FUNCTIONS,
    /** Maps with no fixed points. */
    FIXED_POINT_FREE
  }

  /** Which entries of the array to return. */
  public enum Slice {
    /** Increasing set size n along antidiagonals. */
    ARRAY,
    /** Pairs. */
    PAIRS,
    /** Triples. */
    TRIPLES,
    /** Multisets of n maps. */
    DIAGONAL,
    /** Sum over subsets of all cardinalities. */
    ALL
  }

  private final Maps mMaps;
  private final Slice mSlice;
  private final boolean mDistinct;
  private int mN;
  private int mTotal = 0;

  /**
   * Construct the sequence.
   * @param offset first index
   * @param maps allowed maps
   * @param distinct forbid repeated maps
   * @param slice part of the array to enumerate
   */
  protected MapConjugacySequence(final int offset, final Maps maps, final boolean distinct, final Slice slice) {
    super(offset);
    mMaps = maps;
    mSlice = slice;
    mDistinct = distinct;
    mN = offset;
  }

  // A commuting permutation permutes cycles of a given size and rotates them.
  private Z[][] blocks(final int n) {
    final Z[][] b = new Z[n + 1][];
    for (int i = 1; i <= n; ++i) {
      b[i] = new Z[n / i + 1];
      b[i][0] = Z.ONE;
      for (int c = 1; c < b[i].length; ++c) {
        if (mMaps == Maps.INVOLUTIONS) {
          // A cycle maps to itself by an involutory rotation, or pairs with another.
          b[i][c] = b[i][c - 1].multiply((i & 1) == 0 ? 2 : 1);
          if (c > 1) {
            b[i][c] = b[i][c].add(b[i][c - 2].multiply((c - 1L) * i));
          }
        } else {
          b[i][c] = b[i][c - 1].multiply((long) i * c);
          if (mMaps == Maps.DERANGEMENTS) {
            b[i][c] = b[i][c].add((c & 1) == 0 ? 1 : -1);
          }
        }
      }
    }
    return b;
  }

  private Z fixed(final int[] type, final int power, final int[] counts, final Z[][] b) {
    Arrays.fill(counts, 0);
    for (final int i : type) {
      final int g = Functions.GCD.i(i, power);
      counts[i / g] += g;
    }
    Z result = Z.ONE;
    for (int i = 1; i < counts.length; ++i) {
      if (counts[i] != 0) {
        if (b == null) {
          // The image of one representative determines the whole i-cycle.
          int choices = mMaps == Maps.FIXED_POINT_FREE ? -1 : 0;
          for (int j = 1; j <= i; ++j) {
            if (i % j == 0) {
              choices += j * counts[j];
            }
          }
          result = result.multiply(Z.valueOf(choices).pow(counts[i]));
        } else {
          result = result.multiply(b[i][counts[i]]);
        }
      }
    }
    return result;
  }

  private Z allSubsets(final int[] type, final int[] counts, final Z[][] b) {
    // Each orbit of conjugation by this permutation is included or omitted as a whole.
    IntegerPartition.toCountForm(type, counts);
    final int order = IntegerPartition.ord(counts);
    Z sum = Z.ZERO;
    for (int d = 1; d <= order; ++d) {
      sum = sum.add(fixed(type, d, counts, b));
    }
    return Z.ONE.shiftLeft(sum.divide(order).longValueExact());
  }

  private Z count(final int n, final int k) {
    if (k == 0) {
      return Z.ONE;
    }
    if (n == 0) {
      return mSlice == Slice.ALL ? Z.TWO : mDistinct && k > 1 ? Z.ZERO : Z.ONE;
    }
    final Z[][] b = mMaps == Maps.FUNCTIONS || mMaps == Maps.FIXED_POINT_FREE ? null : blocks(n);
    final IntegerPartition partitions = new IntegerPartition(n);
    final int[] counts = new int[n + 1];
    final Z[] f = new Z[k + 1];
    final Z[] a = new Z[k + 1];
    Z total = Z.ZERO;
    int[] type;
    while ((type = partitions.next()) != null) {
      final Z weight = IntegerPartition.permCount(type);
      if (mSlice == Slice.ALL) {
        total = total.add(weight.multiply(allSubsets(type, counts, b)));
      } else {
        // Maps in the same conjugation orbit must have equal multiplicity.
        Arrays.fill(f, Z.ZERO);
        Arrays.fill(a, Z.ZERO);
        a[0] = Z.ONE;
        IntegerPartition.toCountForm(type, counts);
        final int order = IntegerPartition.ord(counts);
        // Subtract maps in shorter orbits from the fixed points of each power.
        for (int d = 1; d <= k; ++d) {
          if (order % d == 0) {
            f[d] = fixed(type, d, counts, b).subtract(f[d]);
            for (int j = 2 * d; j <= k; j += d) {
              f[j] = f[j].add(f[d]);
            }
          }
        }
        // Multiply by (1+x^d)^c or (1-x^d)^(-c) for c orbits of length d.
        for (int d = k; d >= 1; --d) {
          if (order % d == 0 && !f[d].isZero()) {
            final Z cycles = f[d].divide(d);
            // The higher multiples of d are no longer needed, so reuse their slots.
            Z choose = Z.ONE;
            for (int j = 1; j <= k / d; ++j) {
              choose = choose.multiply(cycles.add(mDistinct ? 1 - j : j - 1)).divide(j);
              f[j * d] = choose;
            }
            // Only the final coefficient is needed in the last multiplication.
            for (int i = k; i >= (d == 1 ? k : d); --i) {
              for (int j = d; j <= i; j += d) {
                if (!a[i - j].isZero()) {
                  a[i] = a[i].add(f[j].multiply(a[i - j]));
                }
              }
            }
          }
        }
        total = total.add(weight.multiply(a[k]));
      }
    }
    return total.divide(Functions.FACTORIAL.z(n));
  }

  @Override
  public Z next() {
    switch (mSlice) {
      case ARRAY:
        final Z result = count(mN, mTotal - mN);
        if (++mN > mTotal) {
          mN = 0;
          ++mTotal;
        }
        return result;
      case DIAGONAL:
        return count(mN, mN++);
      case PAIRS:
        return count(mN++, 2);
      case TRIPLES:
        return count(mN++, 3);
      default:
        return count(mN++, 1);
    }
  }
}
