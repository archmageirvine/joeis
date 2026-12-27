package irvine.oeis.a005;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A005556 Exponents m_i associated with Weyl group W(E6).
 * @author Sean A. Irvine
 * @author Gregory Morse
 */
public class A005556 extends FiniteSequence {

  protected enum Statistic { EXPONENTS, HEIGHTS, SUM }

  // Simple-root coefficients fit in nibbles (the largest coefficient is 6).
  private static int digit(final int root, final int k) {
    return (root >>> (4 * k)) & 15;
  }

  // Generate positive roots by simple reflections increasing the height.
  private static void roots(final Set<Integer> seen, final int rank, final int root) {
    if (seen.add(root)) {
      // The E diagram has the last vertex attached to vertex 2 of the chain.
      final int chain = rank < 6 ? rank : rank - 1;
      for (int k = 0; k < rank; ++k) {
        final int left = k == 0 ? 0 : digit(root, k - 1);
        final int right = k + 1 < chain ? digit(root, k + 1) : 0;
        int neighbors = left + right;
        if (k == chain) {
          neighbors = digit(root, 2);
        } else if (rank >= 6 && k == 2) {
          neighbors += digit(root, chain);
        } else if (rank == 4 && k == 1) {
          neighbors += right; // F4 double bond
        } else if (rank == 2 && k == 0) {
          neighbors += 2 * right; // G2 triple bond
        }
        final int delta = neighbors - 2 * digit(root, k);
        if (delta > 0) {
          roots(seen, rank, root + (delta << (4 * k)));
        }
      }
    }
  }

  private void append(final int rank, final Statistic statistic, final int scale, final int shift) {
    final Set<Integer> positive = new HashSet<>();
    for (int k = 0; k < rank; ++k) {
      roots(positive, rank, 1 << (4 * k));
    }
    // The sum of positive coroots gives the heights of the fundamental representations.
    final int[] heights = new int[rank];
    final int[] counts = new int[positive.size() + 2];
    for (final int root : positive) {
      int h = 0;
      for (int k = 0; k < rank; ++k) {
        final int c = digit(root, k);
        heights[k] += c;
        h += c;
      }
      ++counts[h];
    }
    if (statistic == Statistic.HEIGHTS) {
      Arrays.stream(heights).sorted().forEach(h -> add(Z.valueOf(h)));
    } else if (statistic == Statistic.SUM) {
      add(Z.valueOf(Arrays.stream(heights).sum()));
    } else {
      // The height partition of positive roots is conjugate to the exponent partition.
      for (int h = 1; counts[h] != 0; ++h) {
        for (int j = counts[h + 1]; j < counts[h]; ++j) {
          add(Z.valueOf(scale * h + shift));
        }
      }
    }
  }

  /**
   * Construct the sequence of affine transforms of the exponents.
   * @param rank rank of the type E root system
   * @param scale multiplier
   * @param shift additive constant
   */
  protected A005556(final int rank, final int scale, final int shift) {
    super(1, FINITE, new Z[0]);
    append(rank, Statistic.EXPONENTS, scale, shift);
  }

  /**
   * Construct a statistic for A1, G2, F4, E6, E7, E8.
   * @param statistic statistic
   * @param ranks selected ranks (all by default)
   */
  protected A005556(final Statistic statistic, final int... ranks) {
    super(1, FINITE, new Z[0]);
    for (final int rank : ranks.length == 0 ? new int[] {1, 2, 4, 6, 7, 8} : ranks) {
      append(rank, statistic, 1, 0);
    }
  }

  /** Construct the sequence. */
  public A005556() {
    this(6, 1, 0);
  }
}
