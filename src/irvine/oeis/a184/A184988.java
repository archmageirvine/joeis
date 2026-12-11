package irvine.oeis.a184;

import irvine.math.z.Z;
import irvine.oeis.a000.A000290;
import irvine.oeis.transform.SimpleTransformSequence;
import irvine.util.string.StringUtils;

/**
 * A184988 Largest palindromic substring of n^2.
 * @author Gregory Morse
 */
public class A184988 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A184988() {
    super(new A000290(), A184988::largest);
  }

  private static Z largest(final Z n) {
    final String word = n.toString();
    for (int length = word.length(); length > 0; --length) {
      String largest = "";
      for (int i = 0; i + length <= word.length(); ++i) {
        if (word.charAt(i) != '0') {
          final String candidate = word.substring(i, i + length);
          if (candidate.compareTo(largest) > 0 && StringUtils.isPalindrome(candidate)) {
            largest = candidate;
          }
        }
      }
      if (!largest.isEmpty()) {
        return new Z(largest);
      }
    }
    return Z.ZERO;
  }
}
