package irvine.oeis.base;

import java.util.NavigableSet;
import java.util.TreeSet;

/**
 * Sorted values of substrings of binary words.
 * @author Gregory Morse
 */
public final class BinarySubstrings {

  private BinarySubstrings() { }

  /**
   * Return the positive integers whose binary expansions occur in the word.
   * @param word binary word
   * @return the substring values
   */
  public static NavigableSet<Long> positive(final String word) {
    final NavigableSet<Long> values = new TreeSet<>();
    for (int i = 0; i < word.length(); ++i) {
      if (word.charAt(i) == '1') {
        long value = 0;
        for (int j = i; j < word.length(); ++j) {
          value = 2 * value + word.charAt(j) - '0';
          values.add(value);
        }
      }
    }
    return values;
  }

  /**
   * Return positive substring values in the binary expansion or its bitwise complement.
   * @param n nonnegative integer
   * @return the substring values
   */
  public static NavigableSet<Long> withComplement(final long n) {
    final String word = Long.toBinaryString(n);
    final NavigableSet<Long> values = positive(word);
    values.addAll(positive(word.replace('0', 'x').replace('1', '0').replace('x', '1')));
    return values;
  }

  /**
   * Return the largest common positive substring value, or zero if none.
   * @param a first word
   * @param b second word
   * @return the largest common value
   */
  public static long largestCommon(final String a, final String b) {
    final NavigableSet<Long> values = positive(a);
    values.retainAll(positive(b));
    return values.isEmpty() ? 0 : values.last();
  }
}
