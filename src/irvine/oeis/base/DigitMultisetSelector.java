package irvine.oeis.base;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.PriorityQueue;
import java.util.function.IntFunction;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * Enumerates decimal numbers by testing digit multisets before generating their orderings.
 * @author Gregory Morse
 */
public class DigitMultisetSelector extends AbstractSequence {

  /** A test depending only on digit multiplicities. */
  @FunctionalInterface
  protected interface DigitTest {
    /**
     * Test a digit multiset.
     * @param digits sorted digits
     * @param sum digit sum
     * @param product digit product
     * @return whether the multiset is accepted
     */
    boolean accept(char[] digits, int sum, Z product);
  }

  private final PriorityQueue<char[]> mQueue = new PriorityQueue<>(Arrays::compare);
  private final IntFunction<List<char[]>> mPatterns;
  private final boolean mExpand;
  private boolean mZero;
  private int mLength = 0;

  /**
   * Construct the sequence from an invariant digit test.
   * @param offset sequence offset
   * @param expand emit every ordering, rather than only sorted digits
   * @param zero whether to prepend 0
   * @param alphabet allowable digits in increasing order
   * @param test condition on the digits
   */
  protected DigitMultisetSelector(final int offset, final boolean expand, final boolean zero, final String alphabet, final DigitTest test) {
    super(offset);
    mExpand = expand;
    mZero = zero;
    mPatterns = n -> {
      final List<char[]> result = new ArrayList<>();
      enumerate(alphabet, test, result, new char[n], 0, 0, 0, Z.ONE);
      return result;
    };
  }

  /**
   * Construct the sequence from a direct multiset generator.
   * @param offset sequence offset
   * @param expand emit every ordering, rather than only sorted digits
   * @param patterns digit multisets for a specified length
   */
  protected DigitMultisetSelector(final int offset, final boolean expand, final IntFunction<List<char[]>> patterns) {
    super(offset);
    mExpand = expand;
    mPatterns = patterns;
  }

  private static void enumerate(final String alphabet, final DigitTest test, final List<char[]> result,
                                final char[] digits, final int position, final int first, final int sum, final Z product) {
    if (position == digits.length) {
      if (sum != 0 && test.accept(digits, sum, product)) {
        result.add(digits.clone());
      }
      return;
    }
    for (int j = first; j < alphabet.length(); ++j) {
      final char c = alphabet.charAt(j);
      final int d = c - '0';
      digits[position] = c;
      enumerate(alphabet, test, result, digits, position + 1, j, sum + d, product.multiply(d));
    }
  }

  private static boolean advance(final char[] digits) {
    int j = digits.length - 2;
    while (j >= 0 && digits[j] >= digits[j + 1]) {
      --j;
    }
    if (j < 0) {
      return false;
    }
    int k = digits.length - 1;
    while (digits[k] <= digits[j]) {
      --k;
    }
    swap(digits, j, k);
    for (int l = j + 1, r = digits.length - 1; l < r; ++l, --r) {
      swap(digits, l, r);
    }
    return true;
  }

  private static void swap(final char[] digits, final int j, final int k) {
    final char t = digits[j];
    digits[j] = digits[k];
    digits[k] = t;
  }

  @Override
  public Z next() {
    if (mZero) {
      mZero = false;
      return Z.ZERO;
    }
    while (mQueue.isEmpty()) {
      for (final char[] digits : mPatterns.apply(++mLength)) {
        if (digits[0] == '0') {
          int j = 1;
          while (digits[j] == '0') {
            ++j;
          }
          swap(digits, 0, j);
        }
        mQueue.add(digits);
      }
    }
    final char[] digits = mQueue.remove();
    final Z result = new Z(new String(digits));
    if (mExpand && advance(digits)) {
      mQueue.add(digits);
    }
    return result;
  }

  protected static boolean sameDigits(final char[] s, final int n) {
    int mask = 0;
    for (final char c : s) {
      mask |= 1 << (c - '0');
    }
    return mask == DigitSetRows.mask(Z.valueOf(n));
  }

  protected static int squareSum(final char[] digits) {
    int sum = 0;
    for (final char c : digits) {
      final int k = c - '0';
      sum += k * k;
    }
    return sum;
  }

  protected static boolean happy(final char[] digits) {
    long v = squareSum(digits);
    while (v != 1 && v != 4) {
      v = Functions.DIGIT_SUM_SQUARES.l(10, v);
    }
    return v == 1;
  }

  protected static boolean reciprocalIntegral(final char[] digits) {
    int sum = 0;
    for (final char d : digits) {
      sum += 2520 / (d - '0');
    }
    return sum % 2520 == 0;
  }

  protected static boolean halfSubset(final char[] digits, final int sum) {
    Z seen = Z.ONE;
    for (final char c : digits) {
      seen = seen.or(seen.shiftLeft(c - '0'));
      if (seen.testBit(sum / 2)) {
        return true;
      }
    }
    return false;
  }

  protected static boolean powerOf(final Z value, final int base) {
    Z v = value;
    while (v.mod(base) == 0) {
      v = v.divide(base);
    }
    return v.isOne();
  }

  protected static List<char[]> lengthProduct(final int size) {
    final List<char[]> result = new ArrayList<>();
    final char[] digits = new char[size];
    Arrays.fill(digits, '1');
    productSuffix(result, digits, size, size - 1, 9);
    return result;
  }

  private static void productSuffix(final List<char[]> result, final char[] digits, final int remaining,
                                    final int position, final int maxDigit) {
    if (remaining == 1) {
      result.add(digits.clone());
      return;
    }
    for (int d = 2; d <= maxDigit; ++d) {
      if (remaining % d == 0) {
        digits[position] = (char) ('0' + d);
        productSuffix(result, digits, remaining / d, position - 1, d);
        digits[position] = '1';
      }
    }
  }

  /**
   * Count n-digit integers whose digit product is n.
   * @param n number of digits
   * @return count including every distinct ordering
   */
  public static Z countLengthProduct(final long n) {
    final int size = Math.toIntExact(n);
    Z count = Z.ZERO;
    for (final char[] pattern : lengthProduct(size)) {
      Z orders = Z.ONE;
      int remaining = size;
      int k = 0;
      while (k < size) {
        int j = k + 1;
        while (j < size && pattern[j] == pattern[k]) {
          ++j;
        }
        if (pattern[k] != '1') {
          orders = orders.multiply(Binomial.binomial(remaining, j - k));
          remaining -= j - k;
        }
        k = j;
      }
      count = count.add(orders);
    }
    return count;
  }

  protected static List<char[]> persistenceFour(final int size) {
    final List<char[]> row = new ArrayList<>();
    for (int sum = size; sum <= 9 * size; ++sum) {
      long v = sum;
      int steps = 0;
      while (v > 9) {
        v = Functions.DIGIT_SUM.l(10, v);
        ++steps;
      }
      if (steps == 3) {
        fixedSum(row, new char[size], 0, 1, sum);
      }
    }
    return row;
  }

  private static void fixedSum(final List<char[]> row, final char[] digits, final int start, final int least, final int sum) {
    if (start == digits.length) {
      row.add(digits.clone());
      return;
    }
    final int remaining = digits.length - start - 1;
    for (int d = least; d <= 9 && d * (remaining + 1) <= sum; ++d) {
      if (sum - d <= 9 * remaining) {
        digits[start] = (char) ('0' + d);
        fixedSum(row, digits, start + 1, d, sum - d);
      }
    }
  }

  private static int[] exponents(final int n) {
    int m = n;
    final int[] powers = new int[4];
    final int[] primes = {2, 3, 5, 7};
    for (int k = 0; k < primes.length; ++k) {
      while (m % primes[k] == 0) {
        m /= primes[k];
        ++powers[k];
      }
    }
    return m == 1 ? powers : null;
  }

  protected static List<char[]> powerPatterns(final int size) {
    final List<char[]> row = new ArrayList<>();
    if (size == 1) {
      row.add(new char[] {'1'});
    }
    for (int sum = Math.max(2, size); sum <= 9 * size; ++sum) {
      final int[] powers = exponents(sum);
      if (powers == null) {
        continue;
      }
      for (int k = 2; k * powers[0] <= 3 * size && k * powers[1] <= 2 * size
        && k * (powers[2] + powers[3]) <= size; ++k) {
        powerPatterns(row, size, sum, k * powers[0], k * powers[1], k * powers[2], k * powers[3]);
      }
    }
    return row;
  }

  private static void powerPatterns(final List<char[]> row, final int n, final int sum,
                                    final int x, final int y, final int fives, final int sevens) {
    // Substituting the known 2- and 3-adic valuations into sum minus n
    // determines the number of fours once the sixes, eights and nines are chosen.
    final int residual = sum - n - x - 2 * y - 4 * fives - 6 * sevens;
    for (int sixes = 0; sixes <= Math.min(x, y) && 2 * sixes <= residual; ++sixes) {
      for (int eights = 0; 3 * eights <= x - sixes && 2 * sixes + 4 * eights <= residual; ++eights) {
        for (int nines = 0; 2 * nines <= y - sixes && 2 * sixes + 4 * (nines + eights) <= residual; ++nines) {
          final int fours = residual - 2 * sixes - 4 * (nines + eights);
          final int twos = x - 2 * fours - sixes - 3 * eights;
          final int threes = y - sixes - 2 * nines;
          final int ones = n - twos - threes - fours - fives - sixes - sevens - eights - nines;
          if (twos >= 0 && ones >= 0) {
            final int[] counts = {ones, twos, threes, fours, fives, sixes, sevens, eights, nines};
            final char[] digits = new char[n];
            int start = 0;
            for (int d = 0; d < counts.length; ++d) {
              Arrays.fill(digits, start, start + counts[d], (char) ('1' + d));
              start += counts[d];
            }
            row.add(digits);
          }
        }
      }
    }
  }
}
