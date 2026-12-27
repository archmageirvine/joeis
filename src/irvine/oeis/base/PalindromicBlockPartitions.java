package irvine.oeis.base;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * Optimal partitions of a digit string into palindromic blocks.
 * @author Gregory Morse
 */
public class PalindromicBlockPartitions extends LambdaSequence {

  /** Statistic to extract from the palindromic partitions. */
  protected enum Statistic {
    PARTS, WAYS, GREATEST_SUM
  }

  /**
   * Choose the radix and statistic.
   * @param offset sequence offset
   * @param radix numeral base
   * @param statistic requested statistic
   */
  protected PalindromicBlockPartitions(final int offset, final int radix, final Statistic statistic) {
    super(offset, n -> Z.valueOf(evaluate(Long.toString(n, radix), radix, statistic)));
  }

  private static long evaluate(final String digits, final int radix, final Statistic statistic) {
    final int length = digits.length();
    final boolean[][] pal = new boolean[length][length];
    final int[] parts = new int[length + 1];
    final long[] ways = new long[length + 1];
    final long[] greatest = new long[length + 1];
    ways[0] = 1;
    for (int j = 0; j < length; ++j) {
      parts[j + 1] = length + 1;
      long block = 0;
      long place = 1;
      for (int i = j; i >= 0; --i) {
        block += (digits.charAt(i) - '0') * place;
        if (i > 0) {
          place *= radix;
        }
        pal[i][j] = digits.charAt(i) == digits.charAt(j) && (j - i < 2 || pal[i + 1][j - 1]);
        if (pal[i][j]) {
          final int count = 1 + parts[i];
          if (count < parts[j + 1]) {
            parts[j + 1] = count;
            ways[j + 1] = ways[i];
          } else if (count == parts[j + 1]) {
            ways[j + 1] += ways[i];
          }
          greatest[j + 1] = Math.max(greatest[j + 1], greatest[i] + block);
        }
      }
    }
    return statistic == Statistic.PARTS ? parts[length] : statistic == Statistic.WAYS ? ways[length] : greatest[length];
  }
}
