package irvine.oeis;

import irvine.math.z.Z;

/**
 * Round a number to a palindrome, optionally comparing its digits individually.
 * @author Gregory Morse
 */
public class NearestPalindrome extends LambdaSequence {

  /**
   * Construct the sequence.
   * @param offset first index
   * @param base digit base (2 through 10)
   * @param scale coefficient of the index
   * @param shift constant added to the scaled index
   * @param up round up rather than down
   * @param digitwise require the inequality at each digit position
   * @param digits report the base digits as decimal digits
   */
  protected NearestPalindrome(final int offset, final int base, final int scale, final int shift,
                              final boolean up, final boolean digitwise, final boolean digits) {
    super(offset, n -> {
      final String bound = Long.toString((long) scale * n + shift, base);
      final String pal = digitwise ? byDigit(bound, up) : byValue(bound, base, up);
      return new Z(pal, digits ? 10 : base);
    });
  }

  private static String byDigit(final String bound, final boolean up) {
    for (int length = bound.length(); length > 0; --length) {
      final char[] p = bound.substring(bound.length() - length).toCharArray();
      for (int k = 0, j = length - 1; k < j; ++k, --j) {
        p[k] = (char) (up ? Math.max(p[k], p[j]) : Math.min(p[k], p[j]));
        p[j] = p[k];
      }
      if (length == 1 || p[0] != '0') {
        return new String(p);
      }
    }
    return "0";
  }

  private static String mirror(final String prefix, final int length) {
    return prefix + new StringBuilder(prefix.substring(0, length / 2)).reverse();
  }

  private static String byValue(final String bound, final int base, final boolean up) {
    final int length = bound.length();
    final String prefix = bound.substring(0, (length + 1) / 2);
    final String rounded = mirror(prefix, length);
    final int cmp = rounded.compareTo(bound);
    if (up ? cmp >= 0 : cmp <= 0) {
      return rounded;
    }
    final String adjusted = Long.toString(Long.parseLong(prefix, base) + (up ? 1 : -1), base);
    if (!up && (adjusted.length() < prefix.length() || "0".equals(adjusted))) {
      return Character.toString((char) ('0' + base - 1)).repeat(length - 1);
    }
    return mirror(adjusted, length);
  }
}
