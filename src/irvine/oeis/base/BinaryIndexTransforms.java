package irvine.oeis.base;

import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Transforms of the ordered positions of the ones in a binary expansion.
 * @author Gregory Morse
 */
public final class BinaryIndexTransforms {

  private BinaryIndexTransforms() {
  }

  /**
   * Return the one-based indices from least to most significant.
   * @param n nonnegative integer
   * @return increasing indices
   */
  public static int[] indices(final Z n) {
    final int[] result = new int[n.bitCount()];
    int i = 0;
    for (int bit = 0; bit < n.bitLength(); ++bit) {
      if (n.testBit(bit)) {
        result[i++] = bit + 1;
      }
    }
    return result;
  }

  /**
   * Multiply the one-based indices as read from most to least significant.
   * @param n input
   * @return product
   */
  public static Z reverseProduct(final Z n) {
    Z result = Z.ONE;
    for (final int i : indices(n)) {
      result = result.multiply(n.bitLength() + 1 - i);
    }
    return result;
  }

  /**
   * Compute the bottom entry in the difference table of the zero-based indices.
   * @param n input
   * @return iterated difference, or zero for an empty row
   */
  public static Z bottomDifference(final Z n) {
    final int[] ix = indices(n);
    if (ix.length == 0) {
      return Z.ZERO;
    }
    final Z[] row = new Z[ix.length];
    for (int i = 0; i < ix.length; ++i) {
      row[i] = Z.valueOf(ix[i] - 1);
    }
    for (int k = row.length - 1; k > 0; --k) {
      for (int j = 0; j < k; ++j) {
        row[j] = row[j + 1].subtract(row[j]);
      }
    }
    return row[0];
  }

  /**
   * Replace each nonleading one by zero if separated from the preceding one.
   * @param n input
   * @return compacted binary word
   */
  public static Z compact(final Z n) {
    final int[] ix = indices(n);
    Z result = ix.length == 0 ? Z.ZERO : Z.ONE;
    for (int j = ix.length - 1; j > 0; --j) {
      result = result.multiply2().add(ix[j] - ix[j - 1] == 1 ? 1 : 0);
    }
    return result;
  }

  /**
   * Sum the adjacent pairs of indices.
   * @param n input
   * @return sum
   */
  public static Z adjacentSum(final Z n) {
    final int[] ix = indices(n);
    long sum = 0;
    for (int k = 1; k < ix.length; ++k) {
      sum += (long) ix[k - 1] + ix[k];
    }
    return Z.valueOf(sum);
  }

  /**
   * Count maximal subsets with no consecutive indices.
   * @param n input
   * @return count
   */
  public static Z maximalSparse(final Z n) {
    final int[] ix = indices(n);
    Z result = Z.ONE;
    int start = 0;
    for (int j = 1; j <= ix.length; ++j) {
      if (j == ix.length || ix[j] - ix[j - 1] != 1) {
        Z a = Z.ONE;
        Z b = Z.ONE;
        Z c = Z.TWO;
        for (int k = 0; k < j - start; ++k) {
          final Z next = a.add(b);
          a = b;
          b = c;
          c = next;
        }
        result = result.multiply(a);
        start = j;
      }
    }
    return result;
  }

  /**
   * Test connectivity under adjacency of indices with a common prime divisor.
   * @param n input
   * @return whether the nonempty set is connected
   */
  public static boolean connected(final Z n) {
    final int[] ix = indices(n);
    if (ix.length == 0) {
      return false;
    }
    final boolean[] seen = new boolean[ix.length];
    final int[] queue = new int[ix.length];
    seen[0] = true;
    int count = 1;
    for (int k = 0; k < count; ++k) {
      for (int j = 1; j < ix.length; ++j) {
        if (!seen[j] && Functions.GCD.i(ix[queue[k]], ix[j]) > 1) {
          seen[j] = true;
          queue[count++] = j;
        }
      }
    }
    return count == ix.length;
  }

  /**
   * Test whether the distinct prime divisors of all the indices are an initial prime segment.
   * @param n input
   * @return whether every prime through the largest divisor occurs
   */
  public static boolean primePrefix(final Z n) {
    final int[] ix = indices(n);
    int max = 1;
    for (final int k : ix) {
      if (k > 1) {
        max = Math.max(max, Functions.GPF.i(k));
      }
    }
    for (int j = 1, p; (p = Functions.PRIME.i(j)) <= max; ++j) {
      boolean found = false;
      for (final int k : ix) {
        found |= k % p == 0;
      }
      if (!found) {
        return false;
      }
    }
    return true;
  }

  /**
   * Test whether the index product is squarefree.
   * @param n input
   * @return whether the product is squarefree
   */
  public static boolean squarefreeProduct(final Z n) {
    final int[] ix = indices(n);
    for (int j = 0; j < ix.length; ++j) {
      if (Functions.MOBIUS.i(ix[j]) == 0) {
        return false;
      }
      for (int k = 0; k < j; ++k) {
        if (Functions.GCD.i(ix[j], ix[k]) != 1) {
          return false;
        }
      }
    }
    return true;
  }

  /**
   * Test whether all indices have the same sum of binary indices.
   * @param n input
   * @return whether all the sums agree
   */
  public static boolean equalIndexSums(final Z n) {
    int previous = 0;
    for (final int k : indices(n)) {
      int value = 0;
      for (int m = k; m != 0; m &= m - 1) {
        value += Integer.numberOfTrailingZeros(m) + 1;
      }
      if (previous != 0 && previous != value) {
        return false;
      }
      previous = value;
    }
    return true;
  }
}
