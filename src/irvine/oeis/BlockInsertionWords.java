package irvine.oeis;

import java.util.function.LongFunction;

import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Counts words built by inserting blocks consisting of repeated copies of one letter.
 * @author Gregory Morse
 */
public final class BlockInsertionWords {

  private BlockInsertionWords() {
  }

  /**
   * Count words that are empty or start with a specified letter.
   * @param n number of inserted blocks
   * @param k alphabet size
   * @param block number of letters in an inserted block
   * @return the number of words
   */
  public static Z startingWithFirst(final long n, final long k, final int block) {
    if (n == 0) {
      return Z.ONE;
    }
    if (k <= 1) {
      return Z.valueOf(k);
    }
    final long length = Math.multiplyExact(n, block);
    Z term = Z.ONE;
    Z sum = Z.ZERO;
    for (long j = 0; j < n; ++j) {
      sum = sum.add(term.multiply(n - j));
      if (j + 1 < n) {
        term = term.multiply(length - j).multiply(k - 1).divide(j + 1);
      }
    }
    return sum.divide(n);
  }

  /**
   * Count words with no restriction on the first letter.
   * @param n number of inserted blocks
   * @param k alphabet size
   * @param block number of letters in an inserted block
   * @return the number of words
   */
  public static Z all(final long n, final long k, final int block) {
    return n == 0 ? Z.ONE : startingWithFirst(n, k, block).multiply(k);
  }

  /**
   * Evaluate the insertion sum with the powers replaced by the given weights.
   * @param n number of inserted blocks
   * @param block number of letters in an inserted block
   * @param weight weight at each exponent
   * @return the weighted sum
   */
  public static Z weighted(final long n, final int block, final LongFunction<Z> weight) {
    if (n == 0) {
      return Z.ONE;
    }
    final long length = Math.multiplyExact(n, block);
    Z binomial = Z.ONE;
    Z sum = Z.ZERO;
    for (long j = 0; j < n; ++j) {
      sum = sum.add(binomial.multiply(n - j).multiply(weight.apply(j)));
      if (j + 1 < n) {
        binomial = binomial.multiply(length - j).divide(j + 1);
      }
    }
    return sum.divide(n);
  }

  /**
   * Count words using all letters, numbered by order of first appearance.
   * @param n number of inserted blocks
   * @param k alphabet size
   * @param block number of letters in an inserted block
   * @return the number of words
   */
  public static Z ascending(final long n, final long k, final int block) {
    if (k == 0) {
      return n == 0 ? Z.ONE : Z.ZERO;
    }
    // k*(k-1)^j = sum_s S(j,s)*k*(k-1)_s in the falling factorial basis.
    return k > n ? Z.ZERO : weighted(n, block, j -> Functions.STIRLING2.z(j, k - 1));
  }

  /**
   * Count words using all letters and starting with the first letter.
   * @param n number of inserted blocks
   * @param k alphabet size
   * @param block number of letters in an inserted block
   * @return the number of words
   */
  public static Z startingWithFirstUsingAll(final long n, final long k, final int block) {
    final Z count = ascending(n, k, block);
    return k <= 1 || count.isZero() ? count : count.multiply(Functions.FACTORIAL.z(k - 1));
  }
}
