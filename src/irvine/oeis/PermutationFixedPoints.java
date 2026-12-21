package irvine.oeis;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;

/**
 * Fixed-point counts for partial bijections and permutations.
 * @author Gregory Morse
 */
public final class PermutationFixedPoints {

  private PermutationFixedPoints() { }

  private static Z partialCount(final int n, final int rank) {
    return Binomial.binomial(n, rank).square().multiply(Functions.FACTORIAL.z(rank));
  }

  private static Z partialCount(final int n) {
    Z value = Z.ZERO;
    for (int rank = 0; rank <= n; ++rank) {
      value = value.add(partialCount(n, rank));
    }
    return value;
  }

  /**
   * Count partial bijections with exactly the specified number of fixed points.
   * @param n number of labels
   * @param fixed number of fixed labels
   * @return count over all ranks
   */
  public static Z partial(final int n, final int fixed) {
    final int remaining = n - fixed;
    Z value = Z.ZERO;
    for (int j = 0; j <= remaining; ++j) {
      value = value.signedAdd((j & 1) == 0, Binomial.binomial(remaining, j).multiply(partialCount(remaining - j)));
    }
    return value.multiply(Binomial.binomial(n, fixed));
  }

  /**
   * Count partial bijections of specified rank and number of fixed points.
   * @param n number of labels
   * @param rank number of labels in the image
   * @param fixed number of fixed labels
   * @return count
   */
  public static Z partialRank(final int n, final int rank, final int fixed) {
    final int remaining = n - fixed;
    Z value = Z.ZERO;
    for (int j = 0; j <= rank - fixed; ++j) {
      value = value.signedAdd((j & 1) == 0,
        Binomial.binomial(remaining, j).multiply(partialCount(remaining - j, rank - fixed - j)));
    }
    return value.multiply(Binomial.binomial(n, fixed));
  }

  /**
   * Count permutations by the number of fixed points in one parity class.
   * @param n number of labels
   * @param fixed number of fixed labels in the parity class
   * @param marked number of labels in the parity class
   * @return count
   */
  public static Z parity(final int n, final int fixed, final int marked) {
    Z value = Z.ZERO;
    for (int j = 0; j <= marked - fixed; ++j) {
      value = value.signedAdd((j & 1) == 0,
        Binomial.binomial(marked - fixed, j).multiply(Functions.FACTORIAL.z(n - fixed - j)));
    }
    return value.multiply(Binomial.binomial(marked, fixed));
  }
}
