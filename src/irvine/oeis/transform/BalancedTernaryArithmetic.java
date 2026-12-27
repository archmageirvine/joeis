package irvine.oeis.transform;

import irvine.math.z.Z;
import irvine.oeis.BalancedTernaryCode;

/**
 * Arithmetic and enumerative operations on balanced ternary expansions.
 * @author Gregory Morse
 */
public final class BalancedTernaryArithmetic {

  private static final int CHUNK = 6561; // 3^8
  private static final int[] SUMS = buildSums();

  private BalancedTernaryArithmetic() { }

  private static int[] buildSums() {
    final int[] sums = new int[CHUNK];
    for (int k = 1; k < CHUNK; ++k) {
      final int d = k % 3;
      final int next = k / 3 + (d == 2 ? 1 : 0);
      sums[k] = (d == 2 ? -1 : d) + sums[next];
    }
    // Turn the high half of the chunk into signed residues.
    for (int k = CHUNK / 2 + 1; k < CHUNK; ++k) {
      --sums[k];
    }
    return sums;
  }

  /**
   * Sum the signed digits.
   * @param n nonnegative input
   * @return digit sum
   */
  public static int digitSum(long n) {
    int sum = 0;
    while (n > 0) {
      final int d = (int) (n % CHUNK);
      sum += SUMS[d];
      n = n / CHUNK + (d > CHUNK / 2 ? 1 : 0);
    }
    return sum;
  }

  /**
   * Test divisibility by the signed digit sum, treating zero as a failure.
   * @param n positive integer
   * @return true for non-Harshad numbers
   */
  public static boolean nonHarshad(final long n) {
    final int sum = digitSum(n);
    return sum == 0 || n % sum != 0;
  }

  /**
   * Return the two bit masks of positive and negative digits.
   * @param n nonnegative integer
   * @return low positive bits and high negative bits
   */
  static Z flags(final long n) {
    final Z code = BalancedTernaryCode.encode(Z.valueOf(n));
    return mask(code, 1).or(mask(code, 2).shiftLeft(48));
  }

  /**
   * Mask one kind of trit with binary ones.
   * @param encoded ordinary ternary numeral with 2 denoting -1
   * @param digit digit to select
   * @return mask of matching positions
   */
  public static Z mask(final Z encoded, final int digit) {
    Z res = Z.ZERO;
    for (final char c : encoded.toString(3).toCharArray()) {
      res = res.multiply2().add(c == '0' + digit ? 1 : 0);
    }
    return res;
  }

  /**
   * Test whether two nonnegative operands add without a carry.
   * @param u first operand
   * @param v second operand
   * @return carry-free
   */
  public static boolean compatible(long u, long v) {
    while (u > 0 && v > 0) {
      final long a = u % 3;
      final long b = v % 3;
      if (a != 0 && a == b) {
        return false;
      }
      u = u / 3 + (a == 2 ? 1 : 0);
      v = v / 3 + (b == 2 ? 1 : 0);
    }
    return true;
  }

  /**
   * Find the distance to the nearest compatible nonnegative integer.
   * @param n input
   * @return distance
   */
  public static long distance(final long n) {
    for (long d = 0; d < n; ++d) {
      if (compatible(n, n - d) || compatible(n, n + d)) {
        return d;
      }
    }
    return n;
  }

  /**
   * Find the least positive multiplier giving a compatible multiple.
   * @param n input
   * @return multiplier
   */
  public static long multiplier(final long n) {
    for (long k = 1; ; ++k) {
      if (compatible(n, Math.multiplyExact(n, k))) {
        return k;
      }
    }
  }

  /**
   * Count ordered decompositions into two nonnegative carry-free operands.
   * @param n sum
   * @return number of decompositions
   */
  public static Z splits(final long n) {
    if (n == 0) {
      return Z.ONE;
    }
    final String word = TernaryWord.digits(n, true);
    // Assign the leading 1 to the first operand. The second operand
    // must either remain zero or have a first nonzero digit equal to 1.
    Z both = Z.ZERO;
    for (int k = 1; k < word.length(); ++k) {
      final char d = word.charAt(k);
      both = both.multiply(d == '0' ? 3 : 2);
      if (d != '2') {
        both = both.add(1);
      }
    }
    return both.add(1).multiply2();
  }

  /**
   * Rotate to the next nonzero leading digit.
   * @param n input
   * @param left rotate left rather than right
   * @param balanced interpret as balanced ternary
   * @return rotated value
   */
  public static Z rotate(final long n, final boolean left, final boolean balanced) {
    final String word = TernaryWord.digits(n, balanced);
    final int length = word.length();
    int k = 0;
    do {
      k = (k + (left ? 1 : length - 1)) % length;
    } while (k != 0 && word.charAt(k) == '0');
    final Z code = new Z(word.substring(k) + word.substring(0, k), 3);
    return balanced ? BalancedTernaryCode.decode(code) : code;
  }

  /**
   * Convert a run-length pattern to binary or reverse its rank among ternary words.
   * @param n input
   * @param reverse reverse rank within a fixed pattern instead of converting to binary
   * @return transformed value
   */
  public static Z runs(final long n, final boolean reverse) {
    if (n == 0) {
      return Z.ZERO;
    }
    final String word = TernaryWord.digits(n, true);
    Z res = Z.ONE;
    int previous = 1;
    int current = 1;
    for (int k = 1; k < word.length(); ++k) {
      final char c = word.charAt(k);
      final int d = c == '2' ? -1 : c - '0';
      if (d != previous) {
        if (reverse) {
          final int low = previous == -1 ? 0 : -1;
          final int rank = d == low ? 1 : 0;
          final int candidate = rank - 1;
          current = candidate >= current ? candidate + 1 : candidate;
        } else {
          current = 1 - current;
        }
      }
      res = res.multiply(reverse ? 3 : 2).add(current);
      previous = d;
    }
    return res;
  }

  private static int negabinaryParity(long n) {
    int parity = 0;
    while (n != 0) {
      final long d = n & 1;
      parity ^= (int) d;
      n = (d - n) / 2;
    }
    return parity;
  }

  /**
   * Compare the negabinary parity word with a shifted binary parity word.
   * @param n starting position in the binary word
   * @param complement complement the negabinary word
   * @return number of matching initial digits
   */
  public static long commonPrefix(final long n, final boolean complement) {
    long k = 0;
    while (((Long.bitCount(n + k) ^ negabinaryParity(k)) & 1) == (complement ? 1 : 0)) {
      ++k;
    }
    return k;
  }
}
